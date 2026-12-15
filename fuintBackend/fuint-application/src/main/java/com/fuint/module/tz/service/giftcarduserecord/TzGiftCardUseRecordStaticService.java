package com.fuint.module.tz.service.giftcarduserecord;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordPageReqVO;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 礼品卡使用记录 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardUseRecordStaticService {

    TzGiftCardUseRecordDO getStaticData(TzGiftCardUseRecordDO giftCardUseRecordDO);

    List<TzGiftCardUseRecordDO> getStaticDataList(TzGiftCardUseRecordDO giftCardUseRecord);
}
