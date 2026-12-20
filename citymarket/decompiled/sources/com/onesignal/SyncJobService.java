package com.onesignal;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.onesignal.e3;
import com.onesignal.w3;

/* loaded from: classes3.dex */
public class SyncJobService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        e3.q().b(this, new e3.b(this, jobParameters));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        boolean l10 = e3.q().l();
        w3.a(w3.w.DEBUG, "SyncJobService onStopJob called, system conditions not available reschedule: " + l10);
        return l10;
    }
}
