package com.xxx.common.entity.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 对应表：audit_log
 */
@Data
public class AuditLog {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String operateCode;
    private String operationContent;
    private Integer isDelete;
    private LocalDateTime createTime;
    private String createUser;
    private LocalDateTime updateTime;
    private String updateUser;
}
