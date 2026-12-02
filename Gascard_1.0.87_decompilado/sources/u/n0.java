package u;

import android.hardware.camera2.CameraCaptureSession;
import java.util.LinkedHashSet;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13331H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ o0 f13332L;

    public /* synthetic */ n0(o0 o0Var, int i6) {
        this.f13331H = i6;
        this.f13332L = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13331H) {
            case 0:
                o0 o0Var = this.f13332L;
                o0Var.g(o0Var);
                return;
            default:
                o0 o0Var2 = this.f13332L;
                o0Var2.k("Session call super.close()");
                AbstractC1394c.e("Need to call openCaptureSession before using this API.", o0Var2.f13346g);
                f0 f0Var = o0Var2.f13341b;
                synchronized (f0Var.f13240L) {
                    ((LinkedHashSet) f0Var.f13242Q).add(o0Var2);
                }
                ((CameraCaptureSession) ((io.sentry.util.q) o0Var2.f13346g.f7823L).f10417L).close();
                o0Var2.f13343d.execute(new n0(o0Var2, 0));
                return;
        }
    }
}
