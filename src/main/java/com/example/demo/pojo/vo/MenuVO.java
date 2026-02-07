package com.example.demo.pojo.vo;
import lombok.Data;
import java.util.List;

@Data
public class MenuVO {
    private Long id;
    private Long parentId;
    private String title;
    private String path;
    private String component;
    private String icon;
    private Integer sortNum;
    // 💡 关键：存放子菜单
    private List<MenuVO> children;
}