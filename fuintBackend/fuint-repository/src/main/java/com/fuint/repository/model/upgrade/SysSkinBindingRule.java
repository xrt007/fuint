package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("sys_skin_binding_rule")
public class SysSkinBindingRule implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Integer merchantId;
    private Integer storeId;
    private String scopeType;
    private Long skinId;
    private Long bindDiyPageId;
    private Integer allowUserSwitch;
    private Date startTime;
    private Date endTime;
    private Integer priority;
    private Integer status;
    private String remark;
    private Date createTime;
    private Date updateTime;
}
