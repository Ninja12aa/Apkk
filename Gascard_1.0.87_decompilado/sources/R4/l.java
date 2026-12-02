package R4;

import B.G;
import B.M;
import B.P;
import H.C0070d0;
import H.C0090n0;
import H.C0099s0;
import H.InterfaceC0076g0;
import android.hardware.display.DisplayManager;
import android.util.Size;
import io.flutter.embedding.engine.FlutterJNI;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements DisplayManager.DisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3945a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3946b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3947c;

    public l(G g6, DisplayManager displayManager) {
        this.f3947c = g6;
        this.f3946b = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i6) {
        int i7 = this.f3945a;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i6) {
        switch (this.f3945a) {
            case 0:
                S.c cVar = new S.c((Size) this.f3946b);
                M m6 = (M) this.f3947c;
                S.b bVar = new S.b(S.a.f4043a, cVar);
                C0090n0 c0090n0 = m6.f159b;
                c0090n0.r(InterfaceC0076g0.f1323r, bVar);
                C0070d0 c0070d0 = new C0070d0(C0099s0.c(c0090n0));
                InterfaceC0076g0.n(c0070d0);
                new P(c0070d0);
                return;
            default:
                if (i6 == 0) {
                    float refreshRate = ((DisplayManager) this.f3946b).getDisplay(0).getRefreshRate();
                    G g6 = (G) this.f3947c;
                    g6.f122a = (long) (1.0E9d / refreshRate);
                    ((FlutterJNI) g6.f123b).setRefreshRateFPS(refreshRate);
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i6) {
        int i7 = this.f3945a;
    }

    public l(Size size, M m6) {
        this.f3946b = size;
        this.f3947c = m6;
    }

    private final void a(int i6) {
    }

    private final void b(int i6) {
    }

    private final void c(int i6) {
    }

    private final void d(int i6) {
    }
}
