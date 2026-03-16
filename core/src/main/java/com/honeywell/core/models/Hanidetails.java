package com.honeywell.core.models;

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

@Model(adaptables=Resource.class,resourceType="honeywell/components/childnodecomponent", defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Hanidetails {
    private static final Logger log = LoggerFactory.getLogger(Hanidetails.class);
  @ChildResource(name="hanvikadet")
    private List<Resource> hanvikadet;
  private List<Map<String,String>> hanvikadetmap;
  @PostConstruct
    public void init(){
      List<Map<String,String>>detmap=new ArrayList<>();
      if(hanvikadet!=null){
          for( Resource res:hanvikadet){
               ValueMap val =res.getValueMap();
               Map<String,String> map=new HashMap<>();
               map.put("hanvika1" , val.get("hanvika1",""));
               map.put("hanvika2" , val.get("hanvika2",""));
              detmap.add(map);

          }
          log.info("my sling model injected successfully{}");

      }else{
          log.info("my sling model  not injected successfully");
      }
      hanvikadetmap = detmap;
  }
  public List<Map<String,String>> getHanvikadetmap() {
      return hanvikadetmap;
  }

}
