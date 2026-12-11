package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import c0.RunnableC0726o;
import e.c;
import g3.J1;
import m2.j;
import m2.q;
import s2.g;
import w2.AbstractC1843a;

/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* renamed from: S, reason: collision with root package name */
    public static final /* synthetic */ int f6701S = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i5 = jobParameters.getExtras().getInt("priority");
        int i6 = jobParameters.getExtras().getInt("attemptNumber");
        q.b(getApplicationContext());
        J1 a3 = j.a();
        a3.k(string);
        a3.f9190U = AbstractC1843a.b(i5);
        if (string2 != null) {
            a3.f9191V = Base64.decode(string2, 0);
        }
        g gVar = q.a().f10921d;
        j c6 = a3.c();
        c cVar = new c(12, this, jobParameters);
        gVar.getClass();
        gVar.f11737e.execute(new RunnableC0726o(gVar, c6, i6, cVar));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
