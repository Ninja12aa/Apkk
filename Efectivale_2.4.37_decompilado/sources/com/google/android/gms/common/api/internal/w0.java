package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w0 extends r1.o {

    /* renamed from: b, reason: collision with root package name */
    private final d f7307b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.d f7308c;

    /* renamed from: d, reason: collision with root package name */
    private final StatusExceptionMapper f7309d;

    public w0(int i6, d dVar, com.google.android.gms.tasks.d dVar2, StatusExceptionMapper statusExceptionMapper) {
        super(i6);
        this.f7308c = dVar2;
        this.f7307b = dVar;
        this.f7309d = statusExceptionMapper;
        if (i6 == 2 && dVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void a(Status status) {
        this.f7308c.d(this.f7309d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void b(Exception exc) {
        this.f7308c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void c(k0 k0Var) {
        try {
            this.f7307b.b(k0Var.r(), this.f7308c);
        } catch (DeadObjectException e6) {
            throw e6;
        } catch (RemoteException e7) {
            a(y0.e(e7));
        } catch (RuntimeException e8) {
            this.f7308c.d(e8);
        }
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void d(h hVar, boolean z6) {
        hVar.d(this.f7308c, z6);
    }

    @Override // r1.o
    public final boolean f(k0 k0Var) {
        return this.f7307b.c();
    }

    @Override // r1.o
    public final Feature[] g(k0 k0Var) {
        return this.f7307b.e();
    }
}
