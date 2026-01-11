package com.honeywell.core.models;


import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;
import org.apache.sling.api.SlingHttpServletRequest;


import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ScriptVariable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;

@Model(adaptables=SlingHttpServletRequest.class, resourceType="honeywell/components/page"  ,defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class GetPagedetails {
    private static final Logger LOG = LoggerFactory.getLogger(GetPagedetails.class);
    @PostConstruct
    public void init(){
        LOG.info("PostConstruct");
    }
    @ScriptVariable
    private PageManager pageManager;
    public String GetValues(){
        Page page =pageManager.getPage("/content/honeywell/us/en");
        String primarytype =page.getProperties().get("jcr:title",String.class);
        return  primarytype;
    }


}
