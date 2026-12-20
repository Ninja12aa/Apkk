package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import A3.f;
import X4.d;
import X4.n;
import X4.r;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.camera.camera2.impl.RunnableC1312f;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f17091a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        r.b(getApplicationContext());
        d.b bVarA = n.a();
        bVarA.b(string);
        bVarA.f9395c = p116h5.a.b(i10);
        if (string2 != null) {
            bVarA.f9394b = Base64.decode(string2, 0);
        }
        p053d5.d dVar = r.a().f9423d;
        d dVarA = bVarA.a();
        f fVar = new f(27, this, jobParameters);
        dVar.getClass();
        dVar.f26464e.execute(new RunnableC1312f(dVar, dVarA, i11, fVar, 1));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
