package com.yunji.aggregate.mapper;

import com.yunji.aggregate.model.dto.analysis.WalletTurnoverParam;
import com.yunji.aggregate.model.vo.base.WalletTurnoverVO;
import com.yunji.aggregate.model.vo.order.TradeVO;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2024/12/17 13:48
 * @description : TODO
 **/
public interface IOrderAggregateMapper {
    List<WalletTurnoverVO> walletTurnoverList(WalletTurnoverParam param);
}
