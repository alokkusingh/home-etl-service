package com.alok.home.audit;

import com.alok.home.commons.audit.client.AuditEventClient;
import com.alok.home.commons.audit.model.AuditEventCategory;
import com.alok.home.commons.audit.model.AuditOutcome;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AuditJobLauncherTest {

    private final JobLauncher jobLauncher = mock(JobLauncher.class);
    private final AuditEventClient auditEventClient = mock(AuditEventClient.class);
    private final AuditJobLauncher auditJobLauncher = new AuditJobLauncher(jobLauncher, auditEventClient);

    @BeforeEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @AfterEach
    void cleanUpSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void recordsCompletedJobAsSuccessfulSystemActivity() throws Exception {
        Job job = job("Expense-ETL-Job");
        JobParameters parameters = new JobParametersBuilder().toJobParameters();
        JobExecution execution = execution(BatchStatus.COMPLETED);
        when(jobLauncher.run(job, parameters)).thenReturn(execution);

        assertSame(execution, auditJobLauncher.run(job, parameters));

        verify(auditEventClient).record(argThat(event ->
                event.actor().equals("system")
                        && event.category() == AuditEventCategory.SCHEDULED_ACTIVITY
                        && event.source().equals("home-etl-service")
                        && event.action().equals("batch.job.Expense-ETL-Job")
                        && event.outcome() == AuditOutcome.SUCCESS
                        && event.statusCode() == 200
                        && event.httpMethod() == null
                        && event.requestPath() == null));
    }

    @Test
    void recordsFailedJobExecution() throws Exception {
        Job job = job("Tax-ETL-Job");
        JobParameters parameters = new JobParametersBuilder().toJobParameters();
        JobExecution execution = execution(BatchStatus.FAILED);
        when(jobLauncher.run(job, parameters)).thenReturn(execution);

        auditJobLauncher.run(job, parameters);

        verify(auditEventClient).record(argThat(event ->
                event.action().equals("batch.job.Tax-ETL-Job")
                        && event.outcome() == AuditOutcome.FAILURE
                        && event.statusCode() == 500));
    }

    @Test
    void recordsAndRethrowsJobLauncherFailure() throws Exception {
        Job job = job("Investment-ETL-Job");
        JobParameters parameters = new JobParametersBuilder().toJobParameters();
        IllegalStateException failure = new IllegalStateException("batch failed");
        when(jobLauncher.run(job, parameters)).thenThrow(failure);

        assertSame(failure, assertThrows(IllegalStateException.class, () -> auditJobLauncher.run(job, parameters)));

        verify(auditEventClient).record(argThat(event ->
                event.action().equals("batch.job.Investment-ETL-Job")
                        && event.outcome() == AuditOutcome.FAILURE
                        && event.statusCode() == 500));
    }

    @Test
    void attributesAuthenticatedJobToCurrentUser() throws Exception {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user@example.com", "not-used", List.of())
        );
        Job job = job("ManualAccount-ETL-Job");
        JobParameters parameters = new JobParametersBuilder().toJobParameters();
        JobExecution execution = execution(BatchStatus.COMPLETED);
        when(jobLauncher.run(job, parameters)).thenReturn(execution);

        auditJobLauncher.run(job, parameters);

        verify(auditEventClient).record(argThat(event -> event.actor().equals("user@example.com")));
    }

    private Job job(String name) {
        Job job = mock(Job.class);
        when(job.getName()).thenReturn(name);
        return job;
    }

    private JobExecution execution(BatchStatus status) {
        JobExecution execution = mock(JobExecution.class);
        when(execution.getStatus()).thenReturn(status);
        return execution;
    }
}