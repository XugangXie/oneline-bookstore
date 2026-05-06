package com.xxx.common.entity.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 对应表：printed_book
 */
@Data
public class PrintedBook {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long bookId;
    private Integer pageCount;
    /** 重量，单位：克 */
    private Integer weight;
    private Integer isDelete;
    private LocalDateTime createTime;
    private String createUser;
    private LocalDateTime updateTime;
    private String updateUser;
}
