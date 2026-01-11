package com.honeywell.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;

@Model(adaptables= Resource.class,resourceType="honeywell/components/gettingdetails",defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Getdetails1 {
    private static final Logger LOG = LoggerFactory.getLogger(Getdetails1.class);
    @PostConstruct
    public void init(){
        LOG.info("get the details");
    }

@ValueMapValue
    private String studentname1;
@ValueMapValue
    private String mobilenumber1;
@ValueMapValue
    private String adress1;
public String getStudentname1() {
    return studentname1;
}
public String getMobilenumber1() {
    return mobilenumber1;
}
public String getAdress1() {
    return adress1;
}
}
