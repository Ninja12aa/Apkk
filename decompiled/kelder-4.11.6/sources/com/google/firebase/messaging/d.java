package com.google.firebase.messaging;

import android.content.Intent;
import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8157S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8158T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8159U;

    public /* synthetic */ d(int i5, Object obj, Object obj2) {
        this.f8157S = i5;
        this.f8158T = obj;
        this.f8159U = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8157S) {
            case 0:
                ((FcmLifecycleCallbacks) this.f8158T).lambda$onActivityCreated$0((Intent) this.f8159U);
                break;
            default:
                ((ImageDownload) this.f8158T).lambda$start$0((C1498k) this.f8159U);
                break;
        }
    }
}
