package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a1 extends e1 {

    /* renamed from: i, reason: collision with root package name */
    private final SparseArray f7115i;

    private a1(LifecycleFragment lifecycleFragment) {
        super(lifecycleFragment, com.google.android.gms.common.a.p());
        this.f7115i = new SparseArray();
        this.f7106b.b("AutoManageHelper", this);
    }

    public static a1 t(r1.c cVar) {
        LifecycleFragment d6 = LifecycleCallback.d(cVar);
        a1 a1Var = (a1) d6.c("AutoManageHelper", a1.class);
        if (a1Var != null) {
            return a1Var;
        }
        return new a1(d6);
    }

    private final z0 w(int i6) {
        if (this.f7115i.size() <= i6) {
            return null;
        }
        SparseArray sparseArray = this.f7115i;
        return (z0) sparseArray.get(sparseArray.keyAt(i6));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i6 = 0; i6 < this.f7115i.size(); i6++) {
            z0 w6 = w(i6);
            if (w6 != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(w6.f7315b);
                printWriter.println(":");
                w6.f7316e.d(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.e1, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        String.valueOf(this.f7115i);
        if (this.f7205f.get() == null) {
            for (int i6 = 0; i6 < this.f7115i.size(); i6++) {
                z0 w6 = w(i6);
                if (w6 != null) {
                    w6.f7316e.connect();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.e1, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        for (int i6 = 0; i6 < this.f7115i.size(); i6++) {
            z0 w6 = w(i6);
            if (w6 != null) {
                w6.f7316e.disconnect();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.e1
    protected final void m(ConnectionResult connectionResult, int i6) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i6 < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        z0 z0Var = (z0) this.f7115i.get(i6);
        if (z0Var != null) {
            v(i6);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = z0Var.f7317f;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.e1
    protected final void n() {
        for (int i6 = 0; i6 < this.f7115i.size(); i6++) {
            z0 w6 = w(i6);
            if (w6 != null) {
                w6.f7316e.connect();
            }
        }
    }

    public final void u(int i6, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        boolean z6;
        t1.e.n(googleApiClient, "GoogleApiClient instance cannot be null");
        String str = "Already managing a GoogleApiClient with id " + i6;
        if (this.f7115i.indexOfKey(i6) < 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.r(z6, str);
        b1 b1Var = (b1) this.f7205f.get();
        String.valueOf(b1Var);
        z0 z0Var = new z0(this, i6, googleApiClient, onConnectionFailedListener);
        googleApiClient.i(z0Var);
        this.f7115i.put(i6, z0Var);
        if (this.f7204e && b1Var == null) {
            "connecting ".concat(googleApiClient.toString());
            googleApiClient.connect();
        }
    }

    public final void v(int i6) {
        z0 z0Var = (z0) this.f7115i.get(i6);
        this.f7115i.remove(i6);
        if (z0Var != null) {
            z0Var.f7316e.j(z0Var);
            z0Var.f7316e.disconnect();
        }
    }
}
