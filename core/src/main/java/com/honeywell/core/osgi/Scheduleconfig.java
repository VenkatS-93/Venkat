package com.honeywell.core.osgi;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name="schedulerimp ", description = "my choice ")
public @interface Scheduleconfig {
    @AttributeDefinition(name= "cron_expression",type= AttributeType.STRING,description = "this  should ber used for something")
    String cron_expression() default"*/5 * * * *";
}
