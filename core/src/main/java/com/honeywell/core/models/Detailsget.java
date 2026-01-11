package com.honeywell.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;

@Model(adaptables= Resource.class, resourceType = "honeywell/components/details",defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Detailsget {
    private static final Logger LOG = LoggerFactory.getLogger(Detailsget.class);
    @PostConstruct
    protected void init() {
     LOG.info("getting details");
    }

    @ValueMapValue
    private String studentname;
    @ValueMapValue
    private String mobilenumber;
    @ValueMapValue(name="adress")
    private String adress;
    public String getStudentname(){
        return studentname;
    }
    public String getMobilenumber(){
        return mobilenumber;
    }
    public String getAdress(){
        return adress;
    }
}
