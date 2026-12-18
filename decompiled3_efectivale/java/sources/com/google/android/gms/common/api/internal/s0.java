package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class s0 extends r1.o {

    /* renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.tasks.d f7277b;

    public s0(int i6, com.google.android.gms.tasks.d dVar) {
        super(i6);
        this.f7277b = dVar;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void a(Status status) {
        this.f7277b.d(new q1.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void b(Exception exc) {
        this.f7277b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void c(k0 k0Var) {
        try {
            h(k0Var);
        } catch (DeadObjectException e6) {
            a(y0.e(e6));
            throw e6;
        } catch (RemoteException e7) {
            a(y0.e(e7));
        } catch (RuntimeException e8) {
            this.f7277b.d(e8);
        }
    }

    protected abstract void h(k0 k0Var);
}
