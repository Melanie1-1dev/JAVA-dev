//package ac.rca.oop.enums;
//
//import org.jsoup.Jsoup;
//import org.jsoup.nodes.Document;
//import org.jsoup.nodes.Element;
//import org.jsoup.select.Elements;
//
//import java.io.File;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.InputStream;
//import java.io.OutputStream;
//import java.net.URI;
//import java.net.URL;
//import java.net.URLConnection;
//
//public class RcaImageCrawler {
//
//    private static final String RCA_URL = "https://rca.ac.rw/";
//    private static final String TARGET_FOLDER = "./rca_images";
//
//    public static void main(String[] args) {
//        try {
//            // Create destination folder if it doesn't exist
//            File folder = new File(TARGET_FOLDER);
//            if (!folder.exists()) {
//                folder.mkdirs();
//            }
//
//            System.out.println("Connecting to " + RCA_URL + "...");
//            // Connect to the RCA website and parse the HTML document
//            Document document = Jsoup.connect(RCA_URL)
//                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
//                    .timeout(10000)
//                    .get();
//
//            // Select all <img> tags from the document
//            Elements images = document.getElementsByTag("img");
//            System.out.println("Found " + images.size() + " image elements.");
//
//            int counter = 1;
//            for (Element imgElement : images) {
//                // absUrl() ensures relative paths (e.g., "/logo.png") resolve to full absolute URLs
//                String imageUrl = imgElement.absUrl("src");
//
//                if (imageUrl.isEmpty()) {
//                    continue;
//                }
//
//                // Filter out inline base64 data strings if any exist
//                if (imageUrl.startsWith("data:image")) {
//                    System.out.println("Skipping base64 encoded image.");
//                    continue;
//                }
//
//                System.out.println("Downloading: " + imageUrl);
//                try {
//                    String fileName = "image_" + counter + getExtension(imageUrl);
//                    downloadImage(imageUrl, TARGET_FOLDER + "/" + fileName);
//                    counter++;
//                } catch (IOException e) {
//                    System.err.println("Failed to download image: " + imageUrl + " -> " + e.getMessage());
//                }
//            }
//            System.out.println("Crawl complete! Images saved to: " + folder.getAbsolutePath());
//
//        } catch (IOException e) {
//            System.err.println("Could not connect to RCA website: " + e.getMessage());
//        }
//    }
//
//    private static void downloadImage(String sourceUrl, String destinationPath) throws IOException {
//        URI uri = URI.create(sourceUrl);
//        URL url = uri.toURL();
//
//        URLConnection connection = url.openConnection();
//        // Set User-Agent headers to avoid HTTP 403 Forbidden errors from server firewalls
//        connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
//
//        try (InputStream is = connection.getInputStream();
//             OutputStream os = new FileOutputStream(destinationPath)) {
//
//            byte[] buffer = new byte[4096];
//            int bytesRead;
//            while ((bytesRead = is.read(buffer)) != -1) {
//                os.write(buffer, 0, bytesRead);
//            }
//        }
//    }
//
//    private static String getExtension(String url) {
//        if (url.contains(".png")) return ".png";
//        if (url.contains(".jpg") || url.contains(".jpeg")) return ".jpg";
//        if (url.contains(".gif")) return ".gif";
//        if (url.contains(".svg")) return ".svg";
//        if (url.contains(".webp")) return ".webp";
//        return ".jpg"; // default fallback
//    }
//}
