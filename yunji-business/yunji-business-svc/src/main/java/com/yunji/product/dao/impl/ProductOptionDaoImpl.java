package com.yunji.product.dao.impl;

import com.yunji.common.base.BaseDaoImpl;
import com.yunji.product.dao.IProductOptionDao;
import com.yunji.product.domain.ProductOptionDO;
import com.yunji.product.mapper.IProductOptionMapper;
import org.springframework.stereotype.Repository;

/**
 * @author : peter-zhu
 * @date : 2025/6/4 17:52
 * @description : TODO
 **/
@Repository
public class ProductOptionDaoImpl extends BaseDaoImpl<IProductOptionMapper, ProductOptionDO> implements IProductOptionDao {
}
