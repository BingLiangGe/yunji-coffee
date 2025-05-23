package com.yunji.aggregate.cache;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.yunji.aggregate.mapper.ICommonMapper;
import com.yunji.aggregate.model.vo.container.CabinetCellVO;
import com.yunji.common.model.cache.CabinetCacheDTO;
import com.yunji.common.model.cache.ContainerTypeCacheDTO;
import com.yunji.common.model.domain.SiteLocationDO;
import com.yunji.common.model.domain.StaffDO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * @author : peter-zhu
 * @date : 2024/12/20 09:44
 * @description : TODO
 **/
@Component
public class AggregateCache {

    private static ICommonMapper commonMapper;

    @Autowired
    protected void setCommonMapper(ICommonMapper commonMapper) {
        AggregateCache.commonMapper = commonMapper;
    }

    private static final Cache<Long, StaffDO> staffCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<String, ContainerTypeCacheDTO> cabinetTypeCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<Long, String> belongNameCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<Long, String> agentNameCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<Long, String> siteNameCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<Long, String> locationNameCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<Long, SiteLocationDO> siteLocationCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<Long, String> locationTypeNameCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<Long, String> productNameCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();
//    private static final Cache<Long, List<CabinetCellVO>> containerCellCache = CacheBuilder.newBuilder()
//            .expireAfterWrite(5, TimeUnit.MINUTES)
//            .build();


    public static StaffDO getStaff(Long staffId) {
//        if (staffId == null)
//            return null;
//        StaffDO ifPresent = staffCache.getIfPresent(staffId);
//        if (ifPresent == null) {
//            StaffDO staff = commonMapper.getStaff(staffId);
//            staffCache.put(staffId, staff);
//            return staff;
//        }
        return  commonMapper.getStaff(staffId);
    }

    public static String getContainerTypeName(String typeCode) {
        return getContainerType(typeCode).getTypeName();
    }

    public static ContainerTypeCacheDTO getContainerType(String typeCode) {
        if (typeCode == null)
            return null;
        ContainerTypeCacheDTO cacheDTO = cabinetTypeCache.getIfPresent(typeCode);
        if (cacheDTO == null) {
            cacheDTO = commonMapper.getCabinetTypeCode(typeCode);
            if (cacheDTO != null)
                cabinetTypeCache.put(typeCode, cacheDTO);
        }
        return Optional.ofNullable(cacheDTO).orElse(new ContainerTypeCacheDTO());
    }

    public static String getBelongName(Long belongId) {
        if (belongId == null)
            return null;
        String ifPresent = belongNameCache.getIfPresent(belongId);
        if (ifPresent == null) {
            String belongName = commonMapper.getBelongName(belongId);
            belongNameCache.put(belongId, belongName);
            return belongName;
        }
        return ifPresent;
    }

    public static String getAgentName(Long agentId) {
        if (agentId == null)
            return null;
        String ifPresent = agentNameCache.getIfPresent(agentId);
        if (ifPresent == null) {
            String agentName = commonMapper.getAgentName(agentId);
            agentNameCache.put(agentId, agentName);
            return agentName;
        }
        return ifPresent;
    }

    public static String getSiteName(Long siteId) {
        if (siteId == null)
            return null;
        String ifPresent = siteNameCache.getIfPresent(siteId);
        if (ifPresent == null) {
            String siteName = commonMapper.getSiteName(siteId);
            siteNameCache.put(siteId, siteName);
            return siteName;
        }
        return ifPresent;
    }

    public static String getLocationName(Long locationId) {
        if (locationId == null)
            return null;
        String ifPresent = locationNameCache.getIfPresent(locationId);
        if (ifPresent == null) {
            String locationName = commonMapper.getLocationName(locationId);
            locationNameCache.put(locationId, locationName);
            return locationName;
        }
        return ifPresent;
    }

    public static SiteLocationDO getSiteLocation(Long locationId) {
        if (locationId == null)
            return null;
        SiteLocationDO ifPresent = siteLocationCache.getIfPresent(locationId);
        if (ifPresent == null) {
            SiteLocationDO siteLocation = commonMapper.getSiteLocation(locationId);
            siteLocationCache.put(locationId, siteLocation);
            return siteLocation;
        }
        return ifPresent;
    }

    public static String getLocationTypeName(Long locationTypeId) {
        if (locationTypeId == null)
            return null;
        String ifPresent = locationTypeNameCache.getIfPresent(locationTypeId);
        if (ifPresent == null) {
            String locationTypeName = commonMapper.getLocationTypeName(locationTypeId);
            locationTypeNameCache.put(locationTypeId, locationTypeName);
            return locationTypeName;
        }
        return ifPresent;
    }

//    public static List<CabinetCellVO> getContainerCell(Long containerId){
//        if (containerId == null)
//            return null;
//        List<CabinetCellVO> ifPresent = containerCellCache.getIfPresent(containerId);
//        if (ifPresent == null) {
//            List<CabinetCellVO> list = commonMapper.getContainerCell(containerId);
//            containerCellCache.put(containerId, list);
//            return list;
//        }
//        return ifPresent;
//    }

    public static String getProductName(Long productId) {
        if (productId == null)
            return null;
        String ifPresent = productNameCache.getIfPresent(productId);
        if (ifPresent == null) {
            String productName = commonMapper.getProductName(productId);
            productNameCache.put(productId, productName);
            return productName;
        }
        return ifPresent;
    }
}
