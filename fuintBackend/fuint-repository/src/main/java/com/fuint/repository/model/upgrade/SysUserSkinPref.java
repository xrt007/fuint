package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("sys_user_skin_pref")
public class SysUserSkinPref implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Integer merchantId;
    private Integer userId;
    private Long skinId;
    private Date updateTime;
}
