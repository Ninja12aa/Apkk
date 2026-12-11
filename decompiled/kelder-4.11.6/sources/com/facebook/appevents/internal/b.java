package com.facebook.appevents.internal;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6696S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ long f6697T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ String f6698U;

    public /* synthetic */ b(long j, String str, int i5) {
        this.f6696S = i5;
        this.f6697T = j;
        this.f6698U = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6696S) {
            case 0:
                ActivityLifecycleTracker.onActivityPaused$lambda$7(this.f6697T, this.f6698U);
                break;
            default:
                ActivityLifecycleTracker.onActivityPaused$lambda$7$lambda$5(this.f6697T, this.f6698U);
                break;
        }
    }
}
