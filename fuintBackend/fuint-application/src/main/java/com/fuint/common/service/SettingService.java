package com.fuint.common.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.common.dto.ParamDto;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingPageReqVO;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingSaveReqVO;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingUpdateStatusReqVO;
import com.fuint.repository.model.MtSetting;
import com.fuint.framework.exception.BusinessCheckException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 配置业务接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
public interface SettingService extends IService<MtSetting> {

    /**
     * 删除配置
     *
     * @param  merchantId 商户ID
     * @param  type 类型
     * @param  name 配置名称
     * @throws BusinessCheckException
     */
    void removeSetting(Integer merchantId, String type, String name) throws BusinessCheckException;

    /**
     * 保存配置
     *
     * @param  mtSetting
     * @throws BusinessCheckException
     */
    MtSetting saveSetting(MtSetting mtSetting) throws BusinessCheckException;

    /**
     * 获取配置列表
     *
     * @param  type 类型
     * @throws BusinessCheckException
     * @return
     */
    List<MtSetting> getSettingList(Integer merchantId, String type) throws BusinessCheckException;

    /**
     * 根据配置名称获取配置信息
     *
     * @param  merchantId 商户ID
     * @param  type 类型
     * @param  name 配置名称
     * @throws BusinessCheckException
     */
    MtSetting querySettingByName(Integer merchantId, String type, String name);

    /**
     * 根据配置名称获取配置信息
     *
     * @param  merchantId 商户ID
     * @param storeId 店铺ID
     * @param  type 类型
     * @param  name 配置名称
     * @throws BusinessCheckException
     */
    MtSetting querySettingByName(Integer merchantId, Integer storeId, String type, String name) throws BusinessCheckException;

    /**
     * 获取系统上传文件的根路径
     *
     * @return 本地配置或阿里云的oss域名
     * */
    String getUploadBasePath();

    /**
     * 获取支付方式列表
     *
     * @param platform 平台
     * @return
     * */
    List<ParamDto> getPayTypeList(String platform);

    /**
     * 创建全局设置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSetting(@Valid MtSettingSaveReqVO createReqVO);

    /**
     * 更新全局设置
     *
     * @param updateReqVO 更新信息
     */
    void updateSetting(@Valid MtSettingSaveReqVO updateReqVO);

    /**
     * 更新全局设置状态
     *
     * @param updateReqVO 更新状态
     */
    void updateSettingStatus(MtSettingUpdateStatusReqVO updateReqVO);

    /**
     * 删除全局设置
     *
     * @param ids 编号
     */
    void deleteSetting(List<Integer> ids);

    /**
     * 获得全局设置
     *
     * @param id 编号
     * @return 全局设置
     */
    MtSetting getSetting(Integer id);
    MtSetting getSetting(MtSettingPageReqVO reqVO);

    /**
     * 获得全局设置列表
     *
     * @param reqVO 查询条件
     * @return 全局设置列表
     */
    List<MtSetting> getSettingList(MtSettingPageReqVO reqVO);

    /**
     * 获得全局设置分页
     *
     * @param pageReqVO 分页查询
     * @return 全局设置分页
     */
    PageResult<MtSetting> getSettingPage(MtSettingPageReqVO pageReqVO);
    PageResult<MtSetting> getSettingPage(MtSettingPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入全局设置
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    String importData(MultipartFile file, Boolean isUpdateSupport);

    MtSetting getConfig(String type, String name);

    Integer getConfigInteger(String type, Integer defaultValue);
    Integer getConfigInteger(String type, String name, Integer defaultValue);

    Integer getConfigInteger(Long storeId, String type, Integer defaultValue);
    Integer getConfigInteger(Long storeId, String type, String name, Integer defaultValue);

    String getConfigString(Long storeId, String type);

    <T> T getConfigJsonObj(Long storeId, String type, Class<T> clazz);

    String getConfigString(Long storeId, String type, String name);

    <T> T getConfigJsonObj(Long storeId, String type, String name, Class<T> clazz);

}
