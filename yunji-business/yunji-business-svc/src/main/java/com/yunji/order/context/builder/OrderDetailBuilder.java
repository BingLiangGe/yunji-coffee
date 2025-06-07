package com.yunji.order.context.builder;

import com.yunji.common.model.cache.ProductCacheDTO;
import com.yunji.coupon.dto.OrderAmtDTO;
import com.yunji.order.domain.OrderDetailDO;
import com.yunji.product.cache.ProductCache;
import com.yunji.product.domain.ProductOptionAttrDO;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author : peter-zhu
 * @date : 2025/3/12 14:10
 * @description : TODO
 **/
public class OrderDetailBuilder {
    private final OrderDetailDO orderDetail;

    private OrderDetailBuilder() {
        this.orderDetail = new OrderDetailDO();
    }

    public static OrderDetailBuilder builder() {
        return new OrderDetailBuilder();
    }

    public OrderDetailBuilder buildAmount(OrderAmtDTO dto) {
        orderDetail.setProductNums(dto.getProductNums());
        orderDetail.setCostPrice(dto.getCostPrice());
        orderDetail.setPrice(dto.getPrice());
        orderDetail.setSiteSalePrice(dto.getDiscountAmount());
        // 应收金额就是拿的是扣除优惠券金额的网点销售价(也叫做折扣价)
        orderDetail.setPayableAmount(dto.getPayableAmount());
        orderDetail.setPayableUnitAmount(orderDetail.getPayableAmount().divide(new BigDecimal(dto.getProductNums()),
                4, RoundingMode.DOWN));
        Set<String> attrCodes = dto.getDetail().getOptionAttrCodes();
        if (!CollectionUtils.isEmpty(attrCodes)) {
            orderDetail.setOptionAttrsMd5(dto.getKey());
            List<ProductOptionAttrDO> attrs = attrCodes.stream().map(ProductCache::getOptionAttrByCode).collect(Collectors.toList());
            orderDetail.setOptionAttrs(attrs);
        }
        return this;
    }

    public OrderDetailBuilder buildProduct(ProductCacheDTO product) {
        orderDetail.setProductId(product.getId());
        orderDetail.setProductName(product.getProductName());
        orderDetail.setProductTypeName(product.getProductTypeName());
        orderDetail.setSku(product.getSku());
        orderDetail.setProductType(product.getProductType());
        orderDetail.setProductUnits(product.getUnitId());
        orderDetail.setSubTitle(product.getSubTitle());
        orderDetail.setAlbumPics(product.getAlbumPics());
        orderDetail.setUnitPrice(product.getPrice());
        orderDetail.setUnitSalePrice(product.getDiscountPrice());
        orderDetail.setCostUnitPrice(product.getCostPrice());
        return this;
    }

    public OrderDetailDO build() {
        return this.orderDetail;
    }
}
