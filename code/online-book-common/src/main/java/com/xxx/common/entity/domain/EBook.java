package com.xxx.common.entity.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 对应表：e_book
 */
@Data
public class EBook {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long bookId;
    /** 文件大小 MB */
    private BigDecimal fileSize;
    /** 电子书格式：EPUB, PDF */
    private String format;
    private Integer isDelete;
    private LocalDateTime createTime;
    private String createUser;
    private LocalDateTime updateTime;
    private String updateUser;
}
