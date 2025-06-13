package com.yunji.product.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author : peter-zhu
 * @date : 2025/6/4 17:46
 * @description : TODO
 **/
@TableName("tc_product_option_attr")
@Data
public class ProductOptionAttrDO {
    @ApiModelProperty("口味code")
    private String optionCode;
    @TableId
    @ApiModelProperty("口味属性code")
    private String optionAttrCode;
    @ApiModelProperty("口味属性排序")
    private Integer optionAttrSort;
    @ApiModelProperty("口味属性名称")
    private String optionAttrName;
}
