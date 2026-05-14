package com.honeywell.core.models;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Default;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.Via;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Model(adaptables = SlingHttpServletRequest.class,defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Jbldetails {
    private static final Logger log= LoggerFactory.getLogger(Jbldetails.class);
    @PostConstruct
    public void init(){
        log.info("init jbldetails");
    }
    @Via
    @Inject
    private String text;
    @Via
    @ValueMapValue
    private String text2;
    @Via
    @Inject
    @Named("jcr:lastModified")
    private String lastmodifiedby;
    @Via
    @Inject
    @Default(values = "06/04/2026")
    private String date;
    @ChildResource
    private List<Resource> students;
    @Self
    private SlingHttpServletRequest request;


    public String getText() {
        return text;
    }
    public String getText2() {
        return text2;
    }
    public String getLastmodifiedby() {
        return lastmodifiedby;
    }
    public String getDate() {
        return date;
    }
    public String getAdress(){
         Resource resource=request.getResource();
         return resource.getValueMap().get("adress",String.class);

    }

    public List<Map<String, String>> getstudents(){
        List<Map<String ,String>> list=new ArrayList<Map<String ,String>>();
        if(students!=null){
            for (Resource resource : students) {
                Map<String, String> map = new HashMap<String, String>();
                map.put("text3",resource.getValueMap().get("text3",""));
                map.put("text4",resource.getValueMap().get("text4",""));
                map.put("text3",resource.getValueMap().get("text3",""));
                map.put("text4",resource.getValueMap().get("text4",""));
                list.add(map);

            }
        }
        return list;
    }

}
