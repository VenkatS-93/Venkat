package com.honeywell.core.models;


import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Model(adaptables= Resource.class)
public class productdetailsmodel {
private static final Logger LOG = LoggerFactory.getLogger(productdetailsmodel.class);
@OSGiService
    public productdetails productdetails;
@ValueMapValue
    private String productname;
@ValueMapValue
    private double value;
public String getproductname() {
    return productname;
}
public double getvalue() {
    return value;
}
public productdetails getProductdetails() {
    return (productdetails) productdetails.productdetails(productname,value);
}
}

