package com.honeywell.core.osgi;


import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ObjectClassDefinition(name="pricevalue", description = "this should be get price ")
public @interface productConfig {
    public static final Logger log= LoggerFactory.getLogger(productConfig.class);
    @AttributeDefinition(name = "value",
            type = AttributeType.INTEGER,
            description = "THIS SI ALSO FOR VALUe")
    int getvalue()default 200;
    @AttributeDefinition(name="cronexpression",type=AttributeType.STRING,description = "this is the scheduler")
    String getcronexpression()default "*/5 * * * *";

}
