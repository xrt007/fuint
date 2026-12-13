/*
 * Copyright (c) 2018-2999 广州亚米信息科技有限公司 All rights reserved.
 *
 * https://www.gz-yami.com/
 *
 * 未经允许，不可做商业用途！
 *
 * 版权所有，侵权必究！
 */

package com.fuint.module.schedule;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.alibaba.fastjson.JSON;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.fuint.common.enums.SettingTypeEnum;
import com.fuint.common.filter.merchant.MerchantContextHolder;
import com.fuint.common.filter.merchant.util.MerchantUtils;
import com.fuint.common.filter.store.StoreContextHolder;
import com.fuint.common.service.SettingService;
import com.fuint.common.service.StoreService;
import com.fuint.module.tz.service.giftcard.TzGiftCardCacheService;
import com.fuint.module.tz.service.giftcard.TzGiftCardService;
import com.fuint.repository.model.MtSetting;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.vo.ConfigShopSetting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

import static com.fuint.common.enums.SettingTypeEnum.GIFG_CARD_SETTING_IMPORT;


@Component("shopDetailTask")
@Slf4j
public class ShopDetailTask {


    @Autowired
    private StoreService storeService;
    @Autowired
    private SettingService settingService;
    @Autowired
    private TzGiftCardCacheService tzGiftCardCacheService;

    public void shopDetailImportConfighzh () {
        log.info("ShopDetailTask start");
        MerchantContextHolder.setIgnore(true);
        StoreContextHolder.setIgnore(true);
        List<MtSetting> configList = MerchantUtils.executeIgnoreAll(()-> settingService.list(new LambdaQueryWrapper<MtSetting>().likeRight(MtSetting::getType, GIFG_CARD_SETTING_IMPORT.getKey())));
        if (CollUtil.isNotEmpty(configList)) {
            for (MtSetting sysConfig : configList) {
                String paramValue = sysConfig.getValue();
                if (StrUtil.isBlank(paramValue)) {
                    continue;
                }
                ConfigShopSetting configShopSetting = JSON.parseObject(paramValue, ConfigShopSetting.class);
                if (null == configShopSetting) {
                    continue;
                }
                // 更新
                storeService.update(new MtStore(), new LambdaUpdateWrapper<MtStore>()
                        .eq(MtStore::getId, configShopSetting.getStoreId())
                        .set(MtStore::getGiftCardOpenFlag, configShopSetting.getGiftCardOpenFlag())
                );

                MtSetting config = BeanUtils.toBean(sysConfig, MtSetting.class);
                config.setId(null);
                config.setType(SettingTypeEnum.GIFG_CARD_SETTING.getKey());
                config.setName(SettingTypeEnum.GIFG_CARD_SETTING.getKey());
                settingService.save(config);

            }
            // 删除
            settingService.deleteSetting(configList.stream().map(MtSetting::getId).collect(Collectors.toList()));
        }
        log.info("ShopDetailTask end");
    }

}
