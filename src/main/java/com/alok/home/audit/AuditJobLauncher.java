package com.alok.home.audit;

import com.alok.home.commons.audit.client.AuditEventClient;
import com.alok.home.commons.audit.model.AuditEventCategory;
import com.alok.home.commons.audit.model.AuditEventRequest;
import com.alok.home.commons.audit.model.AuditOutcome;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionException;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuditJobLauncher {

    private static final Logger log = LoggerFactory.getLogger(AuditJobLauncher.class);

    private final JobLauncher jobLauncher;
    private final AuditEventClient auditEventClient;

    public AuditJobLauncher(JobLauncher jobLauncher, AuditEventClient auditEventClient) {
        this.jobLauncher = jobLauncher;
        this.auditEventClient = auditEventClient;
    }

    public JobExecution run(Job job, JobParameters jobParameters) throws JobExecutionException {
        try {
            JobExecution execution = jobLauncher.run(job, jobParameters);
            boolean successful = execution != null && execution.getStatus() == BatchStatus.COMPLETED;
            record(job.getName(), successful);
            return execution;
        } catch (JobExecutionException | RuntimeException exception) {
            record(job.getName(), false);
            throw exception;
        }
    }

    private void record(String jobName, boolean successful) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String actor = authentication != null
                    && authentication.isAuthenticated()
                    && !(authentication instanceof AnonymousAuthenticationToken)
                    && authentication.getName() != null
                    && !authentication.getName().isBlank()
                    ? authentication.getName()
                    : "system";

            auditEventClient.record(new AuditEventRequest(
                    actor,
                    AuditEventCategory.SCHEDULED_ACTIVITY,
                    "home-etl-service",
                    "batch.job." + jobName,
                    null,
                    null,
                    successful ? AuditOutcome.SUCCESS : AuditOutcome.FAILURE,
                    successful ? 200 : 500
            ));
        } catch (RuntimeException exception) {
            log.warn("Unable to record ETL job audit event");
        }
    }
}