package com.google.android.play.integrity.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IInterface;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class v extends r {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ac f63a;

    v(ac acVar) {
        this.f63a = acVar;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b() {
        Object obj;
        AtomicInteger atomicInteger;
        IInterface iInterface;
        q qVar;
        Context context;
        ServiceConnection serviceConnection;
        AtomicInteger atomicInteger2;
        q qVar2;
        obj = this.f63a.g;
        synchronized (obj) {
            atomicInteger = this.f63a.m;
            if (atomicInteger.get() > 0) {
                atomicInteger2 = this.f63a.m;
                if (atomicInteger2.decrementAndGet() > 0) {
                    qVar2 = this.f63a.c;
                    qVar2.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
            }
            ac acVar = this.f63a;
            iInterface = acVar.o;
            if (iInterface != null) {
                qVar = acVar.c;
                qVar.c("Unbind from service.", new Object[0]);
                ac acVar2 = this.f63a;
                context = acVar2.b;
                serviceConnection = acVar2.n;
                context.unbindService(serviceConnection);
                this.f63a.h = false;
                this.f63a.o = null;
                this.f63a.n = null;
            }
            this.f63a.x();
        }
    }
}
