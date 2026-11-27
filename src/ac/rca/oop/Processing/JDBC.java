package ac.rca.oop.Processing;

import com.github.javafaker.Faker;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;

public class JDBC {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/rca_students_db?rewriteBatchedStatements=true&useServerPrepStmts=false";
    private static final String DB_USER = "Melanie1";
    private static final String DB_PASSWORD = "melanie@2026";

    private static final int TOTAL_RECORDS = 14_000_000; // Change to 140_000_000 when ready
    private static final int BATCH_SIZE = 10_000;

    public static void main(String[] args) {
        Faker faker = new Faker();
        ThreadLocalRandom rand = ThreadLocalRandom.current();

        // 1. Pre-generate pools so JavaFaker stays fast inside the single loop
        String[] firstNames = new String[2000];
        String[] lastNames = new String[2000];
        String[] schools = new String[500];


        for (int i = 0; i < 2000; i++) {
            firstNames[i] = faker.name().firstName();
            lastNames[i] = faker.name().lastName();
            if (i < 500) {
                schools[i] = faker.educator().secondarySchool();
            }
        }

        long startEpoch = LocalDate.of(2002, 1, 1).toEpochDay();
        long endEpoch = LocalDate.of(2011, 12, 31).toEpochDay();

        String sql = "INSERT INTO students (code, firstname, lastname, email, dob, school) VALUES (?, ?, ?, ?, ?, ?)";
        long startTime = System.currentTimeMillis();

        // 2. Single loop: generate and batch-insert directly into MySQL
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (int id = 1; id <= TOTAL_RECORDS; id++) {
                String code = String.format("RCA-%08d", id);
                String first = firstNames[rand.nextInt(firstNames.length)];
                String last = lastNames[rand.nextInt(lastNames.length)];
                String email = (first + "." + last + id + "@student.rca.ac.rw")
                        .toLowerCase()
                        .replaceAll("[^a-z0-9.@]", "");
                LocalDate dob = LocalDate.ofEpochDay(rand.nextLong(startEpoch, endEpoch));
                String school = schools[rand.nextInt(schools.length)];

                Student student = new Student(code, first, last, email, dob, school);

                pstmt.setString(1, student.getCode());
                pstmt.setString(2, student.getFirstName());
                pstmt.setString(3, student.getLastName());
                pstmt.setString(4, student.getEmail());
                pstmt.setDate(5, Date.valueOf(student.getDob()));
                pstmt.setString(6, student.getSchool());
                pstmt.addBatch();

                if (id % BATCH_SIZE == 0) {
                    pstmt.executeBatch();
                    conn.commit();
                    pstmt.clearBatch();

                    if (id % 500_000 == 0) {
                        long sec = (System.currentTimeMillis() - startTime) / 1000;
                        System.out.printf("Inserted %,d / %,d students (%d sec)%n", id, TOTAL_RECORDS, sec);
                    }
                }
            }

            // Flush any remaining rows if TOTAL_RECORDS is not divisible by BATCH_SIZE
            pstmt.executeBatch();
            conn.commit();

            long totalSec = (System.currentTimeMillis() - startTime) / 1000;
            System.out.printf("Completed! Inserted %,d students in %d seconds.%n", TOTAL_RECORDS, totalSec);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
