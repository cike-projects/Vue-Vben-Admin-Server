package com.vben.admin.controller;

import com.vben.admin.common.response.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/table")
@RequiredArgsConstructor
@Tag(name = "Table", description = "Table data related endpoints")
public class TableController {

    private final Faker faker = new Faker();

    @GetMapping("/list")
    @Operation(summary = "Get table data", description = "Get paginated table data with sorting")
    public PageResponse<TableItem> getTableList(@RequestParam(defaultValue = "1") int page,
                                               @RequestParam(defaultValue = "10") int pageSize,
                                               @RequestParam(required = false) String sortBy,
                                               @RequestParam(required = false) String sortOrder,
                                               @RequestHeader("Authorization") String authorization) {
        try {
            // Simulate delay
            Thread.sleep(600);
            
            List<TableItem> mockData = generateMockTableData(100);
            
            // Apply sorting
            if (sortBy != null && !sortBy.isEmpty()) {
                boolean isDesc = "desc".equals(sortOrder);
                mockData.sort(getComparator(sortBy, isDesc));
            }
            
            // Apply pagination
            int start = (page - 1) * pageSize;
            int end = Math.min(start + pageSize, mockData.size());
            List<TableItem> paginatedData = mockData.subList(start, end);
            
            return PageResponse.success(paginatedData, (long) mockData.size());
        } catch (Exception e) {
            return PageResponse.success(List.of(), 0L);
        }
    }

    private List<TableItem> generateMockTableData(int count) {
        List<TableItem> dataList = new ArrayList<>();
        
        for (int i = 0; i < count; i++) {
            TableItem item = new TableItem();
            item.setId(UUID.randomUUID().toString());
            item.setImageUrl(faker.avatar().image());
            item.setImageUrl2(faker.avatar().image());
            item.setOpen(faker.bool().bool());
            item.setStatus(faker.options().option("success", "error", "warning"));
            item.setProductName(faker.commerce().productName());
            item.setPrice(faker.commerce().price());
            item.setCurrency(faker.currency().code());
            item.setQuantity(faker.random().nextInt(1, 101));
            item.setAvailable(faker.bool().bool());
            item.setCategory(faker.commerce().department());
            item.setReleaseDate(LocalDateTime.now().minusDays(faker.random().nextInt(1, 365)));
            item.setRating(faker.number().randomDouble(1, 1, 5));
            item.setDescription(faker.commerce().productDescription());
            item.setWeight(faker.number().randomDouble(1, 0, 10));
            item.setColor(faker.color().name());
            item.setInProduction(faker.bool().bool());
            item.setTags(List.of(
                faker.commerce().productAdjective(),
                faker.commerce().productAdjective(),
                faker.commerce().productAdjective()
            ));
            
            dataList.add(item);
        }
        
        return dataList;
    }

    private Comparator<TableItem> getComparator(String sortBy, boolean isDesc) {
        Comparator<TableItem> comparator;
        
        switch (sortBy) {
            case "productName" -> comparator = Comparator.comparing(TableItem::getProductName);
            case "price" -> comparator = Comparator.comparing(item -> Double.parseDouble(item.getPrice().replace("$", "")));
            case "quantity" -> comparator = Comparator.comparing(TableItem::getQuantity);
            case "rating" -> comparator = Comparator.comparing(TableItem::getRating);
            case "releaseDate" -> comparator = Comparator.comparing(TableItem::getReleaseDate);
            case "category" -> comparator = Comparator.comparing(TableItem::getCategory);
            case "weight" -> comparator = Comparator.comparing(TableItem::getWeight);
            case "color" -> comparator = Comparator.comparing(TableItem::getColor);
            case "available" -> comparator = Comparator.comparing(TableItem::getAvailable);
            case "open" -> comparator = Comparator.comparing(TableItem::getOpen);
            case "inProduction" -> comparator = Comparator.comparing(TableItem::getInProduction);
            default -> comparator = Comparator.comparing(TableItem::getId);
        }
        
        return isDesc ? comparator.reversed() : comparator;
    }
}

@Data
class TableItem {
    private String id;
    private String imageUrl;
    private String imageUrl2;
    private Boolean open;
    private String status;
    private String productName;
    private String price;
    private String currency;
    private Integer quantity;
    private Boolean available;
    private String category;
    private LocalDateTime releaseDate;
    private Double rating;
    private String description;
    private Double weight;
    private String color;
    private Boolean inProduction;
    private List<String> tags;
}
