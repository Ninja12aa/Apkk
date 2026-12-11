package com.google.firebase.messaging;

import com.google.firebase.messaging.WithinAppServiceConnection;

/* loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8183S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8184T;

    public /* synthetic */ p(int i5, Object obj) {
        this.f8183S = i5;
        this.f8184T = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8183S) {
            case 0:
                ((SharedPreferencesQueue) this.f8184T).syncState();
                break;
            default:
                ((WithinAppServiceConnection.BindRequest) this.f8184T).lambda$arrangeTimeout$0();
                break;
        }
    }
}
