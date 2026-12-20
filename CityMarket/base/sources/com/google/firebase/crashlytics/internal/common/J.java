package com.google.firebase.crashlytics.internal.common;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ExecutorUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class J extends AbstractRunnableC2436d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f21520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExecutorService f21521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f21522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f21523d;

    public J(String str, ExecutorService executorService, long j10, TimeUnit timeUnit) {
        this.f21520a = str;
        this.f21521b = executorService;
        this.f21522c = j10;
        this.f21523d = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.internal.common.AbstractRunnableC2436d
    public final void a() {
        String str = this.f21520a;
        ExecutorService executorService = this.f21521b;
        try {
            p293s7.f fVar = p293s7.f.f35828b;
            fVar.b("Executing shutdown hook for " + str, null);
            executorService.shutdown();
            if (executorService.awaitTermination(this.f21522c, this.f21523d)) {
                return;
            }
            fVar.b(str + " did not shut down in the allocated time. Requesting immediate shutdown.", null);
            executorService.shutdownNow();
        } catch (InterruptedException unused) {
            p293s7.f fVar2 = p293s7.f.f35828b;
            Locale locale = Locale.US;
            fVar2.b("Interrupted while waiting for " + str + " to shut down. Requesting immediate shutdown.", null);
            executorService.shutdownNow();
        }
    }
}
