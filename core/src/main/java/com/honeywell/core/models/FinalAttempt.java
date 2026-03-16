package com.honeywell.core.models;


import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.util.*;

@Model(adaptables =SlingHttpServletRequest.class,resourceType ="honeywell/components/FinalAttempt",defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class FinalAttempt {
    private static final Logger log = LoggerFactory.getLogger(FinalAttempt.class);
    @PostConstruct
    public void init(){
        log.debug("Check is my sling model is registered{}");
            if(parentsdetails!=null){
                log.info("if the multifield is running successfully {}");
            }
        else {
            log.error("DOB is NULL – injection failed");
        }

    }
    @ValueMapValue
    private String text;
    @ValueMapValue
    private String text2;
    @ValueMapValue
    private String mobilenumber;
    @ValueMapValue
    private String adress;
    @ValueMapValue
    @Named("dob")
    private Calendar dob;
   @ChildResource(name = "field")
   private List<Resource> parentsdetails;
    public String getText() {
        return text;
    }
    public String getText2() {
        return text2;

    }
    public String getMobilenumber() {
        return mobilenumber;
    }
    public String getAdress() {
        return adress;
    }
    public Calendar getDob() {
        return dob;
    }
    public List<Map<String, String>> getParentsdetails() {
        List<Map<String,  String>> list = new ArrayList<>();
        if(parentsdetails!= null){
            for (Resource resource : parentsdetails) {
                Map<String, String> map = new HashMap<>();
                map.put("frname", resource.getValueMap().get("frname",""));
                map.put("mrname", resource.getValueMap().get("mrname",""));
                list.add(map);
            }
        }
return list;
    }


    
}
