package com.fuint.repository.tz.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 礼品卡Entity
 *
 * @author yunchao
 * @version 2019-11
 */
@Getter
@Setter
@TableName("tz_gift_card")
public class GiftCardVo extends TzGiftCardDO implements Serializable {

    @TableField(exist = false)
    private String startTimeStart;
    @TableField(exist = false)
    private String startTimeEnd;
    @TableField(exist = false)
    private String createDateStart;
    @TableField(exist = false)
    private String createDateEnd;
    @TableField(exist = false)
    private String startTimeStr;
    @TableField(exist = false)
    private Long cardNoStart;
    @TableField(exist = false)
    private Long cardNoEnd;


    @TableField(exist = false)
    private String endTimeStart;
    @TableField(exist = false)
    private String endTimeEnd;
    @TableField(exist = false)
    private String endTimeStr;
    @TableField(exist = false)
    private Long totalCount;

    @TableField(exist = false)
    public Integer putonStatusUpdate;

    /**
     * 剩余金额
     */
    @TableField(exist = false)
    public String leftAmount;
    @TableField(exist = false)
    public BigDecimal limit;

    @TableField(exist = false)
    private String yearMonthDay;
    @TableField(exist = false)
    private String yearMonth;
    @TableField(exist = false)
    private boolean countFlag;
    @TableField(exist = false)
    private boolean groupByTotalAmount;
    @TableField(exist = false)
    private boolean sellerFlag;
    @TableField(exist = false)
    private boolean settlementFlag;

    @TableField(exist = false)
    public String cashierId;

    @TableField(exist = false)
    public String urlPrefix;

    @TableField(exist = false)
    public String shopSn;

    @TableField(exist = false)
    public Integer putonStatusStart;
    @ExcelFields(value = {
            @ExcelField(title = "卡号", attrName = "cardNo", align = ExcelField.Align.CENTER, sort = 10),
            @ExcelField(title = "二维码链接", attrName = "cardUrl", align = ExcelField.Align.CENTER, width = 80 * 256, sort = 30),
    }, dataType = 1)
    @TableField(exist = false)
    public String cardUrl;

    @Override
    @ExcelFields({
            @ExcelField(title = "卡号", attrName = "cardNo", align = ExcelField.Align.CENTER, sort = 10),
//            @ExcelField(title="密码", attrName="cardPass", align= ExcelField.Align.CENTER, sort=20),
            @ExcelField(title = "卡面金额", attrName = "totalAmount", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "发售渠道", attrName = "sellChannel", align = ExcelField.Align.CENTER, sort = 35, dictType = "tz_gift_card_sell_channel"),
            @ExcelField(title = "已使用金额", attrName = "useAmount", align = ExcelField.Align.CENTER, sort = 40),
            @ExcelField(title = "开始有效期", attrName = "startTime", align = ExcelField.Align.CENTER, sort = 70, dataFormat = "yyyy.MM.dd"),
            @ExcelField(title = "结束有效期", attrName = "endTime", align = ExcelField.Align.CENTER, sort = 80, dataFormat = "yyyy.MM.dd"),
            @ExcelField(title = "状态", attrName = "putonStatus", align = ExcelField.Align.CENTER, sort = 90, dictType = "tz_gift_card_puton_status", type = ExcelField.Type.EXPORT),
//            @ExcelField(title="用户姓名", attrName="user.nickName", align= ExcelField.Align.CENTER, sort=100),
//            @ExcelField(title="用户手机", attrName="user.mobile", align= ExcelField.Align.CENTER, sort=110),
    })
    public Long getGiftCardId() {
        return super.getGiftCardId();
    }
}
