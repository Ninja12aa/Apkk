package com.medallia.digital.mobilesdk;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes3.dex */
public class LocalNotificationWorker extends Worker {
    public LocalNotificationWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    public androidx.work.k.a doWork() {
        E1.f().a();
        E1.f().b();
        return new androidx.work.k.a.c();
    }
}
