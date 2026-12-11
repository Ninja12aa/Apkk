package u;

import android.hardware.camera2.CameraCaptureSession;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final /* synthetic */ class u0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12115S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ w0 f12116T;

    public /* synthetic */ u0(w0 w0Var, int i5) {
        this.f12115S = i5;
        this.f12116T = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12115S) {
            case 0:
                w0 w0Var = this.f12116T;
                w0Var.g(w0Var);
                return;
            default:
                w0 w0Var2 = this.f12116T;
                w0Var2.l("Session call super.close()");
                v0.e.f(w0Var2.f12131g, "Need to call openCaptureSession before using this API.");
                o0 o0Var = w0Var2.f12126b;
                synchronized (o0Var.f12062b) {
                    ((LinkedHashSet) o0Var.f12064d).add(w0Var2);
                }
                ((CameraCaptureSession) ((n2.g) w0Var2.f12131g.f9994T).f11324T).close();
                w0Var2.f12128d.execute(new u0(w0Var2, 0));
                return;
        }
    }
}
