package com.google.firebase.crashlytics.internal.common;

import android.os.Bundle;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes.dex */
public class CallableC2452u implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f21626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2449q f21627b;

    public CallableC2452u(C2449q c2449q, long j10) {
        this.f21627b = c2449q;
        this.f21626a = j10;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.FATAL, 1);
        bundle.putLong(Constants.TIMESTAMP, this.f21626a);
        this.f21627b.f21608k.g(bundle);
        return null;
    }
}
