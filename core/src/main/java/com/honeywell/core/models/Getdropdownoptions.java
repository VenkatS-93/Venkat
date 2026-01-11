package com.honeywell.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;



import java.util.ArrayList;
import java.util.List;

@Model(adaptables= Resource.class, adapters = Getdropdownoptions.class, resourceType = "honeywell/components/SearchBar", defaultInjectionStrategy=DefaultInjectionStrategy.OPTIONAL)
public class Getdropdownoptions {
    @ChildResource (name="path")
    private List<Resource> path;
    public List<String>getDropdownPath() {
        List<String> list = new ArrayList<>();
        if (path != null) {
            for (Resource res : path) {
                String paths=res.getValueMap().get("dropdownoptions", String.class);
                list.add(paths);
            }

        }

        return list;
    }

}
