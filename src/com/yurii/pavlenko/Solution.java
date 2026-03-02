package com.yurii.pavlenko;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Image downloader utility: Web-to-disk binary transfer.
 */
public class Solution {

    public static void main(String[] args) {
        String imageUrl = "https://httpbin.org/image/png";
        String fileName = "image01.png";

        // Create a path object for the destination file
        Path destination = Path.of(fileName);

        try (InputStream inputStream = new URL(imageUrl).openStream()) {
            // Using REPLACE_EXISTING to avoid errors if the file already exists
            Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Image successfully downloaded: " + fileName);
        } catch (IOException e) {
            System.out.println("Error during download: " + e.getMessage());
        }
    }
}