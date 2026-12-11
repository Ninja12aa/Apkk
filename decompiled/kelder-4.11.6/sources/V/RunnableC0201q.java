package V;

import U2.C0184d;
import a0.AbstractC0599a;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import c0.C0736y;
import u.AbstractC1781v;

/* renamed from: V.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0201q implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3394S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0736y f3395T;

    public /* synthetic */ RunnableC0201q(C0736y c0736y, int i5) {
        this.f3394S = i5;
        this.f3395T = c0736y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3394S) {
            case 0:
                C0736y c0736y = this.f3395T;
                B5.a.b("Recorder", "The source didn't become non-streaming before timeout. Waited 1000ms");
                if (AbstractC0599a.f5117a.c(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class) != null) {
                    E.q(c0736y);
                    return;
                }
                return;
            case 1:
                C0736y c0736y2 = this.f3395T;
                if (c0736y2.f6515v) {
                    B5.a.h(c0736y2.f6495a, "The data didn't reach the expected timestamp before timeout, stop the codec.");
                    c0736y2.f6516w = null;
                    c0736y2.j();
                    c0736y2.f6515v = false;
                    return;
                }
                return;
            case 2:
                C0736y c0736y3 = this.f3395T;
                c0736y3.f6491A = true;
                if (c0736y3.f6519z) {
                    c0736y3.f6499e.stop();
                    c0736y3.h();
                    return;
                }
                return;
            case 3:
                C0736y c0736y4 = this.f3395T;
                H.l.a(c0736y4.a(), new C0184d(15, c0736y4), c0736y4.f6502h);
                return;
            case 4:
                C0736y c0736y5 = this.f3395T;
                c0736y5.f6502h.execute(new RunnableC0201q(c0736y5, 1));
                return;
            case 5:
                C0736y c0736y6 = this.f3395T;
                int j = AbstractC1781v.j(c0736y6.f6494D);
                if (j == 1) {
                    c0736y6.g();
                    return;
                } else {
                    if (j == 6 || j == 8) {
                        throw new IllegalStateException("Encoder is released");
                    }
                    return;
                }
            default:
                C0736y c0736y7 = this.f3395T;
                switch (AbstractC1781v.j(c0736y7.f6494D)) {
                    case 0:
                    case 1:
                    case 2:
                    case 7:
                        c0736y7.f();
                        return;
                    case 3:
                    case 4:
                    case 5:
                        c0736y7.i(7);
                        return;
                    case 6:
                    case 8:
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(android.support.v4.media.session.a.B(c0736y7.f6494D)));
                }
        }
    }
}
