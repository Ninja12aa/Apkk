package com.medallia.digital.mobilesdk;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes3.dex */
public class CheckBackgroundWorker extends Worker {
    public CheckBackgroundWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private void a() {
        E1.f().b();
    }

    private void b() {
        C2638z3.b().b(C2638z3.a.BG_STARTED_TIMESTAMP, System.currentTimeMillis());
    }

    @Override // androidx.work.Worker
    @NonNull
    public androidx.work.k.a doWork() {
        if (!A1.b().f()) {
            return new androidx.work.k.a.b();
        }
        if (!C2638z3.b().a(C2638z3.a.IS_ON_DESTROY_CALLED, false)) {
            E1.f().d();
            b();
            a();
        }
        return new androidx.work.k.a.c();
    }
}
