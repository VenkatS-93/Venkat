package com.honeywell.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;

@Model(adaptables= Resource.class,resourceType="honeywell/components/borewelldetails",defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Servletexamplemodel {
    private static final Logger LOG = LoggerFactory.getLogger(Servletexamplemodel.class);
    @PostConstruct
    public void init(){
        if(fname!=null){
            LOG.info(fname);
            if(mname!=null){
                LOG.info(mname);
                if(lname!=null){
                    LOG.info(lname);
                }
            }
        }else{
            LOG.info("Notify me my sling model would not registered.");
        }
    }
@ValueMapValue
    private String fname;
@ValueMapValue
    private String lname;
@ValueMapValue
    private String mname;
public String getFname() {
    return fname;
}
public String getLname() {
    return lname;
}
public String getMname() {
    return mname;
}
}
