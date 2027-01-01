package com.example.localsmartrestaurant.service.layout;

import com.example.localsmartrestaurant.dto.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.anastaciocintra.escpos.EscPos;
import com.github.anastaciocintra.escpos.image.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.xhtmlrenderer.resource.XMLResource;
import org.xhtmlrenderer.swing.Java2DRenderer;

import static com.example.localsmartrestaurant.common.Constant.*;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LayoutServiceImplement implements LayoutService {
    ObjectMapper objectMapper;

    DateTimeFormatter dateTimeFormatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.forLanguageTag("vi-VN"));
    DecimalFormat decimalFormatter = new DecimalFormat(
            "#,##0.##",
            DecimalFormatSymbols.getInstance(Locale.forLanguageTag("vi-VN"))
    );
    @Override
    public byte[] generateLayout(PrintJobDto job) {
        return convertToByteLayout(generateHtmlLayout(job));
    }

    @Override
    public byte[] generateTestLayout(PrinterDto printer) {
        switch (printer.getRuleName()) {
            case "KITCHEN_ORDER" -> {
                return convertToByteLayout(kitchenOrderTestLayout);
            }
            case "VOID_ITEM" -> {
                return convertToByteLayout(voidItemTestLayout);
            }
            case "PROVISIONAL_BILL" -> {
                return convertToByteLayout(provisionalBillTestLayout);
            }
            case "RECEIPT" -> {
                return convertToByteLayout(receiptTestLayout);
            }
            default -> {
                return new byte[0];
            }
        }
    }

    private byte[] convertToByteLayout(String htmlLayout) {
        try {
            Document document = XMLResource.load(
                    new ByteArrayInputStream(
                            htmlLayout.getBytes(StandardCharsets.UTF_8)
                    )
            ).getDocument();

            Java2DRenderer renderer = new Java2DRenderer(
                    document,
                    576
            );

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            EscPos escPos = new EscPos(output);
            BufferedImage image = renderer.getImage();
            RasterBitImageWrapper imageWrapper = new RasterBitImageWrapper();

            Bitonal algorithm = new BitonalThreshold();

            EscPosImage escposImage = new EscPosImage(
                    new CoffeeImageImpl(image),
                    algorithm
            );
            escPos.write(imageWrapper, escposImage);
            escPos.feed(5);
            escPos.cut(EscPos.CutMode.FULL);
            escPos.close();
            byte[] data = output.toByteArray();
            return data;
        } catch (Exception e) {
            log.error("Error", e);
        }
        return new byte[0];
    }

    private String generateHtmlLayout(PrintJobDto job) {
        try {

            switch (job.getType()) {
                case "KITCHEN_ORDER" -> {
                    KitchenContentData kitchenContentData =
                            objectMapper.readValue(job.getContentData(), KitchenContentData.class);
                    String layout = kitchenLayout
                            .replace("{{type}}", "PHIẾU MÓN")
                            .replace("{{tableName+areaName}}", capitalizeWord(kitchenContentData.getTableName())
                                    + "-" + capitalizeWord(kitchenContentData.getAreaName()))
                            .replace("{{userName}}", "" + capitalizeWord(kitchenContentData.getUserName()))
                            .replace("{{createdAt}}", dateTimeFormatter.format(kitchenContentData.getCreatedAt()))
                            .replace("{{totalItems}}", kitchenContentData.getTotalItems().toString());
                    String itemList = "";
                    for (OrderItemDto item : kitchenContentData.getItems()) {
                        itemList += "            <tr>\n" +
                                "                <td>\n" +
                                "                    <div style=\"font-weight:bold;\">" + capitalizeWord(item.getProductName()) + "</div>\n";
                        if (!item.getNote().equals("null")) {
                            itemList += "<div style=\"font-style:italic\">" + item.getNote() + "</div>\n";
                        }
                        itemList += "                </td>\n" +
                                "\n" +
                                "                <td style=\"text-align:right;vertical-align:bottom;\">" + item.getQuantity() + "</td>\n" +
                                "            </tr>\n" +
                                "\n";
                    }
                    return layout.replace("{{itemList}}", itemList);
                }
                case "VOID_ITEM" -> {
                    KitchenContentData kitchenContentData =
                            objectMapper.readValue(job.getContentData(), KitchenContentData.class);
                    String layout = kitchenLayout
                            .replace("{{type}}", "XÓA MÓN")
                            .replace("{{tableName+areaName}}", capitalizeWord(kitchenContentData.getTableName())
                                    + "-" + capitalizeWord(kitchenContentData.getAreaName()))
                            .replace("{{userName}}", "" + capitalizeWord(kitchenContentData.getUserName()))
                            .replace("{{createdAt}}", dateTimeFormatter.format(kitchenContentData.getCreatedAt()))
                            .replace("{{totalItems}}", kitchenContentData.getTotalItems().toString());
                    String itemList = "";
                    for (OrderItemDto item : kitchenContentData.getItems()) {
                        itemList += "            <tr>\n" +
                                "                <td>\n" +
                                "                    <div style=\"font-weight:bold;text-decoration: line-through;\">" + capitalizeWord(item.getProductName()) + "</div>\n";
                        itemList += "                </td>\n" +
                                "\n" +
                                "                <td style=\"text-align:right;vertical-align:bottom;\">" + item.getQuantity() + "</td>\n" +
                                "            </tr>\n" +
                                "\n";
                    }
                    return layout.replace("{{itemList}}", itemList);
                }
                case "RECEIPT" -> {
                    ReceiptContentData receiptContentData =
                            objectMapper.readValue(job.getContentData(), ReceiptContentData.class);
                    String layout = receiptLayout
                            .replace("{{shopName}}", receiptContentData.getShopName())
                            .replace("{{orderId}}", receiptContentData.getOrderId().toString())
                            .replace("{{type}}", "Hóa đơn thanh toán")
                            .replace("{{tableName+areaName}}", capitalizeWord(receiptContentData.getTableName())
                                    + "-" + capitalizeWord(receiptContentData.getAreaName()))
                            .replace("{{createdAt}}", dateTimeFormatter.format(receiptContentData.getCreatedAt()))
                            .replace("{{printedAt}}", dateTimeFormatter.format(LocalDateTime.now()))
                            .replace("{{totalItems}}", receiptContentData.getTotalItems().toString())
                            .replace("{{totalPrice}}", decimalFormatter.format(receiptContentData.getTotalAmount()))
                            .replace("{{shopAddress}}", receiptContentData.getShopAddress())
                            .replace("{{shopPhoneNumber}}", receiptContentData.getPhoneNumber())
                            .replace("{{paymentMethod}}", receiptContentData.getPaymentMethod());
                    StringBuilder itemList = new StringBuilder();

                    for (OrderItemDto item : receiptContentData.getItems()) {

                        itemList.append("            <tr>\n")
                                .append("                <td>\n")
                                .append("                    <div style=\"font-weight:bold;\">")
                                .append(capitalizeWord(item.getProductName()))
                                .append("</div>\n");

                        if (item.getNote() != null && !item.getNote().isBlank()) {
                            itemList.append("                    <div style=\"font-style:italic;\">")
                                    .append(item.getNote())
                                    .append("</div>\n");
                        }

                        itemList.append("                    <div>")
                                .append(decimalFormatter.format(item.getPrice()))
                                .append("</div>\n")
                                .append("                </td>\n")
                                .append("                <td style=\"text-align:center;vertical-align:bottom;\">")
                                .append(item.getQuantity())
                                .append("</td>\n")
                                .append("                <td style=\"text-align:right;vertical-align:bottom;\">")
                                .append(decimalFormatter.format(item.getTotalPrice()))
                                .append("</td>\n")
                                .append("            </tr>\n");
                    }

                    return layout.replace("{{itemList}}", itemList);
                }
                case "PROVISIONAL_BILL" -> {
                    ReceiptContentData receiptContentData =
                            objectMapper.readValue(job.getContentData(), ReceiptContentData.class);
                    String layout = receiptLayout
                            .replace("{{shopName}}", receiptContentData.getShopName())
                            .replace("{{orderId}}", receiptContentData.getOrderId().toString())
                            .replace("{{type}}", "Hóa đơn tạm tính")
                            .replace("{{tableName+areaName}}", capitalizeWord(receiptContentData.getTableName())
                                    + "-" + capitalizeWord(receiptContentData.getAreaName()))
                            .replace("{{createdAt}}", dateTimeFormatter.format(receiptContentData.getCreatedAt()))
                            .replace("{{printedAt}}", dateTimeFormatter.format(LocalDateTime.now()))
                            .replace("{{totalItems}}", receiptContentData.getTotalItems().toString())
                            .replace("{{totalPrice}}", decimalFormatter.format(receiptContentData.getTotalAmount()))
                            .replace("{{shopAddress}}", receiptContentData.getShopAddress())
                            .replace("{{shopPhoneNumber}}", receiptContentData.getPhoneNumber())
                            .replace("{{paymentMethod}}", "Chưa thanh toán");
                    StringBuilder itemList = new StringBuilder();

                    for (OrderItemDto item : receiptContentData.getItems()) {

                        itemList.append("            <tr>\n")
                                .append("                <td>\n")
                                .append("                    <div style=\"font-weight:bold;\">")
                                .append(capitalizeWord(item.getProductName()))
                                .append("</div>\n");

                        if (item.getNote() != null && !item.getNote().isBlank()) {
                            itemList.append("                    <div style=\"font-style:italic;\">")
                                    .append(item.getNote())
                                    .append("</div>\n");
                        }

                        itemList.append("                    <div>")
                                .append(decimalFormatter.format(item.getPrice()))
                                .append("</div>\n")
                                .append("                </td>\n")
                                .append("                <td style=\"text-align:center;vertical-align:bottom;\">")
                                .append(item.getQuantity())
                                .append("</td>\n")
                                .append("                <td style=\"text-align:right;vertical-align:bottom;\">")
                                .append(decimalFormatter.format(item.getTotalPrice()))
                                .append("</td>\n")
                                .append("            </tr>\n");
                    }

                    return layout.replace("{{itemList}}", itemList);
                }
            }
        } catch (Exception e) {
            log.error("Error", e);
        }
        return null;
    }
    private String capitalizeWord(String name){
        return name.substring(0,1).toUpperCase(Locale.ROOT)+name.substring(1);
    }

}
