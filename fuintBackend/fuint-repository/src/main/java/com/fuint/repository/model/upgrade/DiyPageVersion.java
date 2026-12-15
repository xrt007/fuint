package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("diy_page_version")
public class DiyPageVersion implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long pageId;
    private Integer versionNo;
    private String schemaJson;
    private String schemaHash;
    private String changeLog;
    private String publishBy;
    private Date publishTime;
}
