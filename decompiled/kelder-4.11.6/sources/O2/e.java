package O2;

import B.B0;
import android.os.RemoteException;
import c0.C0714c;
import d3.h;
import e3.x;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2812a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0714c f2813b;

    public e(C0714c c0714c, int i5) {
        this.f2812a = i5;
        switch (i5) {
            case 1:
                Objects.requireNonNull(c0714c);
                this.f2813b = c0714c;
                break;
            default:
                Objects.requireNonNull(c0714c);
                this.f2813b = c0714c;
                break;
        }
    }

    @Override // O2.f
    public final int a() {
        switch (this.f2812a) {
            case 0:
                return 4;
            default:
                return 5;
        }
    }

    @Override // O2.f
    public final void b() {
        switch (this.f2812a) {
            case 0:
                B0 b02 = (B0) this.f2813b.f6411a;
                b02.getClass();
                try {
                    h hVar = (h) b02.f64U;
                    hVar.M(hVar.K(), 12);
                    return;
                } catch (RemoteException e6) {
                    throw new x(e6);
                }
            default:
                B0 b03 = (B0) this.f2813b.f6411a;
                b03.getClass();
                try {
                    h hVar2 = (h) b03.f64U;
                    hVar2.M(hVar2.K(), 3);
                    return;
                } catch (RemoteException e7) {
                    throw new x(e7);
                }
        }
    }
}
