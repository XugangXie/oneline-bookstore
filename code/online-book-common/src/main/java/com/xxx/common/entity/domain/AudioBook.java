package com.xxx.common.entity.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 对应表：audio_book
 */
@Data
public class AudioBook {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long bookId;
    /** 播放时长，单位：分钟 */
    private Integer duration;
    private String narrator;
    private Integer isDelete;
    private LocalDateTime createTime;
    private String createUser;
    private LocalDateTime updateTime;
    private String updateUser;
}
