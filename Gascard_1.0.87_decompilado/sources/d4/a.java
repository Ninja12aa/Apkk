package d4;

import O2.N6;
import O3.y;
import W2.n;
import b4.InterfaceC0735a;
import io.flutter.plugins.googlemaps.C1064a0;
import io.flutter.plugins.googlemaps.C1073f;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.plugins.googlemaps.C1093u;
import io.flutter.plugins.googlemaps.D;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements U2.d, U2.b, U2.c {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7133H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ i f7134L;

    public /* synthetic */ a(i iVar, int i6) {
        this.f7133H = i6;
        this.f7134L = iVar;
    }

    @Override // U2.c
    public void a(n nVar) {
        this.f7134L.getClass();
    }

    @Override // U2.b
    public void m(n nVar) {
        this.f7134L.getClass();
    }

    @Override // U2.d
    public boolean y(n nVar) {
        switch (this.f7133H) {
            case 0:
                i iVar = this.f7134L;
                C1081j c1081j = iVar.f7185q;
                if (c1081j != null) {
                    if (c1081j.f8188l0.b(((C1093u) iVar.j.f7147b.get(nVar)).f8271c)) {
                        return true;
                    }
                }
                return false;
            default:
                i iVar2 = this.f7134L;
                C1073f c1073f = iVar2.f7184p;
                if (c1073f != null) {
                    InterfaceC0735a interfaceC0735a = (InterfaceC0735a) iVar2.f7181m.f7147b.get(nVar);
                    if (interfaceC0735a.c() > 0) {
                        String str = ((C1093u[]) interfaceC0735a.b().toArray(new C1093u[0]))[0].f8270b;
                        V0.a aVar = c1073f.f8113M;
                        C1064a0 d6 = N6.d(str, interfaceC0735a);
                        F3.f fVar = new F3.f(11);
                        String str2 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onClusterTap" + ((String) aVar.f4559M);
                        new y(aVar.f4558L, str2, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(d6)), new O3.n(fVar, str2, 7));
                    }
                }
                return false;
        }
    }
}
