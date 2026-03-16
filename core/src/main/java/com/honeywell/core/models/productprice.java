package com.honeywell.core.models;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;


@Model(adaptables = SlingHttpServletRequest.class)
public class productprice {
    private static final Logger log= LoggerFactory.getLogger(productprice.class);
    @PostConstruct
    public void init(){
        log.info("tell me if my config is not working");
    }
@ValueMapValue
    private int price;
@OSGiService
private productpriceinter productpriceinter;
public int getPrice() {
    return price;
}
public int getvalue() {
    return productpriceinter.processprice(200,"*/5 * * * *").getDefalutValue();

}


}
