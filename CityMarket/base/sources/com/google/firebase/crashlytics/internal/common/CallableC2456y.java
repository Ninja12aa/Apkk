package com.google.firebase.crashlytics.internal.common;

import androidx.camera.camera2.impl.RunnableC1320j;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC2456y implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f21636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f21637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f21638c;

    public /* synthetic */ CallableC2456y(B b10, long j10, String str) {
        this.f21636a = b10;
        this.f21637b = j10;
        this.f21638c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        B b10 = this.f21636a;
        return b10.f21491p.f36691b.a(new RunnableC1320j(b10, this.f21637b, this.f21638c));
    }
}
