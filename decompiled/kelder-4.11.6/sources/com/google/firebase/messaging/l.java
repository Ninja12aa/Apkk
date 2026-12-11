package com.google.firebase.messaging;

import android.content.Intent;
import com.google.firebase.messaging.WithinAppServiceConnection;
import java.util.concurrent.ScheduledFuture;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;
import k3.InterfaceC1491d;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements InterfaceC1489b, InterfaceC1491d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8174S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8175T;

    public /* synthetic */ l(int i5, Object obj) {
        this.f8174S = i5;
        this.f8175T = obj;
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        String lambda$extractResponseWhenComplete$0;
        lambda$extractResponseWhenComplete$0 = ((GmsRpc) this.f8175T).lambda$extractResponseWhenComplete$0(abstractC1497j);
        return lambda$extractResponseWhenComplete$0;
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        switch (this.f8174S) {
            case 1:
                WakeLockHolder.completeWakefulIntent((Intent) this.f8175T);
                break;
            case 2:
                ((WithinAppServiceConnection.BindRequest) this.f8175T).finish();
                break;
            default:
                ((ScheduledFuture) this.f8175T).cancel(false);
                break;
        }
    }
}
