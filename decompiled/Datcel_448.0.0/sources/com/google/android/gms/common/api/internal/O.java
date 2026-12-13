package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import u3.C1285d;

/* loaded from: classes.dex */
public final class O extends G {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0562v f10025b;

    /* renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f10026c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0560t f10027d;

    public O(int i9, AbstractC0562v abstractC0562v, TaskCompletionSource taskCompletionSource, InterfaceC0560t interfaceC0560t) {
        super(i9);
        this.f10026c = taskCompletionSource;
        this.f10025b = abstractC0562v;
        this.f10027d = interfaceC0560t;
        if (i9 == 2 && abstractC0562v.f10076b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void a(Status status) {
        ((Y7.b) this.f10027d).getClass();
        this.f10026c.trySetException(com.google.android.gms.common.internal.D.k(status));
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void b(RuntimeException runtimeException) {
        this.f10026c.trySetException(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void c(C0564x c0564x, boolean z8) {
        Boolean valueOf = Boolean.valueOf(z8);
        Map map = (Map) c0564x.f10079b;
        TaskCompletionSource taskCompletionSource = this.f10026c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new W(c0564x, taskCompletionSource));
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void d(A a2) {
        TaskCompletionSource taskCompletionSource = this.f10026c;
        try {
            AbstractC0562v abstractC0562v = this.f10025b;
            ((InterfaceC0559s) ((J) abstractC0562v).f10019d.f5048d).accept(a2.f9987b, taskCompletionSource);
        } catch (DeadObjectException e9) {
            throw e9;
        } catch (RemoteException e10) {
            a(Q.e(e10));
        } catch (RuntimeException e11) {
            taskCompletionSource.trySetException(e11);
        }
    }

    @Override // com.google.android.gms.common.api.internal.G
    public final C1285d[] f(A a2) {
        return this.f10025b.f10075a;
    }

    @Override // com.google.android.gms.common.api.internal.G
    public final boolean g(A a2) {
        return this.f10025b.f10076b;
    }
}
