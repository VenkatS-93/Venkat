package com.honeywell.core.osgi;

import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = Runnable.class,immediate = true)
public class Scheduleconfigimpl implements Runnable{
    private static Logger log = LoggerFactory.getLogger(Scheduleconfigimpl.class);
    @Reference
    private Scheduler scheduler;
    private static final String JOB_NAME = "AlarmScheduler";

    @Override
    public void run() {
log.info("Scheduleconfigimpl started");
    }
    @Activate
    public void activate(Scheduleconfig config) {
        String cron = config.cron_expression();
        ScheduleOptions options = scheduler.EXPR(cron);
        options.name(JOB_NAME );
        scheduler.schedule(this, options);
        log.info("schedule started{}",cron);
    }
}
