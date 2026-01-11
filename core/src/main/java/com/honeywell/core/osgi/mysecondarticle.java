package com.honeywell.core.osgi;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate = true)
public class mysecondarticle {
    @Reference
    private myfirstarticle myfirstarticle;
    private static final Logger log = LoggerFactory.getLogger(mysecondarticle.class);
@Activate
    public void activate() {
    log.info("this is my secondactivate article");
    myfirstarticle.activate();
    if(myfirstarticle!=null){
        log.info("this is my secondactivate article-{}");
    }
    else{
        log.info("this is my secondactivate article-{} is error");
    }
}
@Deactivate
    public void deactivate() {
    log.info("this is my seconddeactivate article");
}

}
