package com.honeywell.core.schedulers;

import com.honeywell.core.models.productprice;
import com.honeywell.core.models.productpriceinter;
import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(immediate = true, service = Runnable.class)
public class productPricetime implements Runnable {
    private static final Logger log= LoggerFactory.getLogger(productprice.class);
   @Reference
    Scheduler scheduler;
   @Reference
   productpriceinter printer;
    @Activate
    public void AddScheduler() {
        log.info("tell me if the scheduler is working");
        printer.processprice(200,"*/5 * * * *");
        ScheduleOptions so =scheduler.EXPR("*/5 * * * *");
        scheduler.schedule(this, so);
    }

    @Override
    public void run() {
log.info("tell me if the scheduler is working111112");
        printer.processprice(200,"*/5 * * * *");
    }
}
