package com.google.firebase.crashlytics.internal.common;

import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8097S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8098T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8099U;

    public /* synthetic */ c(int i5, Object obj, Object obj2) {
        this.f8097S = i5;
        this.f8098T = obj;
        this.f8099U = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8097S) {
            case 0:
                ((CrashlyticsController) this.f8098T).lambda$openSession$1((String) this.f8099U);
                break;
            case 1:
                ((CrashlyticsCore) this.f8098T).lambda$setCustomKeys$6((Map) this.f8099U);
                break;
            case 2:
                ((CrashlyticsCore) this.f8098T).lambda$logFatalException$8((Throwable) this.f8099U);
                break;
            default:
                ((CrashlyticsCore) this.f8098T).lambda$setUserId$4((String) this.f8099U);
                break;
        }
    }
}
