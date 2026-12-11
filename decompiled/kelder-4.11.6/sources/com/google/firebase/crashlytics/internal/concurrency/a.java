package com.google.firebase.crashlytics.internal.concurrency;

import java.util.concurrent.Callable;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC1489b {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8115S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Callable f8116T;

    public /* synthetic */ a(Callable callable, int i5) {
        this.f8115S = i5;
        this.f8116T = callable;
    }

    @Override // k3.InterfaceC1489b
    public final Object g(AbstractC1497j abstractC1497j) {
        AbstractC1497j lambda$submit$0;
        AbstractC1497j lambda$submitTask$2;
        AbstractC1497j lambda$submitTask$3;
        AbstractC1497j lambda$submitTaskOnSuccess$4;
        switch (this.f8115S) {
            case 0:
                lambda$submit$0 = CrashlyticsWorker.lambda$submit$0(this.f8116T, abstractC1497j);
                return lambda$submit$0;
            case 1:
                lambda$submitTask$2 = CrashlyticsWorker.lambda$submitTask$2(this.f8116T, abstractC1497j);
                return lambda$submitTask$2;
            case 2:
                lambda$submitTask$3 = CrashlyticsWorker.lambda$submitTask$3(this.f8116T, abstractC1497j);
                return lambda$submitTask$3;
            default:
                lambda$submitTaskOnSuccess$4 = CrashlyticsWorker.lambda$submitTaskOnSuccess$4(this.f8116T, abstractC1497j);
                return lambda$submitTaskOnSuccess$4;
        }
    }
}
