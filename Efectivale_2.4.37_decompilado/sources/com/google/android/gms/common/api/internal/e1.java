package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e1 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: e, reason: collision with root package name */
    protected volatile boolean f7204e;

    /* renamed from: f, reason: collision with root package name */
    protected final AtomicReference f7205f;

    /* renamed from: g, reason: collision with root package name */
    private final Handler f7206g;

    /* renamed from: h, reason: collision with root package name */
    protected final com.google.android.gms.common.a f7207h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e1(LifecycleFragment lifecycleFragment, com.google.android.gms.common.a aVar) {
        super(lifecycleFragment);
        this.f7205f = new AtomicReference(null);
        this.f7206g = new f2.l(Looper.getMainLooper());
        this.f7207h = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ConnectionResult connectionResult, int i6) {
        this.f7205f.set(null);
        m(connectionResult, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f7205f.set(null);
        n();
    }

    private static final int p(b1 b1Var) {
        if (b1Var == null) {
            return -1;
        }
        return b1Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i6, int i7, Intent intent) {
        b1 b1Var = (b1) this.f7205f.get();
        if (i6 != 1) {
            if (i6 == 2) {
                int i8 = this.f7207h.i(b());
                if (i8 == 0) {
                    o();
                    return;
                } else if (b1Var != null) {
                    if (b1Var.b().t0() == 18 && i8 == 18) {
                        return;
                    }
                } else {
                    return;
                }
            }
        } else {
            if (i7 == -1) {
                o();
                return;
            }
            if (i7 == 0) {
                if (b1Var != null) {
                    int i9 = 13;
                    if (intent != null) {
                        i9 = intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
                    }
                    l(new ConnectionResult(i9, null, b1Var.b().toString()), p(b1Var));
                    return;
                }
                return;
            }
        }
        if (b1Var != null) {
            l(b1Var.b(), b1Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        b1 b1Var;
        super.f(bundle);
        if (bundle != null) {
            AtomicReference atomicReference = this.f7205f;
            if (bundle.getBoolean("resolving_error", false)) {
                b1Var = new b1(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1));
            } else {
                b1Var = null;
            }
            atomicReference.set(b1Var);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        b1 b1Var = (b1) this.f7205f.get();
        if (b1Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", b1Var.a());
        bundle.putInt("failed_status", b1Var.b().t0());
        bundle.putParcelable("failed_resolution", b1Var.b().v0());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f7204e = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.f7204e = false;
    }

    protected abstract void m(ConnectionResult connectionResult, int i6);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new ConnectionResult(13, null), p((b1) this.f7205f.get()));
    }

    public final void s(ConnectionResult connectionResult, int i6) {
        b1 b1Var = new b1(connectionResult, i6);
        AtomicReference atomicReference = this.f7205f;
        while (!r1.u.a(atomicReference, null, b1Var)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        this.f7206g.post(new d1(this, b1Var));
    }
}
