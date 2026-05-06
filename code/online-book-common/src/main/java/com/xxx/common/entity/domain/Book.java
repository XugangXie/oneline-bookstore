package com.xxx.common.entity.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 对应表：book
 */
@Data
public class Book {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private String publisher;
    private LocalDateTime publishDate;
    /** 定价，单位：分 */
    private Integer price;
    /** 最低价，单位：分 */
    private Integer minPrice;
    /** 最高价，单位：分 */
    private Integer maxPrice;
    private String description;
    private String tag;
    /** 图书类型：EBOOK, PRINTED, AUDIO */
    private String bookType;
    private Integer isDelete;
    private LocalDateTime createTime;
    private String createUser;
    private LocalDateTime updateTime;
    private String updateUser;
}
