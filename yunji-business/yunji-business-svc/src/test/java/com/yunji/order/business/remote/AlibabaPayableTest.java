package com.yunji.order.business.remote;

import com.alipay.api.AlipayApiException;
import junit.framework.TestCase;

public class AlibabaPayableTest extends TestCase {

    public void testSearchPayout() throws AlipayApiException {
        AlibabaPayable payable = new AlibabaPayable();
        payable.searchPayout("");
    }
}