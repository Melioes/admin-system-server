package com.example.demo.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * 分页结果通用包装类
 * @param <T> 泛型：可以是 User, Song, Order 等任何 POJO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {

    private Long total;        // 总条数
    private List<T> list;      // 数据列表
    private Integer pageNum;   // 当前页码
    private Integer pageSize;  // 每页大小
}