package com.honeywell.core.models;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Model(adaptables= SlingHttpServletRequest.class,resourceType="honeywell/components/formultifield", defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class multifielddialogs {
    private static final Logger log = LoggerFactory.getLogger(multifielddialogs.class);
    @PostConstruct
    public void init(){
        if(multifield !=null) {
            log.info("init method");
        }else  {
            log.info("your multifield was null");
        }
    }


    @ChildResource(name = "propertyname")
    private List<Resource> multifield;

    public List<Map<String, String>> getMultifield() {
        List<Map<String, String>> obj = new ArrayList<Map<String, String>>();
        if (multifield != null) {
            for (Resource res : multifield) {
                Map<String, String> map = new HashMap<String, String>();
                 ValueMap value = res.getValueMap();
                 map.put("studentfname", value.get("studentfname",""));
                 map.put("studentmname", value.get("studentmname",""));
                 obj.add(map);
            }
        } else {
       log.info("multifield is null");
        }
        return obj;
    }
}
