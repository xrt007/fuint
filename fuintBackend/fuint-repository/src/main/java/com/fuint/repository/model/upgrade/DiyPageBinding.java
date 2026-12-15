package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("diy_page_binding")
public class DiyPageBinding implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Integer merchantId;
    private Long pageId;
    private String bindType;
    private Integer storeId;
    private Long skinId;
    private Date startTime;
    private Date endTime;
    private Integer priority;
    private Integer status;
    private Date createTime;
}
