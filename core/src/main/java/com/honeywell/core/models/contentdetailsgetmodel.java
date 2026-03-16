package com.honeywell.core.models;

import com.honeywell.core.osgi.cotentdetailsplsimpl;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;

@Model(adaptables = SlingHttpServletRequest.class)
public class contentdetailsgetmodel {
    private static final Logger log = LoggerFactory.getLogger(cotentdetailsplsimpl.class);
    @ValueMapValue
    String nameofpr;
    @ValueMapValue
    double valueofpr;
    @OSGiService
    contandetailspls contandetailspls;
    @PostConstruct
    public void init() {
        log.debug("init");
    }
     public String getnameofpr() {
         return nameofpr;
     }
     public double getvalueofpr() {
         return valueofpr;
     }
     public contandetailspls getcontandetailspls() {
        return (contandetailspls) contandetailspls.process(nameofpr,valueofpr);
     }
}
