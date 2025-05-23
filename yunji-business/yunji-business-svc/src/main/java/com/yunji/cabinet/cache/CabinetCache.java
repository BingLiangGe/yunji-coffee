package com.yunji.cabinet.cache;

import com.yunji.base.cache.BaseCache;
import com.yunji.cabinet.bo.ContainerCellPriceBO;
import com.yunji.cabinet.bo.ContainerPriceBO;
import com.yunji.cabinet.dao.IContainerTypeDao;
import com.yunji.cabinet.domain.ContainerCell;
import com.yunji.cabinet.service.ICabinetCellService;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.cabinet.service.impl.CabinetBaseService;
import com.yunji.common.model.cache.CabinetCacheDTO;
import com.yunji.common.model.cache.ContainerTypeCacheDTO;
import com.yunji.product.cache.ProductCache;
import org.apache.commons.compress.utils.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * @author : peter-zhu
 * @date : 2025/1/15 13:42
 * @description : TODO
 **/
@Service
//FIXME 这里引用的service方法需要写入redis缓存
public class CabinetCache {
    private static CabinetBaseService cabinetBaseService;
    private static ICabinetService cabinetService;
    private static ICabinetCellService cabinetCellService;

    // 构建出专门计算格子价格的强大结构体 传入imei能获取到这个售卖柜每个格子的价格
    public static ContainerPriceBO getCabinetPrice(String imei) {
        CabinetCacheDTO cabinet = getCabinet(imei);
        ContainerPriceBO containerPrice = new ContainerPriceBO();
        containerPrice.setContainer(cabinet);
        List<ContainerCell> cellList = getCellList(cabinet.getContainerId());
        List<ContainerCellPriceBO> cellPriceList = Lists.newArrayList();
        for (ContainerCell cell : cellList) {
            cellPriceList.add(new ContainerCellPriceBO(cell, ProductCache.getProductBelong(cabinet.getBelongId(), cell.getProductId())));
        }
        containerPrice.setCellPriceList(cellPriceList);
        return containerPrice;
    }

    public static String getCabinetName(String imei) {
        return Optional.of(getCabinet(imei)).map(CabinetCacheDTO::getContainerName).orElse(null);
    }

    @Autowired
    protected void setCabinetService(ICabinetService cabinetService) {
        CabinetCache.cabinetService = cabinetService;
    }

    @Autowired
    protected void setCabinetCellService(ICabinetCellService cabinetCellService) {
        CabinetCache.cabinetCellService = cabinetCellService;
    }

    @Autowired
    protected void setCabinetBaseService(CabinetBaseService cabinetBaseService) {
        CabinetCache.cabinetBaseService = cabinetBaseService;
    }

    public static List<ContainerCell> getCellList(Long containerId) {
        return cabinetCellService.getCellListCache(containerId);
    }

    public static CabinetCacheDTO getCabinet(String imei) {
        CabinetCacheDTO cache = cabinetService.getCacheByImei(imei);
        cache.setAgentName(BaseCache.getAgentName(cache.getAgentId()));
        cache.setSiteName(BaseCache.getSiteName(cache.getSiteId()));
        cache.setLocationName(BaseCache.getSiteLocationName(cache.getLocationId()));
        ContainerTypeCacheDTO containerType = getContainerType(cache.getTypeCode());
        if (containerType != null) {
            cache.setTypeName(containerType.getTypeName());
            cache.setTypeHeight(containerType.getTypeHeight());
        }
        return cache;
    }

    public static String getTypeCode(String imei) {
        return getCabinet(imei).getTypeCode();
    }

    public static ContainerTypeCacheDTO getContainerType(String typeCode) {
        return cabinetBaseService.getTypeCacheById(typeCode);
    }

    public static String getTypeName(String typeCode) {
        return Optional.ofNullable(getContainerType(typeCode)).map(ContainerTypeCacheDTO::getTypeName).orElse(null);
    }

    public static BigDecimal getTypeHeight(String typeCode) {
        return Optional.ofNullable(getContainerType(typeCode)).map(ContainerTypeCacheDTO::getTypeHeight).orElse(null);
    }
}
