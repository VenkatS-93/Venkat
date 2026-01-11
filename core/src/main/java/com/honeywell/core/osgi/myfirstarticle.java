package com.honeywell.core.osgi;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = myfirstarticle.class,immediate = true)
public class myfirstarticle {
    private static Logger log= LoggerFactory.getLogger(myfirstarticle.class);
    @Activate
    public void activate(){
        log.info("this is my first article for osgi component");
    }
    @Deactivate
    public void deactivate(){
        log.info("this is my second article for osgi component");
    }
}
