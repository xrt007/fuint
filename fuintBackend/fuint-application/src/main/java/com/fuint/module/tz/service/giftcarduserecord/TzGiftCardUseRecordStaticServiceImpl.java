package com.fuint.module.tz.service.giftcarduserecord;

import com.fuint.repository.tz.mapper.giftcardgroup.TzGiftCardGroupMapper;
import com.fuint.repository.tz.mapper.giftcarduserecord.TzGiftCardUseRecordMapper;
import com.fuint.repository.tz.mapper.giftcarduserecordpay.TzGiftCardUseRecordPayMapper;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

@Service
@Slf4j
public class TzGiftCardUseRecordStaticServiceImpl implements TzGiftCardUseRecordStaticService {

    private static final Logger giftLog = LoggerFactory.getLogger("giftLog");

    /**
     * 礼品卡使用记录Mapper接口
     */
    @Resource
    private TzGiftCardUseRecordMapper giftCardUseRecordMapper;

    @Resource
    private TzGiftCardUseRecordPayMapper giftCardUseRecordPayMapper;

    @Resource
    private TzGiftCardGroupMapper giftCardGroupMapper;


    @Override
    public TzGiftCardUseRecordDO getStaticData(TzGiftCardUseRecordDO giftCardUseRecordDO) {
        return giftCardUseRecordMapper.getStaticData(giftCardUseRecordDO);
    }

    @Override
    public List<TzGiftCardUseRecordDO> getStaticDataList(TzGiftCardUseRecordDO giftCardUseRecord) {
        return giftCardUseRecordMapper.getStaticDataList(giftCardUseRecord);
    }
}
