package com.honeywell.core.models;


import com.day.cq.wcm.api.Page;
import org.apache.sling.api.SlingHttpServletRequest;

import org.apache.sling.api.resource.Resource;

import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ScriptVariable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;


@Model(adaptables = SlingHttpServletRequest.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class multifielddetailswithcurrentpageproperties {
    private static final Logger LOG= LoggerFactory.getLogger(multifielddetailswithcurrentpageproperties.class);
    @PostConstruct
    public void getdetails1(){
        LOG.info("getdetails1");
    }

    @ScriptVariable
   private Page currentPage;

    @ChildResource(name="field")
    private List<Resource> details;
    public String[] getDetails() {
        if (currentPage == null) {
            return new String[0];
        }

        return new String[]{
                currentPage.getTitle(),
                currentPage.getProperties().get("jcr:title", String.class)
        };
    }
    public List<String> getDetails2(){
        List<String> titles= new ArrayList<>();

if(details!=null){
    for(Resource r:details){
        String employename=r.getValueMap().get("employename", String.class);
       String employename2= r.getValueMap().get("employename2", String.class);

        if (employename != null) {
            titles.add(employename);
        }
        if (employename2 != null) {
            titles.add(employename2);
        }
    }
}
        return titles;
    }

}


