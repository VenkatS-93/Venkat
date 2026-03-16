package com.honeywell.core.osgi;

import com.honeywell.core.java.getproductprice;
import com.honeywell.core.models.productpriceinter;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service =productpriceinter.class)
public class productconfigimpl implements productpriceinter {
    private static final Logger log= LoggerFactory.getLogger(productconfigimpl.class);
    private int price;
    private String cron;
    @Activate
    public void activate(productConfig config) {
        log.info("tellme if my config is working ");
        this.price=config.getvalue();
        this.cron=config.getcronexpression();
    }



    @Override
    public getproductprice processprice(int price , String cron) {
        int defaultValue=price+this.price;
        String expression=this.cron;
        return new getproductprice(defaultValue);
    }
}
