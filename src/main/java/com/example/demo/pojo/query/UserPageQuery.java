package com.example.demo.pojo.query;

import lombok.Data;

@Data
public class UserPageQuery {
    // 💡 给默认值，前端不传时直接生效
    private Integer pageNum = 1;
    private Integer pageSize = 10;

    // 业务查询条件
    private String username;
    private String gender; // 假设你的 User 表有性别字段
}