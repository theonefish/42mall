package com.merchant.dto;

import lombok.Data;
import java.util.List;

/**
 * 分页响应DTO
 * 
 * 用于统一分页数据的响应格式
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
public class PageResponse<T> {
    
    /**
     * 数据列表
     */
    private List<T> content;
    
    /**
     * 当前页码
     */
    private int pageNumber;
    
    /**
     * 每页大小
     */
    private int pageSize;
    
    /**
     * 总记录数
     */
    private long totalElements;
    
    /**
     * 总页数
     */
    private int totalPages;
    
    /**
     * 是否为最后一页
     */
    private boolean last;
    
    /**
     * 是否为第一页
     */
    private boolean first;
    
    /**
     * 是否有下一页
     */
    private boolean hasNext;
    
    /**
     * 是否有上一页
     */
    private boolean hasPrevious;
    
    /**
     * 构造分页响应
     * 
     * @param content 数据列表
     * @param pageNumber 当前页码
     * @param pageSize 每页大小
     * @param totalElements 总记录数
     * @param totalPages 总页数
     * @param last 是否为最后一页
     * @param first 是否为第一页
     * @param hasNext 是否有下一页
     * @param hasPrevious 是否有上一页
     * @param <T> 泛型类型
     * @return PageResponse对象
     */
    public static <T> PageResponse<T> of(List<T> content, int pageNumber, int pageSize, 
                                        long totalElements, int totalPages, 
                                        boolean last, boolean first, 
                                        boolean hasNext, boolean hasPrevious) {
        PageResponse<T> response = new PageResponse<>();
        response.setContent(content);
        response.setPageNumber(pageNumber);
        response.setPageSize(pageSize);
        response.setTotalElements(totalElements);
        response.setTotalPages(totalPages);
        response.setLast(last);
        response.setFirst(first);
        response.setHasNext(hasNext);
        response.setHasPrevious(hasPrevious);
        return response;
    }
}
