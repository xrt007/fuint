package com.fuint.module.tz.service.giftcardprod;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdRespVO;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdUpdateStatusReqVO;
import com.fuint.repository.tz.mapper.giftcardprod.TzGiftCardProdMapper;
import com.fuint.repository.tz.model.giftcardprod.TzGiftCardProdDO;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_PROD_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_PROD_NOT_EXISTS;


/**
 * 礼品卡商品关联信息 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardProdServiceImpl extends ServiceImpl<TzGiftCardProdMapper, TzGiftCardProdDO> implements TzGiftCardProdService {

    @Resource
    private TzGiftCardProdMapper tzGiftCardProdMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCardProd(TzGiftCardProdSaveReqVO createReqVO) {
        // 插入
        TzGiftCardProdDO giftCardProd = BeanUtils.toBean(createReqVO, TzGiftCardProdDO.class);
        tzGiftCardProdMapper.insert(giftCardProd);


        // 返回
        return giftCardProd.getGiftCardProdId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardProd(TzGiftCardProdSaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardProdDO old = this.validateGiftCardProdExists(updateReqVO.getGiftCardProdId());
        // 更新
        TzGiftCardProdDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardProdDO.class);
        tzGiftCardProdMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardProdStatus(TzGiftCardProdUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getGiftCardProdId() && CollUtil.isEmpty(updateReqVO.getGiftCardProdIds())) {
            return;
        }
        // 更新
        tzGiftCardProdMapper.update(new LambdaUpdateWrapper<TzGiftCardProdDO>()
                .eq(null != updateReqVO.getGiftCardProdId(), TzGiftCardProdDO::getGiftCardProdId, updateReqVO.getGiftCardProdId())
                .in(CollUtil.isNotEmpty(updateReqVO.getGiftCardProdIds()), TzGiftCardProdDO::getGiftCardProdId, updateReqVO.getGiftCardProdIds())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCardProd(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardProdDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardProdDO db = tzGiftCardProdMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardProdMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardProdDO validateGiftCardProdExists(Long id) {
        TzGiftCardProdDO vo = tzGiftCardProdMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_PROD_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardProdDO getGiftCardProd(Long id) {
        TzGiftCardProdDO res = tzGiftCardProdMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardProdDO getGiftCardProd(TzGiftCardProdPageReqVO reqVO) {
        QueryWrapper<TzGiftCardProdDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardProdDO.class);
        query.last("limit 1");
        TzGiftCardProdDO res = tzGiftCardProdMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardProdDO> getGiftCardProdList(TzGiftCardProdPageReqVO reqVO) {
        QueryWrapper<TzGiftCardProdDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardProdDO.class);
        List<TzGiftCardProdDO> res = tzGiftCardProdMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardProdDO> getGiftCardProdPage(TzGiftCardProdPageReqVO pageReqVO) {
        return getGiftCardProdPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardProdDO> getGiftCardProdPage(TzGiftCardProdPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardProdDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardProdDO> query = (QueryWrapper<TzGiftCardProdDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardProdDO.class);
        IPage<TzGiftCardProdDO> mpPage = tzGiftCardProdMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardProdDO> res = mpPage.getRecords();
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_PROD_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardProdRespVO> list = ei.getDataList(TzGiftCardProdRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzGiftCardProdDO> dos = BeanUtils.toBean(list, TzGiftCardProdDO.class);
                String failMsg = "";
                for (TzGiftCardProdDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzGiftCardProdMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_PROD_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
