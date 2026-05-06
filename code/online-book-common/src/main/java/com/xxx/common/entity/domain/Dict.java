package com.xxx.common.entity.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 对应表：dict
 */
@Data
public class Dict {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String domain;
    private String code;
    private String name;
    private Integer isDelete;
    private LocalDateTime createTime;
    private String createUser;
    private LocalDateTime updateTime;
    private String updateUser;
}
