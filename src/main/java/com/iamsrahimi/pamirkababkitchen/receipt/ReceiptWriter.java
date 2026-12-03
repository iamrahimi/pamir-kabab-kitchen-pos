package com.iamsrahimi.pamirkababkitchen.receipt;

import com.iamsrahimi.pamirkababkitchen.model.*;

import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    private static final DateTimeFormatter FILE_TIME = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter DISPLAY_TIME = DateTimeFormatter.ofPattern("MMM d, yyyy h:mm a");

    public Path saveReceipt(Order order) throws IOException {
        Path receiptsDirectory = getReceiptsDirectory();
        Files.createDirectories(receiptsDirectory);
        LocalDateTime now = LocalDateTime.now();
        String fileName = now.format(FILE_TIME) + ".txt";
        Path path = receiptsDirectory.resolve(fileName);
        StringBuilder receipt = new StringBuilder();
        receipt.append("========================================\n");
        receipt.append("          PAMIR KABAB KITCHEN\n");
        receipt.append("========================================\n");
        receipt.append("Order time: ").append(now.format(DISPLAY_TIME)).append("\n\n");
        int number = 1;
        for (Orderable item : order.getItems()) {
            receipt.append(number++).append(") ").append(item.getDescription()).append("\n");
            receipt.append("   ").append(money(item.getPrice())).append("\n");
        }
        receipt.append("\n----------------------------------------\n");
        receipt.append("TOTAL: ").append(money(order.getTotal())).append("\n");
        receipt.append("Thank you! / Tashakor!\n");
        Files.write(path, receipt.toString().getBytes(StandardCharsets.UTF_8));
        return path;
    }

    public Path getReceiptsDirectory() {
        return findProjectDirectory().resolve("receipts");
    }

    private Path findProjectDirectory() {
        Path current = Paths.get(System.getProperty("user.dir")).toAbsolutePath().normalize();
        Path directory = current;

        while (directory != null) {
            if (Files.exists(directory.resolve("pom.xml"))) {
                return directory;
            }
            directory = directory.getParent();
        }

        // If the program is not running inside the Maven project, use its working directory.
        return current;
    }

    private String money(java.math.BigDecimal value) {
        return "$" + value.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }
}
