package com.honeywell.core.osgi;

import com.honeywell.core.java.contentdetails;
import com.honeywell.core.models.contandetailspls;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = contandetailspls.class)
public class cotentdetailsplsimpl implements contandetailspls {
    private static final Logger log = LoggerFactory.getLogger(cotentdetailsplsimpl.class);
  @Override
    public contentdetails process(String nameofpr, double valueofpr) {
      double price = valueofpr*0.18;
      if(price>valueofpr){
          log.info(" the actuallis  price "+valueofpr);
      }
      else{
          log.info("without gst "+valueofpr);
      }
      return new contentdetails(nameofpr,price);
  }

}
