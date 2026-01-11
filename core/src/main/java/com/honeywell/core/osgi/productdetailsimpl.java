package com.honeywell.core.osgi;

import com.honeywell.core.java.productinfo;
import com.honeywell.core.models.productdetails;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = productdetails.class)
public class productdetailsimpl implements productdetails{
    private static final Logger log = LoggerFactory.getLogger(productdetailsimpl.class);

    @Override
    public productinfo productdetails(String name, double value) {
double downpayment=value/18;
       if(value%18!=0){
          log.info("this is your downpayment"+value);
       }
       else{

           log.info("downpayment values"+0);
       }
       return new productinfo(name,value);
    }
}
