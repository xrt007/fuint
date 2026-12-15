package com.fuint.module.tz.service.shopproptype;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.tz.controller.admin.shopproptype.vo.*;
import com.fuint.repository.tz.mapper.shoppropdata.TzShopPropDataMapper;
import com.fuint.repository.tz.mapper.shopproptype.TzShopPropTypeMapper;
import com.fuint.repository.tz.model.shoppropdata.TzShopPropDataDO;
import com.fuint.repository.tz.model.shopproptype.TzShopPropTypeDO;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.fuint.module.tz.enums.ErrorCodeConstants.SHOP_PROP_TYPE_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.SHOP_PROP_TYPE_NOT_EXISTS;


/**
 * 店铺属性 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzShopPropTypeServiceImpl extends ServiceImpl<TzShopPropTypeMapper, TzShopPropTypeDO> implements TzShopPropTypeService {

    @Resource
    private TzShopPropTypeMapper tzShopPropTypeMapper;

    @Resource
    private TzShopPropDataMapper tzShopPropDataMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Caching(evict = {
            @CacheEvict(cacheNames = "listByPropType", allEntries = true),
            @CacheEvict(cacheNames = "ShopPropDataCache", allEntries = true)
    })
    public Long createShopPropType(TzShopPropTypeSaveReqVO createReqVO) {
        // 插入
        TzShopPropTypeDO shopPropType = BeanUtils.toBean(createReqVO, TzShopPropTypeDO.class);
        tzShopPropTypeMapper.insert(shopPropType);


        // 返回
        return shopPropType.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Caching(evict = {
            @CacheEvict(cacheNames = "listByPropType", allEntries = true),
            @CacheEvict(cacheNames = "ShopPropDataCache", allEntries = true)
    })
    public void updateShopPropType(TzShopPropTypeSaveReqVO updateReqVO) {
        // 校验存在
        TzShopPropTypeDO old = this.validateShopPropTypeExists(updateReqVO.getId());
        // 更新
        TzShopPropTypeDO updateObj = BeanUtils.toBean(updateReqVO, TzShopPropTypeDO.class);
        tzShopPropTypeMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    @Caching(evict = {
            @CacheEvict(cacheNames = "listByPropType", allEntries = true),
            @CacheEvict(cacheNames = "ShopPropDataCache", allEntries = true)
    })
    public void updateShopPropTypeStatus(TzShopPropTypeUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        tzShopPropTypeMapper.update(new LambdaUpdateWrapper<TzShopPropTypeDO>()
                .eq(null != updateReqVO.getId(), TzShopPropTypeDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), TzShopPropTypeDO::getId, updateReqVO.getIds())
                .set(StrUtil.isNotBlank(updateReqVO.getIsSys()), TzShopPropTypeDO::getIsSys, updateReqVO.getIsSys())
                .set(StrUtil.isNotBlank(updateReqVO.getStatus()), TzShopPropTypeDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Caching(evict = {
            @CacheEvict(cacheNames = "listByPropType", allEntries = true),
            @CacheEvict(cacheNames = "ShopPropDataCache", allEntries = true)
    })
    public void deleteShopPropType(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzShopPropTypeDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzShopPropTypeDO db = tzShopPropTypeMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzShopPropTypeMapper.deleteBatchIds(ids);
        }

    }

    private TzShopPropTypeDO validateShopPropTypeExists(Long id) {
        TzShopPropTypeDO vo = tzShopPropTypeMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(SHOP_PROP_TYPE_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzShopPropTypeDO getShopPropType(Long id) {
        TzShopPropTypeDO res = tzShopPropTypeMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzShopPropTypeDO getShopPropType(TzShopPropTypePageReqVO reqVO) {
        QueryWrapper<TzShopPropTypeDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzShopPropTypeDO.class);
        query.last("limit 1");
        TzShopPropTypeDO res = tzShopPropTypeMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzShopPropTypeDO> getShopPropTypeList(TzShopPropTypePageReqVO reqVO) {
        QueryWrapper<TzShopPropTypeDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzShopPropTypeDO.class);
        List<TzShopPropTypeDO> res = tzShopPropTypeMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzShopPropTypeDO> getShopPropTypePage(TzShopPropTypePageReqVO pageReqVO) {
        return getShopPropTypePage(pageReqVO, true);
    }

    @Override
    public PageResult<TzShopPropTypeDO> getShopPropTypePage(TzShopPropTypePageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzShopPropTypeDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzShopPropTypeDO> query = QueryHelperMybatisPlus.buildQuery(pageReqVO, TzShopPropTypeDO.class);
        IPage<TzShopPropTypeDO> mpPage = tzShopPropTypeMapper.selectPage(page, query);
        // 转换返回
        List<TzShopPropTypeDO> res = mpPage.getRecords();
        if (null != withBindRel && withBindRel) {
            if (null != res) {
                Binder.bind(res);
            }
        }
        return new PageResult<>(res, mpPage.getTotal());
    }

    /**
     * 导入数据
     *
     * @param file            导入的数据文件
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     */
    @Transactional(readOnly = false)
    @Override
    public String importData(MultipartFile file, Boolean isUpdateSupport) {
        if (file == null) {
            throw ServiceExceptionUtil.exception(SHOP_PROP_TYPE_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzShopPropTypeRespVO> list = ei.getDataList(TzShopPropTypeRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzShopPropTypeDO> dos = BeanUtils.toBean(list, TzShopPropTypeDO.class);
                String failMsg = "";
                for (TzShopPropTypeDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzShopPropTypeMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(SHOP_PROP_TYPE_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }


    @Override
    @Cacheable(cacheNames = "listByPropType", key = "#propType + '_1'")
    public List<ShopPropVo> listByPropType(String propType) {
        if (StrUtil.isBlank(propType)) {
            List<TzShopPropTypeDO> list = list(new LambdaQueryWrapper<TzShopPropTypeDO>().eq(TzShopPropTypeDO::getStatus, 0));
            List<TzShopPropDataDO> listChild = tzShopPropDataMapper.selectList(new LambdaQueryWrapper<TzShopPropDataDO>()
                    .eq(TzShopPropDataDO::getStatus, 0));
            Map<String, List<TzShopPropDataDO>> listChildMap = listChild.stream().collect(Collectors.groupingBy(TzShopPropDataDO::getPropType));
            return list.stream().map(item -> {
                List<TzShopPropDataDO> temp = listChildMap.get(item.getPropType());
                if (null == temp) {
                    return new ShopPropVo(item.getId(), item.getPropName(), item.getPropType(), true);
                } else {
                    return new ShopPropVo(item.getId(), item.getPropName(), item.getPropType(), false, temp.stream().map(itemT -> {
                        return new ShopPropVo(itemT.getPropId(), itemT.getPropLabel(), itemT.getPropValue(), true);
                    }).collect(Collectors.toList()));
                }
            }).collect(Collectors.toList());
        } else {
            List<TzShopPropDataDO> list = tzShopPropDataMapper.selectList(new LambdaQueryWrapper<TzShopPropDataDO>()
                    .eq(TzShopPropDataDO::getStatus, 0)
                    .eq(TzShopPropDataDO::getPropType, propType));
            return (List<ShopPropVo>) list.stream().map(item -> {
                return new ShopPropVo(item.getPropId(), item.getPropLabel(), item.getPropValue(), true);
            }).collect(Collectors.toList());
        }
    }
}
