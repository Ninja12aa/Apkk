package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import Y2.i;
import Y2.p;
import Z4.d;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import e3.e;
import i3.AbstractC0810a;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import p2.b;

/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9907a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i9 = jobParameters.getExtras().getInt(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
        int i10 = jobParameters.getExtras().getInt("attemptNumber");
        p.b(getApplicationContext());
        b a2 = i.a();
        a2.C(string);
        a2.f14914d = AbstractC0810a.b(i9);
        if (string2 != null) {
            a2.f14913c = Base64.decode(string2, 0);
        }
        e3.i iVar = p.a().f7886d;
        i j9 = a2.j();
        d dVar = new d(9, this, jobParameters);
        iVar.getClass();
        iVar.f11563e.execute(new e(iVar, j9, i10, dVar));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
