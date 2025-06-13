package com.yunji.product.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/6/4 17:45
 * @description : TODO
 **/
@TableName("tc_product_option")
@Data
public class ProductOptionDO {
    @TableId
    @ApiModelProperty("口味code")
    private String optionCode;
    @ApiModelProperty("口味名称")
    private String optionName;
    @ApiModelProperty("口味排序")
    private Integer optionSort;
    @ApiModelProperty("口味属性数组")
    @TableField(exist = false)
    private List<ProductOptionAttrDO> attrList;
}
