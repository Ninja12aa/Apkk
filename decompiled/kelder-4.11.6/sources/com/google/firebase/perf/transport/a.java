package com.google.firebase.perf.transport;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8203S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ TransportManager f8204T;

    public /* synthetic */ a(TransportManager transportManager, int i5) {
        this.f8203S = i5;
        this.f8204T = transportManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8203S) {
            case 0:
                this.f8204T.lambda$onUpdateAppState$1();
                break;
            default:
                this.f8204T.syncInit();
                break;
        }
    }
}
