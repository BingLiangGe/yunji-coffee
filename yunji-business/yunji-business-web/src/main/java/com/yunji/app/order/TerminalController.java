package com.yunji.app.order;

import com.alipay.api.AlipayApiException;
import com.yunji.cabinet.business.CabinetBusiness;
import com.yunji.cabinet.vo.ContainerProductVO;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.trade.entity.bo.QrCodePayBO;
import com.yunji.common.trade.entity.bo.RefundBO;
import com.yunji.common.trade.entity.bo.TransferBO;
import com.yunji.common.trade.enums.PayMode;
import com.yunji.common.trade.factory.TradePaymentsFactory;
import com.yunji.order.business.OrderBusiness;
import com.yunji.order.dto.OrderCreateDTO;
import com.yunji.order.emuns.OrderSourceEnum;
import com.yunji.order.vo.CreateOrderVO;
import com.yunji.product.business.ProductBusiness;
import com.yunji.product.domain.ProductOptionDO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/5/26 10:54
 * @description : TODO
 **/
@RestController
@Api(tags = "设备终端api")
@RequestMapping("/gateway/terminal")
@Slf4j
public class TerminalController {
    @Resource
    private CabinetBusiness cabinetBusiness;
    @Resource
    private ProductBusiness productBusiness;
    @Resource
    private OrderBusiness orderBusiness;

    @ApiOperation("商品列表")
    @GetMapping("/listContainerProduct/{qrCode}")
    public Response<ContainerProductVO> listContainerProduct(@PathVariable("qrCode") String qrCode) {
        return ResponseHelper.success(cabinetBusiness.getContainerProductByQr(qrCode));
    }

    @ApiOperation("根据某个商品获取口味列表")
    @GetMapping("/getProductOption/{productId}")
    public Response<List<ProductOptionDO>> getProductOption(@PathVariable("productId") Long productId) {
        return ResponseHelper.success(productBusiness.getProductOption(productId));
    }

    @ApiOperation("设备端下单")
    @PostMapping(value = "/createOrder")
    public Response<CreateOrderVO> createOrder(@Valid @RequestBody OrderCreateDTO dto) {
        dto.setOrderSource(OrderSourceEnum.TERMINAL.getCode());
        return ResponseHelper.success(orderBusiness.createOrder(dto));
    }

    @ApiOperation("取餐")
    @PostMapping("/scan/{scanCode}")
    public Response<?> scanPickupCode(@PathVariable String scanCode) {
        System.out.println(scanCode);
        return ResponseHelper.success();
    }

    @ApiOperation("支付宝二维码付款")
    @PostMapping(value = "aliQrcodeOrder")
    public Response<String> aliQrcodeOrder(@RequestBody QrCodePayBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).qrcodePay(bo));
    }

    @ApiOperation("微信二维码付款")
    @PostMapping(value = "wechatQrcodeOrder")
    public Response<String> wechatQrcodeOrder(@RequestBody QrCodePayBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.WECHAT.getCode()).qrcodePay(bo));
    }

    @ApiOperation("支付宝转账")
    @PostMapping(value = "aliTransfer")
    public Response<?> transfer(@RequestBody TransferBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).transfer(bo));
    }

    @ApiOperation("微信转账")
    @PostMapping(value = "wechatTransfer")
    public Response<?> wechatTransfer(@RequestBody TransferBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.WECHAT.getCode()).transfer(bo));
    }

    @ApiOperation("支付宝退款")
    @PostMapping(value = "aliRefund")
    public Response<?> aliRefund(@RequestBody RefundBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).refund(bo));
    }

    @ApiOperation("微信退款")
    @PostMapping(value = "wechatRefund")
    public Response<?> wechatRefund(@RequestBody RefundBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.WECHAT.getCode()).refund(bo));
    }

    @ApiOperation("支付回调")
    @PostMapping("payCallback")
    public Response<?> payCallback(HttpServletRequest request){

        return ResponseHelper.success();
    }


}
