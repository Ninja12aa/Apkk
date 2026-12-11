package u;

import java.util.LinkedHashSet;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class t0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12110S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ w0 f12111T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ w0 f12112U;

    public /* synthetic */ t0(w0 w0Var, w0 w0Var2, int i5) {
        this.f12110S = i5;
        this.f12111T = w0Var;
        this.f12112U = w0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12110S) {
            case 0:
                w0 w0Var = this.f12111T;
                Objects.requireNonNull(w0Var.f12130f);
                w0Var.f12130f.g(this.f12112U);
                return;
            default:
                w0 w0Var2 = this.f12111T;
                w0 w0Var3 = this.f12112U;
                o0 o0Var = w0Var2.f12126b;
                synchronized (o0Var.f12062b) {
                    ((LinkedHashSet) o0Var.f12063c).remove(w0Var2);
                    ((LinkedHashSet) o0Var.f12064d).remove(w0Var2);
                }
                w0Var2.g(w0Var3);
                if (w0Var2.f12131g != null) {
                    Objects.requireNonNull(w0Var2.f12130f);
                    w0Var2.f12130f.c(w0Var3);
                    return;
                } else {
                    B5.a.h("SyncCaptureSessionBase", "[" + w0Var2 + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
                    return;
                }
        }
    }
}
