package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import L4.a;
import U1.y;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import b2.i;
import b2.q;
import h2.RunnableC1033d;
import java.util.concurrent.Executor;
import l2.AbstractC1382a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ int f6478H = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i6 = jobParameters.getExtras().getInt("priority");
        int i7 = jobParameters.getExtras().getInt("attemptNumber");
        q.b(getApplicationContext());
        C1567k a6 = i.a();
        a6.G(string);
        a6.f12440Q = AbstractC1382a.b(i6);
        if (string2 != null) {
            a6.f12439M = Base64.decode(string2, 0);
        }
        a aVar = q.a().f6231d;
        ((Executor) aVar.f1921e).execute(new RunnableC1033d(aVar, a6.g(), i7, new y(this, 4, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
