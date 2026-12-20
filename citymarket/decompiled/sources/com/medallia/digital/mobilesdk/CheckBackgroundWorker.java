package com.medallia.digital.mobilesdk;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.medallia.digital.mobilesdk.c7;

/* loaded from: classes3.dex */
public class CheckBackgroundWorker extends Worker {
    public CheckBackgroundWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private void a() {
        u3.f().b();
    }

    private void b() {
        c7.b().b(c7.a.BG_STARTED_TIMESTAMP, System.currentTimeMillis());
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        if (!q3.b().f()) {
            return ListenableWorker.a.b();
        }
        if (!c7.b().a(c7.a.IS_ON_DESTROY_CALLED, false)) {
            u3.f().d();
            b();
            a();
        }
        return ListenableWorker.a.c();
    }
}
