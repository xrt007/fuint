package com.fuint.module.system.service.dictdata;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataPageReqVO;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataSaveReqVO;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataUpdateStatusReqVO;
import com.fuint.repository.system.model.dictdata.SystemDictDataDO;
import org.springframework.lang.Nullable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.Collection;
import java.util.List;

/**
 * 字典数据 Service 接口
 *
 * @author yunchao
 */
public interface SystemDictDataService extends IService<SystemDictDataDO> {

    /**
     * 创建字典数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDictData(@Valid SystemDictDataSaveReqVO createReqVO);

    /**
     * 更新字典数据
     *
     * @param updateReqVO 更新信息
     */
    void updateDictData(@Valid SystemDictDataSaveReqVO updateReqVO);

    /**
     * 更新字典数据状态
     *
     * @param updateReqVO 更新状态
     */
    void updateDictDataStatus(SystemDictDataUpdateStatusReqVO updateReqVO);

    /**
     * 删除字典数据
     *
     * @param ids 编号
     */
    void deleteDictData(List<Long> ids);

    /**
     * 获得字典数据
     *
     * @param id 编号
     * @return 字典数据
     */
    SystemDictDataDO getDictData(Long id);

    SystemDictDataDO getDictData(SystemDictDataPageReqVO reqVO);

    /**
     * 获得字典数据列表
     *
     * @param reqVO 查询条件
     * @return 字典数据列表
     */
    List<SystemDictDataDO> getDictDataList(SystemDictDataPageReqVO reqVO);

    /**
     * 获得字典数据分页
     *
     * @param pageReqVO 分页查询
     * @return 字典数据分页
     */
    PageResult<SystemDictDataDO> getDictDataPage(SystemDictDataPageReqVO pageReqVO);

    PageResult<SystemDictDataDO> getDictDataPage(SystemDictDataPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入字典数据
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);


    List<SystemDictDataDO> getDictDataList(Integer status, String dictType);

    /**
     * 获得指定字典类型的数据数量
     *
     * @param dictType 字典类型
     * @return 数据数量
     */
    long getDictDataCountByDictType(String dictType);

    /**
     * 校验字典数据们是否有效。如下情况，视为无效：
     * 1. 字典数据不存在
     * 2. 字典数据被禁用
     *
     * @param dictType 字典类型
     * @param values   字典数据值的数组
     */
    void validateDictDataList(String dictType, Collection<String> values);

    /**
     * 获得指定的字典数据
     *
     * @param dictType 字典类型
     * @param value    字典数据值
     * @return 字典数据
     */
    SystemDictDataDO getDictData(String dictType, String value);

    /**
     * 解析获得指定的字典数据，从缓存中
     *
     * @param dictType 字典类型
     * @param label    字典数据标签
     * @return 字典数据
     */
    SystemDictDataDO parseDictData(String dictType, String label);

    /**
     * 获得指定数据类型的字典数据列表
     *
     * @param dictType 字典类型
     * @return 字典数据列表
     */
    List<SystemDictDataDO> getDictDataListByDictType(String dictType);

    String getDictLabel(String dictType, String value, String defaultLabel);

    List<SystemDictDataDO> getDictList(String dictType);
}
