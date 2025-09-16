package com.vben.admin.common.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class PageResponse<T> extends ApiResponse<PageData<T>> {
    
    public static <T> PageResponse<T> success(List<T> items, long total) {
        PageResponse<T> response = new PageResponse<>();
        response.setCode(0);
        response.setMessage("ok");
        
        PageData<T> pageData = new PageData<>();
        pageData.setItems(items);
        pageData.setTotal(total);
        response.setData(pageData);
        
        return response;
    }

    public static <T> PageResponse<T> success(List<T> items, long total, String message) {
        PageResponse<T> response = new PageResponse<>();
        response.setCode(0);
        response.setMessage(message);
        
        PageData<T> pageData = new PageData<>();
        pageData.setItems(items);
        pageData.setTotal(total);
        response.setData(pageData);
        
        return response;
    }
}

@Data
class PageData<T> {
    private List<T> items;
    private Long total;
}
