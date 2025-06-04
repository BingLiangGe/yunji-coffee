package com.yunji.app.order;

import com.yunji.cabinet.business.CabinetBusiness;
import com.yunji.cabinet.vo.ContainerProductVO;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.order.business.OrderBusiness;
import com.yunji.order.dto.OrderCreateDTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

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
    private OrderBusiness orderBusiness;

    @ApiOperation("商品列表")
    @GetMapping("/listContainerProduct/{qrCode}")
    public Response<ContainerProductVO> listContainerProduct(@PathVariable("qrCode") String qrCode) {
        return ResponseHelper.success(cabinetBusiness.getContainerProductByQr(qrCode));
    }
//
//    @ApiOperation("某个商品获取口味选择")
//    @GetMapping("/listContainerProduct/{qrCode}")
//    public Response<ContainerProductVO> listContainerProduct(@PathVariable("qrCode") String qrCode) {
//        return ResponseHelper.success(cabinetBusiness.getContainerProductByQr(qrCode));
//    }

    @ApiOperation("设备端下单")
    @PostMapping(value = "/createOrder")
    public Response<Long> createOrder(@Valid @RequestBody OrderCreateDTO dto) {
        dto.setOrderSource(null);
        return ResponseHelper.success(orderBusiness.createOrder(dto));
    }

    @ApiOperation("取餐")
    @PostMapping("/scan/{scanCode}")
    public Response<?> scanPickupCode(@PathVariable String scanCode) {
        System.out.println(scanCode);
        return ResponseHelper.success();
    }
}
