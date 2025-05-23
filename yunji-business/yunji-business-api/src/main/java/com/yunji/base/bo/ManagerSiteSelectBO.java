package com.yunji.base.bo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ManagerSiteSelectBO {

   private Long siteId;
   private Long managerId;
   private Long id;
}
