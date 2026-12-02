package u;

import java.util.LinkedHashSet;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13312H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ o0 f13313L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ o0 f13314M;

    public /* synthetic */ l0(o0 o0Var, o0 o0Var2, int i6) {
        this.f13312H = i6;
        this.f13313L = o0Var;
        this.f13314M = o0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13312H) {
            case 0:
                o0 o0Var = this.f13313L;
                o0 o0Var2 = this.f13314M;
                f0 f0Var = o0Var.f13341b;
                synchronized (f0Var.f13240L) {
                    ((LinkedHashSet) f0Var.f13241M).remove(o0Var);
                    ((LinkedHashSet) f0Var.f13242Q).remove(o0Var);
                }
                o0Var.g(o0Var2);
                if (o0Var.f13346g != null) {
                    Objects.requireNonNull(o0Var.f13345f);
                    o0Var.f13345f.c(o0Var2);
                    return;
                } else {
                    E1.x.m("SyncCaptureSessionBase", "[" + o0Var + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
                    return;
                }
            default:
                o0 o0Var3 = this.f13313L;
                o0 o0Var4 = this.f13314M;
                Objects.requireNonNull(o0Var3.f13345f);
                o0Var3.f13345f.g(o0Var4);
                return;
        }
    }
}
