package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.util.Log;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import r3.C1701e;

/* renamed from: com.google.android.gms.internal.measurement.i5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0858i5 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7371S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f7372T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Serializable f7373U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f7374V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f7375W;

    public /* synthetic */ RunnableC0858i5(Object obj, Serializable serializable, Object obj2, Object obj3, int i5) {
        this.f7371S = i5;
        this.f7372T = obj;
        this.f7373U = serializable;
        this.f7374V = obj2;
        this.f7375W = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7371S) {
            case 0:
                r3.Y y6 = (r3.Y) this.f7372T;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f7373U;
                Context context = (Context) this.f7374V;
                C0848h5 c0848h5 = (C0848h5) this.f7375W;
                if ((y6.f11687S instanceof C1701e) && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        context.unregisterReceiver(c0848h5);
                        break;
                    } catch (IllegalArgumentException e6) {
                        Log.w("DirectBootUtils", "Failed to unregister receiver", e6);
                        return;
                    }
                }
                break;
            default:
                P2 p22 = AbstractC0988w5.f7646a;
                X0 x02 = (X0) p22.f7075T;
                Level level = (Level) this.f7372T;
                boolean e7 = x02.e(level);
                ((C0852i) AbstractC0802d.f7285a).getClass();
                C0902n.f7456b.a((String) x02.f7183a, level, e7);
                ((InterfaceC0821e8) ((InterfaceC0821e8) (!e7 ? P2.f7073W : new C0831f8(p22, level)).b((Exception) this.f7373U)).a()).c((String) this.f7374V, (Object[]) this.f7375W);
                break;
        }
    }
}
