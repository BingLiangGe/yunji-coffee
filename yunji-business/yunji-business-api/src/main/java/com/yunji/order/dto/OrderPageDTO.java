package com.yunji.order.dto;
import com.yunji.common.base.PageDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

/**
 * @author ; peter-zhu
 * @date ; 2024/12/18 11;31
 * @description ; TODO
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class OrderPageDTO extends PageDTO {
    private String orderCode;
    private Long productId;
    private Long memberId;
    private String productName;
    private String orderStatus;
    private String memberName;
    private String memberPhone;
    private Long containerId;
    private String containerName;
    private Long siteId;
    private String siteName;
    private String agentName;
    private Long locationTypeId;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate beginPayTime;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endedPayTime;
}
