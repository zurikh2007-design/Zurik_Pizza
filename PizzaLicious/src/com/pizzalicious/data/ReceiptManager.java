package com.pizzalicious.data;

import com.pizzalicious.models.Order;
import com.pizzalicious.models.OrderItem;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {
    private final Path receiptsDirectory;

    public ReceiptManager(Path receiptsDirectory) {
        this.receiptsDirectory = receiptsDirectory;
    }

    public Path saveReceipt(Order order) throws IOException {
        Files.createDirectories(receiptsDirectory);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-hhmmss"));
        Path receipt = receiptsDirectory.resolve(timestamp + ".txt");
        int suffix = 1;
        while (Files.exists(receipt)) {
            receipt = receiptsDirectory.resolve(timestamp + "-" + suffix++ + ".txt");
        }

        StringBuilder text = new StringBuilder();
        text.append("PIZZA-LICIOUS RECEIPT\\n");
        text.append("Date: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("\\n");
        text.append("--------------------------------\\n");
        for (OrderItem item : order.getItems()) {
            text.append(item.getProduct().getDescription()).append("\\n");
            text.append("Quantity: ").append(item.getQuantity())
                .append(" | Each: $").append(String.format("%.2f", item.getProduct().calculatePrice()))
                .append(" | Subtotal: $").append(String.format("%.2f", item.calculateSubtotal())).append("\\n\\n");
        }
        text.append("--------------------------------\\n");
        text.append(String.format("TOTAL: $%.2f%n", order.calculateTotal()));
        Files.writeString(receipt, text.toString());
        return receipt;
    }
}
