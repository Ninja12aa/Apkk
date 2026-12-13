package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import u3.C1285d;

/* loaded from: classes.dex */
public final class P extends G {

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f10028b;

    public P(int i9, TaskCompletionSource taskCompletionSource) {
        super(i9);
        this.f10028b = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void a(Status status) {
        this.f10028b.trySetException(new com.google.android.gms.common.api.j(status));
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void b(RuntimeException runtimeException) {
        this.f10028b.trySetException(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final /* bridge */ /* synthetic */ void c(C0564x c0564x, boolean z8) {
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void d(A a2) {
        try {
            h(a2);
        } catch (DeadObjectException e9) {
            a(Q.e(e9));
            throw e9;
        } catch (RemoteException e10) {
            a(Q.e(e10));
        } catch (RuntimeException e11) {
            this.f10028b.trySetException(e11);
        }
    }

    @Override // com.google.android.gms.common.api.internal.G
    public final C1285d[] f(A a2) {
        U4.e.n(a2.f9991f.get(null));
        return null;
    }

    @Override // com.google.android.gms.common.api.internal.G
    public final boolean g(A a2) {
        U4.e.n(a2.f9991f.get(null));
        return false;
    }

    public final void h(A a2) {
        U4.e.n(a2.f9991f.remove(null));
        this.f10028b.trySetResult(Boolean.FALSE);
    }
}
