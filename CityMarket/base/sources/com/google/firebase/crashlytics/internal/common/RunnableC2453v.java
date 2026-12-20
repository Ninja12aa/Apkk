package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2453v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f21629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.crashlytics.internal.settings.f f21630c;

    public /* synthetic */ RunnableC2453v(B b10, com.google.firebase.crashlytics.internal.settings.f fVar, int i10) {
        this.f21628a = i10;
        this.f21629b = b10;
        this.f21630c = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21628a) {
            case 0:
                this.f21629b.a(this.f21630c);
                break;
            default:
                this.f21629b.a(this.f21630c);
                break;
        }
    }
}
