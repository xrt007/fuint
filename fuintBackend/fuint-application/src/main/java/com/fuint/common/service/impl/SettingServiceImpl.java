package com.fuint.common.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.common.dto.ParamDto;
import com.fuint.common.enums.PayTypeEnum;
import com.fuint.common.enums.PlatformTypeEnum;
import com.fuint.framework.annoation.OperationServiceLog;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingPageReqVO;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingRespVO;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingSaveReqVO;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingUpdateStatusReqVO;
import com.fuint.repository.mapper.MtSettingMapper;
import com.fuint.repository.mapper.MtStoreMapper;
import com.fuint.repository.model.MtSetting;
import com.fuint.common.enums.StatusEnum;
import com.fuint.common.service.SettingService;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.utils.StringUtil;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.AllArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.fuint.module.mt.enums.ErrorCodeConstants.SETTING_IMPORT_FAIL;
import static com.fuint.module.mt.enums.ErrorCodeConstants.SETTING_NOT_EXISTS;

/**
 * 配置业务接口实现类
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Service
@AllArgsConstructor
public class SettingServiceImpl extends ServiceImpl<MtSettingMapper, MtSetting> implements SettingService {

    /**
     * 系统环境变量
     * */
    private Environment env;

    private MtSettingMapper mtSettingMapper;

    private MtStoreMapper mtStoreMapper;

    /**
     * 删除配置
     *
     * @param  merchantId 商户ID
     * @param  type 类型
     * @param  name 配置名称
     * @throws BusinessCheckException
     * @return
     */
    @Override
    @OperationServiceLog(description = "删除配置信息")
    public void removeSetting(Integer merchantId, String type, String name) {
        MtSetting info = querySettingByName(merchantId, type, name);
        if (info != null) {
            mtSettingMapper.deleteById(info.getId());
        }
        return;
    }

    /**
     * 保存配置
     *
     * @param  mtSetting 配置参数
     * @throws BusinessCheckException
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OperationServiceLog(description = "保存配置信息")
    public MtSetting saveSetting(MtSetting mtSetting) {
        MtSetting settingInfo = querySettingByName(mtSetting.getMerchantId(), mtSetting.getType(), mtSetting.getName());
        if (null != settingInfo) {
            if (mtSetting.getValue() != null) {
                settingInfo.setValue(mtSetting.getValue());
            }
            if (mtSetting.getDescription() != null) {
                settingInfo.setDescription(mtSetting.getDescription());
            }
            if (StringUtil.isNotEmpty(mtSetting.getOperator())) {
                settingInfo.setOperator(mtSetting.getOperator());
            }
            if (mtSetting.getUpdateTime() != null) {
                settingInfo.setUpdateTime(mtSetting.getUpdateTime());
            }
            if (mtSetting.getStatus() != null) {
                settingInfo.setStatus(mtSetting.getStatus());
            }
            if (mtSetting.getType() != null) {
                settingInfo.setType(mtSetting.getType());
            }
            mtSettingMapper.updateById(settingInfo);
        } else {
            // 创建配置
            if (mtSetting.getName() != null && mtSetting.getValue() != null) {
                mtSetting.setCreateTime(new Date());
                mtSetting.setStatus(StatusEnum.ENABLED.getKey());
                mtSettingMapper.insert(mtSetting);
            }
        }

        return mtSetting;
    }

    /**
     * 获取配置列表
     *
     * @param  merchantId 商户ID
     * @param  type 配置类型
     * @throws BusinessCheckException
     * @return
     */
    @Override
    public List<MtSetting> getSettingList(Integer merchantId, String type) {
        return mtSettingMapper.querySettingByType(merchantId, type);
    }

    /**
     * 根据ID获取配置信息
     *
     * @param  merchantId 商户ID
     * @param  type 类型
     * @param  name 配置名称
     * @throws BusinessCheckException
     * @return
     */
    @Override
    public MtSetting querySettingByName(Integer merchantId, String type, String name) {
        return mtSettingMapper.querySettingByName(merchantId, 0, type, name);
    }

    /**
     * 根据ID获取配置信息
     *
     * @param  merchantId 商户ID
     * @param  storeId 店铺ID
     * @param  type 类型
     * @param  name 配置名称
     * @throws BusinessCheckException
     * @return
     */
    @Override
    public MtSetting querySettingByName(Integer merchantId, Integer storeId, String type, String name) {
        return mtSettingMapper.querySettingByName(merchantId, storeId, type, name);
    }

    /**
     * 获取系统上传的根路径
     *
     * @return
     * */
    @Override
    public String getUploadBasePath() {
        String basePath = env.getProperty("images.upload.url");
        String mode = env.getProperty("aliyun.oss.mode");

        if (mode == null) {
            return basePath;
        } else {
            if (mode.equals("1")) {
                String domain = env.getProperty("aliyun.oss.domain");
                if (StringUtil.isNotEmpty(domain)) {
                    basePath = domain;
                }
            }
        }

        return basePath;
    }

    /**
     * 获取支付方式列表
     *
     * @param platform 平台
     * @return
     * */
    @Override
    public List<ParamDto> getPayTypeList(String platform) {
        List<ParamDto> payTypeList = new ArrayList<>();

        // 微信jsapi
        ParamDto jsApi = new ParamDto();
        jsApi.setKey(PayTypeEnum.JSAPI.getKey());
        jsApi.setValue(PayTypeEnum.JSAPI.getKey());
        jsApi.setName(PayTypeEnum.JSAPI.getValue());

        // 余额支付
        ParamDto balance = new ParamDto();
        balance.setKey(PayTypeEnum.BALANCE.getKey());
        balance.setValue(PayTypeEnum.BALANCE.getKey());
        balance.setName(PayTypeEnum.BALANCE.getValue());
        payTypeList.add(balance);

        // 扫码支付
        ParamDto micro = new ParamDto();
        micro.setKey(PayTypeEnum.MICROPAY.getKey());
        micro.setValue(PayTypeEnum.MICROPAY.getKey());
        micro.setValue(PayTypeEnum.MICROPAY.getValue());

        // 微信公众号号
        if (platform.equals(PlatformTypeEnum.MP_WEIXIN.getCode())) {
            payTypeList.add(jsApi);
        }

        return payTypeList;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createSetting(MtSettingSaveReqVO createReqVO) {
        // 插入
        MtSetting setting = BeanUtils.toBean(createReqVO, MtSetting.class);
        mtSettingMapper.insert(setting);


        // 返回
        return setting.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSetting(MtSettingSaveReqVO updateReqVO) {
        // 校验存在
        MtSetting old = this.validateSettingExists(updateReqVO.getId());
        // 更新
        MtSetting updateObj = BeanUtils.toBean(updateReqVO, MtSetting.class);
        mtSettingMapper.updateById(updateObj);
    }



    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSettingStatus(MtSettingUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        mtSettingMapper.update(new LambdaUpdateWrapper<MtSetting>()
                .eq(null != updateReqVO.getId(), MtSetting::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), MtSetting::getId, updateReqVO.getIds())
                .set(StrUtil.isNotBlank(updateReqVO.getStatus()), MtSetting::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSetting(List<Integer> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<MtSetting> dataList = new ArrayList<>();
            // 删除
            for (Integer id : ids) {
                MtSetting db = mtSettingMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            mtSettingMapper.deleteBatchIds(ids);
        }

    }

    private MtSetting validateSettingExists(Integer id) {
        MtSetting vo = mtSettingMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(SETTING_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public MtSetting getSetting(Integer id) {
        MtSetting res = mtSettingMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public MtSetting getSetting(MtSettingPageReqVO reqVO) {
        QueryWrapper<MtSetting> query = QueryHelperMybatisPlus.buildQuery(reqVO, MtSetting.class);
        query.last("limit 1");
        MtSetting res = mtSettingMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<MtSetting> getSettingList(MtSettingPageReqVO reqVO) {
        QueryWrapper<MtSetting> query = QueryHelperMybatisPlus.buildQuery(reqVO, MtSetting.class);
        List<MtSetting> res = mtSettingMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<MtSetting> getSettingPage(MtSettingPageReqVO pageReqVO) {
        return getSettingPage(pageReqVO, true);
    }

    @Override
    public PageResult<MtSetting> getSettingPage(MtSettingPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<MtSetting> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<MtSetting> query = (QueryWrapper<MtSetting>) QueryHelperMybatisPlus.buildQuery(pageReqVO, MtSetting.class);
        IPage<MtSetting> mpPage = mtSettingMapper.selectPage(page, query);
        // 转换返回
        List<MtSetting> res = mpPage.getRecords();
        if (null != withBindRel && withBindRel) {
            if (null != res) {
                Binder.bind(res);
            }
        }
        return new PageResult<>(res, mpPage.getTotal());
    }

    /**
     * 导入数据
     * @param file 导入的数据文件
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     */
    @Transactional(readOnly=false)
    @Override
    public String importData(MultipartFile file, Boolean isUpdateSupport) {
        if (file == null){
            throw ServiceExceptionUtil.exception(SETTING_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<MtSettingRespVO> list = ei.getDataList(MtSettingRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<MtSetting> dos = BeanUtils.toBean(list, MtSetting.class);
                String failMsg = "";
                for (MtSetting data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        mtSettingMapper.insert(data);
                        successNum++;
                        successMsg.append("<br/>" + successNum + "、导入成功");
                    } catch (Exception e) {
                        failureNum++;
                        String msg = "<br/>" + failureNum + "、导入失败：";
                        msg += e.getMessage();
                        failureMsg.append(msg);
                        log.error(msg, e);
                    }
                }
            } else {
                failureNum++;
                failureMsg.append("数据模板解析失败（请使用导入界面的下载模板填写数据导入）或者模板数据为空");
            }
        } catch (Exception e) {
            failureNum += 1;
            failureMsg.append(e.getMessage());
            log.error(e.getMessage(), e);
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw ServiceExceptionUtil.exception(SETTING_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public MtSetting getConfig(String type, String name) {
        MtSetting setting = mtSettingMapper.selectOne(new LambdaQueryWrapper<MtSetting>()
                .eq(MtSetting::getType, type)
                .eq(MtSetting::getName, name)
                .eq(MtSetting::getMerchantId, 0)
                .eq(MtSetting::getStoreId, 0)
                .eq(MtSetting::getStatus, "A")
        );
        return setting;
    }
    @Override
    public Integer getConfigInteger(String type, String name, Integer defaultValue) {
        MtSetting setting = getConfig(type, name);
        return null == setting || !NumberUtil.isInteger(setting.getValue()) ? defaultValue : Integer.valueOf(setting.getValue());
    }

    @Override
    public Integer getConfigInteger(String type, Integer defaultValue) {
        MtSetting setting = getConfig(type, type);
        return null == setting || !NumberUtil.isInteger(setting.getValue()) ? defaultValue : Integer.valueOf(setting.getValue());
    }

    @Override
    public Integer getConfigInteger(Long storeId, String type, Integer defaultValue) {
        MtSetting setting = mtSettingMapper.querySettingByName(mtStoreMapper.getMerchantIdByStoreId(storeId.intValue()), storeId.intValue(), type, type);
        return null == setting || !NumberUtil.isInteger(setting.getValue()) ? defaultValue : Integer.valueOf(setting.getValue());
    }

    @Override
    public Integer getConfigInteger(Long storeId, String type, String name, Integer defaultValue) {
        MtSetting setting = mtSettingMapper.querySettingByName(mtStoreMapper.getMerchantIdByStoreId(storeId.intValue()), storeId.intValue(), type, name);
        return null == setting || !NumberUtil.isInteger(setting.getValue()) ? defaultValue : Integer.valueOf(setting.getValue());
    }

    @Override
    public String getConfigString(Long storeId, String type) {
        return getConfigString(storeId, type, type);
    }

    @Override
    public <T> T getConfigJsonObj(Long storeId, String type, Class<T> clazz) {
        return getConfigJsonObj(storeId, type, type, clazz);
    }

    @Override
    public String getConfigString(Long storeId, String type, String name) {
        MtSetting setting = mtSettingMapper.querySettingByName(mtStoreMapper.getMerchantIdByStoreId(storeId.intValue()), storeId.intValue(), type, name);
        return setting != null ? setting.getValue() : null;
    }

    @Override
    public <T> T getConfigJsonObj(Long storeId, String type, String name, Class<T> clazz) {
        String val = getConfigString(storeId, type, name);
        return StringUtil.isNotEmpty(val) ? JSON.parseObject(val, clazz) : null;
    }
}
