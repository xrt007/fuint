package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("sys_skin_theme")
public class SysSkinTheme implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Integer merchantId;
    private String skinCode;
    private String skinName;
    private String category;
    private String mode;
    private String previewCover;
    private String skinConfigJson;
    private String configSha256;
    private String version;
    private Integer allowUserSelect;
    private Integer isBuiltin;
    private Integer status;
    private Integer sortOrder;
    private String createBy;
    private Date createTime;
    private String updateBy;
    private Date updateTime;
    @TableLogic
    private Integer deleted;
}
