package com.example.demo.pojo;
import lombok.Data;

@Data
public class Menu {
    private Long id;
    private Long parentId;
    private String title;
    private String path;
    private String component;
    private String icon;
    private Integer sortNum;

}