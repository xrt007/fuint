package com.fuint.common.service.impl;

import cn.hutool.core.collection.CollUtil;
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
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.common.dto.StoreDto;
import com.fuint.common.enums.QrCodeEnum;
import com.fuint.common.enums.SettingTypeEnum;
import com.fuint.common.enums.StatusEnum;
import com.fuint.common.enums.YesOrNoEnum;
import com.fuint.common.service.MerchantService;
import com.fuint.common.service.StoreService;
import com.fuint.common.service.WeixinService;
import com.fuint.framework.annoation.OperationServiceLog;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.module.mt.controller.admin.store.vo.MtStorePageReqVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreRespVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreSaveReqVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreUpdateStatusReqVO;
import com.fuint.module.tz.controller.app.vo.ShopDataVo;
import com.fuint.repository.bean.StoreDistanceBean;
import com.fuint.repository.mapper.MtMerchantMapper;
import com.fuint.repository.mapper.MtSettingMapper;
import com.fuint.repository.mapper.MtStoreMapper;
import com.fuint.repository.model.MtMerchant;
import com.fuint.repository.model.MtSetting;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.vo.ConfigShopSetting;
import com.fuint.utils.StringUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

import static com.fuint.module.mt.enums.ErrorCodeConstants.STORE_IMPORT_FAIL;
import static com.fuint.module.mt.enums.ErrorCodeConstants.STORE_NOT_EXISTS;


/**
 * 店铺 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
@AllArgsConstructor
public class StoreServiceImpl extends ServiceImpl<MtStoreMapper, MtStore> implements StoreService {

    @Resource
    private MtStoreMapper mtStoreMapper;

    private MtMerchantMapper mtMerchantMapper;

    private MtSettingMapper mtSettingMapper;

    /**
     * 商户接口
     */
    private MerchantService merchantService;

    /**
     * 微信服务接口
     */
    private WeixinService weixinService;

    /**
     * 分页查询店铺列表
     *
     * @param paginationRequest
     * @return
     */
    @Override
    public PaginationResponse<StoreDto> queryStoreListByPagination(PaginationRequest paginationRequest) {
        Page<MtStore> pageHelper = PageHelper.startPage(paginationRequest.getCurrentPage(), paginationRequest.getPageSize());
        LambdaQueryWrapper<MtStore> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.ne(MtStore::getStatus, StatusEnum.DISABLE.getKey());

        String name = paginationRequest.getSearchParams().get("name") == null ? "" : paginationRequest.getSearchParams().get("name").toString();
        if (StringUtils.isNotBlank(name)) {
            lambdaQueryWrapper.like(MtStore::getName, name);
        }
        String status = paginationRequest.getSearchParams().get("status") == null ? "" : paginationRequest.getSearchParams().get("status").toString();
        if (StringUtils.isNotBlank(status)) {
            lambdaQueryWrapper.eq(MtStore::getStatus, status);
        }
        String merchantId = paginationRequest.getSearchParams().get("merchantId") == null ? "" : paginationRequest.getSearchParams().get("merchantId").toString();
        if (StringUtils.isNotBlank(merchantId)) {
            lambdaQueryWrapper.eq(MtStore::getMerchantId, merchantId);
        }
        String storeId = paginationRequest.getSearchParams().get("storeId") == null ? "" : paginationRequest.getSearchParams().get("storeId").toString();
        if (StringUtils.isNotBlank(storeId)) {
            lambdaQueryWrapper.eq(MtStore::getId, storeId);
        }

        lambdaQueryWrapper.orderByAsc(MtStore::getStatus).orderByDesc(MtStore::getIsDefault);
        List<MtStore> storeList = mtStoreMapper.selectList(lambdaQueryWrapper);
        List<StoreDto> dataList = new ArrayList<>();

        for (MtStore mtStore : storeList) {
            StoreDto storeDto = new StoreDto();
            org.springframework.beans.BeanUtils.copyProperties(mtStore, storeDto);
            MtMerchant mtMerchant = mtMerchantMapper.selectById(mtStore.getMerchantId());
            if (mtMerchant != null) {
                storeDto.setMerchantName(mtMerchant.getName());
            }
            dataList.add(storeDto);
        }

        PageRequest pageRequest = PageRequest.of(paginationRequest.getCurrentPage(), paginationRequest.getPageSize());
        PageImpl pageImpl = new PageImpl(dataList, pageRequest, pageHelper.getTotal());
        PaginationResponse<StoreDto> paginationResponse = new PaginationResponse(pageImpl, StoreDto.class);
        paginationResponse.setTotalPages(pageHelper.getPages());
        paginationResponse.setTotalElements(pageHelper.getTotal());
        paginationResponse.setContent(dataList);

        return paginationResponse;
    }

    /**
     * 保存店铺信息
     *
     * @param storeDto 店铺信息
     * @return
     * @throws BusinessCheckException
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OperationServiceLog(description = "保存店铺信息")
    public MtStore saveStore(StoreDto storeDto) throws BusinessCheckException {
        MtStore mtStore = new MtStore();

        // 编辑店铺
        if (storeDto.getId() != null) {
            mtStore = queryStoreById(storeDto.getId());
            if (mtStore == null) {
                throw new BusinessCheckException("该店铺不存在");
            }
        }

        mtStore.setName(storeDto.getName());
        mtStore.setLogo(storeDto.getLogo());
        mtStore.setContact(storeDto.getContact());
        mtStore.setOperator(storeDto.getOperator());
        if (storeDto.getWxMchId() != null) {
            mtStore.setWxMchId(storeDto.getWxMchId());
        }
        if (storeDto.getWxApiV2() != null) {
            mtStore.setWxApiV2(storeDto.getWxApiV2());
        }
        if (storeDto.getWxCertPath() != null) {
            mtStore.setWxCertPath(storeDto.getWxCertPath());
        }
        if (storeDto.getAlipayAppId() != null) {
            mtStore.setAlipayAppId(storeDto.getAlipayAppId());
        }
        if (storeDto.getAlipayPrivateKey() != null) {
            mtStore.setAlipayPrivateKey(storeDto.getAlipayPrivateKey());
        }
        if (storeDto.getAlipayPublicKey() != null) {
            mtStore.setAlipayPublicKey(storeDto.getAlipayPublicKey());
        }
        mtStore.setLicense(storeDto.getLicense());
        mtStore.setCreditCode(storeDto.getCreditCode());
        mtStore.setBankName(storeDto.getBankName());
        mtStore.setBankCardName(storeDto.getBankCardName());
        mtStore.setBankCardNo(storeDto.getBankCardNo());
        mtStore.setUpdateTime(new Date());
        if (storeDto.getId() == null) {
            mtStore.setCreateTime(new Date());
        }
        mtStore.setDescription(storeDto.getDescription());
        mtStore.setPhone(storeDto.getPhone());

        if (storeDto.getIsDefault() != null) {
            if (storeDto.getIsDefault().equals(YesOrNoEnum.YES.getKey())) {
                mtStoreMapper.resetDefaultStore(storeDto.getMerchantId());
            }
        }

        mtStore.setIsDefault(storeDto.getIsDefault());
        mtStore.setAddress(storeDto.getAddress());
        mtStore.setHours(storeDto.getHours());
        mtStore.setLatitude(storeDto.getLatitude());
        mtStore.setLongitude(storeDto.getLongitude());
        mtStore.setStatus(storeDto.getStatus());
        if (storeDto.getMerchantId() != null) {
            mtStore.setMerchantId(storeDto.getMerchantId());
        }

        if (mtStore.getStatus() == null) {
            mtStore.setStatus(StatusEnum.ENABLED.getKey());
        }
        if (mtStore.getId() == null || mtStore.getId() < 1) {
            this.save(mtStore);
        } else {
            mtStoreMapper.updateById(mtStore);
        }

        // 保存二维码
        try {
            String page = QrCodeEnum.STORE.getPage() + "?" + QrCodeEnum.STORE.getKey() + "Id=" + mtStore.getId();
            String qr = weixinService.createQrCode(mtStore.getMerchantId(), QrCodeEnum.STORE.getKey(), mtStore.getId(), page, 320);
            mtStore.setQrCode(qr);
        } catch (Exception e) {
            log.error(e.getMessage());
        }

        mtStoreMapper.updateById(mtStore);
        return mtStore;
    }

    /**
     * 根据店铺ID获取店铺信息
     *
     * @param id 店铺ID
     * @return
     * @throws BusinessCheckException
     */
    @Override
    public MtStore queryStoreById(Integer id) {
        if (id == null || id < 1) {
            return null;
        }
        return mtStoreMapper.selectById(id);
    }

    /**
     * 获取系统默认店铺
     *
     * @param merchantNo 商户号
     * @return
     */
    @Override
    public MtStore getDefaultStore(String merchantNo) {
        Map<String, Object> params = new HashMap<>();
        params.put("status", StatusEnum.ENABLED.getKey());
        params.put("is_default", YesOrNoEnum.YES.getKey());
        if (StringUtil.isNotEmpty(merchantNo)) {
            MtMerchant mtMerchant = merchantService.queryMerchantByNo(merchantNo);
            if (mtMerchant != null) {
                params.put("merchantId", mtMerchant.getId());
            }
        }
        List<MtStore> storeList = queryStoresByParams(params);
        if (storeList.size() > 0) {
            return storeList.get(0);
        } else {
            Map<String, Object> param = new HashMap<>();
            param.put("status", StatusEnum.ENABLED.getKey());
            List<MtStore> dataList = queryStoresByParams(param);
            if (dataList.size() > 0) {
                return dataList.get(0);
            } else {
                return null;
            }
        }
    }

    /**
     * 根据店铺名称获取店铺信息
     *
     * @param storeName 店铺名称
     * @return
     */
    @Override
    public StoreDto queryStoreByName(String storeName) {
        MtStore mtStore = mtStoreMapper.queryStoreByName(storeName);
        StoreDto storeDto = null;

        if (mtStore != null) {
            storeDto = new StoreDto();
            org.springframework.beans.BeanUtils.copyProperties(mtStore, storeDto);
        }

        return storeDto;
    }

    /**
     * 根据店铺ID获取店铺信息
     *
     * @param id 店铺ID
     * @return
     * @throws BusinessCheckException
     */
    @Override
    public StoreDto queryStoreDtoById(Integer id) throws BusinessCheckException {
        MtStore mtStore = queryStoreById(id);
        if (null == mtStore || StatusEnum.DISABLE.getKey().equals(mtStore.getStatus())) {
            throw new BusinessCheckException("该店铺状态异常");
        }

        StoreDto mtStoreDto = new StoreDto();
        org.springframework.beans.BeanUtils.copyProperties(mtStore, mtStoreDto);

        if (StringUtil.isEmpty(mtStore.getQrCode())) {
            try {
                String page = QrCodeEnum.STORE.getPage() + "?" + QrCodeEnum.STORE.getKey() + "Id = " + mtStore.getId();
                String qr = weixinService.createQrCode(mtStore.getMerchantId(), QrCodeEnum.STORE.getKey(), mtStore.getId(), page, 320);
                mtStoreDto.setQrCode(qr);
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        }

        return mtStoreDto;
    }

    /**
     * 更新店铺状态
     *
     * @param id       店铺ID
     * @param operator 操作人
     * @param status   状态
     * @return
     * @throws BusinessCheckException
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OperationServiceLog(description = "修改店铺状态")
    public void updateStatus(Integer id, String operator, String status) throws BusinessCheckException {
        MtStore mtStore = queryStoreById(id);
        if (null == mtStore) {
            throw new BusinessCheckException("该店铺不存在.");
        }

        mtStore.setStatus(status);
        mtStore.setUpdateTime(new Date());
        mtStore.setOperator(operator);

        mtStoreMapper.updateById(mtStore);
    }

    /**
     * 根据条件查询店铺列表
     *
     * @param params 查询参数
     * @return
     */
    @Override
    public List<MtStore> queryStoresByParams(Map<String, Object> params) {
        LambdaQueryWrapper<MtStore> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.ne(MtStore::getStatus, StatusEnum.DISABLE.getKey());

        String storeId = params.get("storeId") == null ? "" : params.get("storeId").toString();
        if (StringUtils.isNotBlank(storeId)) {
            lambdaQueryWrapper.eq(MtStore::getId, storeId);
        }

        String name = params.get("name") == null ? "" : params.get("name").toString();
        if (StringUtils.isNotBlank(name)) {
            lambdaQueryWrapper.like(MtStore::getName, name);
        }
        String status = params.get("status") == null ? "" : params.get("status").toString();
        if (StringUtils.isNotBlank(status)) {
            lambdaQueryWrapper.eq(MtStore::getStatus, status);
        }
        String merchantId = params.get("merchantId") == null ? "" : params.get("merchantId").toString();
        if (StringUtils.isNotBlank(merchantId)) {
            lambdaQueryWrapper.eq(MtStore::getMerchantId, merchantId);
        }

        lambdaQueryWrapper.orderByAsc(MtStore::getStatus).orderByDesc(MtStore::getIsDefault);
        List<MtStore> dataList = mtStoreMapper.selectList(lambdaQueryWrapper);

        return dataList;
    }

    /**
     * 根据距离远近获取店铺列表
     *
     * @param merchantNo 商户号
     * @param keyword    关键字
     * @param latitude   维度
     * @param longitude  经度
     * @return
     */
    @Override
    public List<MtStore> queryByDistance(String merchantNo, String keyword, String latitude, String longitude) throws BusinessCheckException {
        List<MtStore> dataList = new ArrayList<>();

        MtMerchant mtMerchant = merchantService.queryMerchantByNo(merchantNo);
        Integer merchantId = (mtMerchant == null) ? 0 : mtMerchant.getId();

        List<StoreDistanceBean> distanceList = mtStoreMapper.queryByDistance(merchantId, keyword, latitude, longitude);
        Map<String, Object> param = new HashMap<>();
        param.put("status", StatusEnum.ENABLED.getKey());
        List<MtStore> storeList = mtStoreMapper.selectByMap(param);

        if (distanceList != null) {
            for (StoreDistanceBean bean : distanceList) {
                for (MtStore mtStore : storeList) {
                    if (mtStore.getId().equals(bean.getId())) {
                        if (StringUtil.isNotEmpty(latitude) && StringUtil.isNotEmpty(longitude)) {
                            mtStore.setDistance(new BigDecimal(bean.getDistance()));
                        } else {
                            mtStore.setDistance(new BigDecimal("0.0"));
                        }
                        dataList.add(mtStore);
                    }
                }
            }
        }

        return dataList;
    }

    /**
     * 获取店铺名称
     *
     * @param storeIds 店铺ID
     * @return
     */
    @Override
    public String getStoreNames(String storeIds) {
        if (StringUtil.isEmpty(storeIds)) {
            return "";
        }
        String[] ids = storeIds.split(",");
        List<String> storeNames = new ArrayList<>();
        if (ids.length > 0) {
            for (int i = 0; i < ids.length; i++) {
                MtStore mtStore = mtStoreMapper.selectById(Integer.parseInt(ids[i]));
                if (mtStore != null) {
                    storeNames.add(mtStore.getName());
                }
            }
        }
        return String.join(",", storeNames);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createStore(MtStoreSaveReqVO createReqVO) {
        // 插入
        MtStore store = BeanUtils.toBean(createReqVO, MtStore.class);
        MtStore old = this.validateStoreChongfuExists(createReqVO.getId(), createReqVO.getName());
        mtStoreMapper.insert(store);

        // 返回
        return store.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStore(MtStoreSaveReqVO updateReqVO) {
        // 校验存在
        MtStore old = this.validateStoreChongfuExists(updateReqVO.getId(), updateReqVO.getName());
        // 更新
        MtStore updateObj = BeanUtils.toBean(updateReqVO, MtStore.class);
        mtStoreMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStoreStatus(MtStoreUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        mtStoreMapper.update(new LambdaUpdateWrapper<MtStore>()
                .eq(null != updateReqVO.getId(), MtStore::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), MtStore::getId, updateReqVO.getIds())
                .set(StrUtil.isNotBlank(updateReqVO.getIsDefault()), MtStore::getIsDefault, updateReqVO.getIsDefault())
                .set(StrUtil.isNotBlank(updateReqVO.getStatus()), MtStore::getStatus, updateReqVO.getStatus())
                .set(null != updateReqVO.getGiftCardOpenFlag(), MtStore::getGiftCardOpenFlag, updateReqVO.getGiftCardOpenFlag())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStore(List<Integer> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<MtStore> dataList = new ArrayList<>();
            // 删除
            for (Integer id : ids) {
                MtStore db = mtStoreMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            mtStoreMapper.deleteBatchIds(ids);
        }

    }

    private MtStore validateStoreExists(Integer id, String storeName) {
        MtStore vo = mtStoreMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(STORE_NOT_EXISTS);
        }
        return vo;
    }

    private MtStore validateStoreChongfuExists(Integer id, String storeName) {
        MtStore vo = mtStoreMapper.selectOne(new LambdaQueryWrapper<MtStore>()
                .ne(null != id, MtStore::getId, id)
                .eq(MtStore::getName, storeName)
        );
        if (vo != null) {
            throw ServiceExceptionUtil.exception("店铺名称【" + storeName + "】重复");
        }
        return vo;
    }

    @Override
    public MtStore getStore(Integer id) {
        MtStore res = mtStoreMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public MtStore getStore(MtStorePageReqVO reqVO) {
        QueryWrapper<MtStore> query = QueryHelperMybatisPlus.buildQuery(reqVO, MtStore.class);
        query.last("limit 1");
        MtStore res = mtStoreMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<MtStore> getStoreList(MtStorePageReqVO reqVO) {
        QueryWrapper<MtStore> query = QueryHelperMybatisPlus.buildQuery(reqVO, MtStore.class);
        List<MtStore> res = mtStoreMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<MtStore> getStorePage(MtStorePageReqVO pageReqVO) {
        return getStorePage(pageReqVO, true);
    }

    @Override
    public PageResult<MtStore> getStorePage(MtStorePageReqVO pageReqVO, Boolean withBindRel) {
        IPage<MtStore> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<MtStore> query = (QueryWrapper<MtStore>) QueryHelperMybatisPlus.buildQuery(pageReqVO, MtStore.class);
        IPage<MtStore> mpPage = mtStoreMapper.selectPage(page, query);
        // 转换返回
        List<MtStore> res = mpPage.getRecords();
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
     * @param file 导入的数据文件
     */
    @Transactional(readOnly = false)
    @Override
    public String importData(MultipartFile file, Integer userId) {
        if (file == null) {
            throw ServiceExceptionUtil.exception(STORE_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<MtStoreRespVO> list = ei.getDataList(MtStoreRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<MtStore> dos = BeanUtils.toBean(list, MtStore.class);
                String failMsg = "";
                for (MtStore data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        mtStoreMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(STORE_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseEntity importConfigData(MultipartFile file, boolean isUpdateSupport) {
        if (file == null) {
            throw ServiceExceptionUtil.exception("请选择导入的数据文件！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<MtStoreRespVO> list = ei.getDataList(MtStoreRespVO.class, 1);
            if (CollUtil.isNotEmpty(list)) {

                String pre = "GIFG_CARD_SETTING_IMPORT_";
                for (MtStoreRespVO shop : list) {
                    try {
                        if (StrUtil.isBlank(shop.getName())) {
                            throw new RuntimeException("<br />有数据列缺少店铺名称");
                        }

                        importConfigDataOne(shop, pre);

                        successNum++;
                        successMsg.append("<br />" + successNum + "、导入成功");
                    } catch (Exception e) {
                        failureNum++;
                        String msg = "<br />" + e.getMessage() + "、导入失败：";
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
            throw ServiceExceptionUtil.exception(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return ResponseEntity.ok(successMsg);
    }

    private void importConfigDataOne(MtStoreRespVO shop, String pre) {
        MtStore shopDetail = mtStoreMapper.selectOne(new LambdaQueryWrapper<MtStore>().eq(MtStore::getName, shop.getName().trim()));
        if (null == shopDetail) {
            throw new RuntimeException("<br />店铺不存在：" + shop.getName().trim());
        }
        MtSetting setting = mtSettingMapper.querySettingByName(shop.getMerchantId(), shop.getId(), SettingTypeEnum.GIFT_CARD.getKey(), SettingTypeEnum.GIFT_CARD.getKey());
        ConfigShopSetting configShopSetting = new ConfigShopSetting();
        configShopSetting.setStoreId((long) shopDetail.getId());
        configShopSetting.setShopName(shopDetail.getName());
        configShopSetting.setGiftCardOpenFlag(shop.getGiftCardOpenFlag());
        configShopSetting.setOneLimit(shop.getOneLimit());
        configShopSetting.setOneDayLimit(shop.getOneDayLimit());
        configShopSetting.setPointDeduction(shop.getPointDeduction());
        if (null == setting) {
            setting = new MtSetting();
            setting.setMerchantId(shop.getMerchantId());
            setting.setStoreId(shop.getId());
            setting.setType(pre);
            setting.setName(pre);
            setting.setValue(JSON.toJSONString(configShopSetting));
            mtSettingMapper.insert(setting);
        } else {
            setting.setValue(JSON.toJSONString(configShopSetting));
            mtSettingMapper.updateById(setting);
        }
    }

    @Override
    public List<MtStore> getShopNames(List<Long> shopIdsAll) {
        return mtStoreMapper.selectList(new LambdaQueryWrapper<MtStore>()
                .in(MtStore::getId, shopIdsAll)
                .select(MtStore::getId, MtStore::getName)
        );
    }

    @Override
    public ShopDataVo staticDataShop(Long cashierId, Integer storeId, Integer allTimeFlag, String dateStartToday) {
        return new ShopDataVo();
    }

}
