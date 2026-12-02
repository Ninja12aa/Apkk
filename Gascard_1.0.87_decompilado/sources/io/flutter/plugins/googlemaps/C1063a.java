package io.flutter.plugins.googlemaps;

import W2.C0645d;
import W2.C0647f;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1063a implements InterfaceC1067c, E0, G0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8086a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8087b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8088c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC1868a f8089d;

    /* JADX WARN: Type inference failed for: r5v3, types: [w2.a, java.lang.Object, W2.f] */
    public C1063a(float f2, int i6) {
        this.f8086a = i6;
        switch (i6) {
            case 1:
                this.f8089d = new W2.r();
                this.f8087b = f2;
                return;
            case 2:
                this.f8089d = new W2.t();
                this.f8087b = f2;
                return;
            default:
                ?? obj = new Object();
                obj.f4835H = null;
                obj.f4836L = 0.0d;
                obj.f4837M = 10.0f;
                obj.f4838Q = -16777216;
                obj.f4839X = 0;
                obj.f4840Y = 0.0f;
                obj.f4841Z = true;
                obj.f4842a0 = false;
                obj.f4843b0 = null;
                this.f8089d = obj;
                this.f8087b = f2;
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void a(float f2) {
        switch (this.f8086a) {
            case 0:
                ((C0647f) this.f8089d).f4840Y = f2;
                return;
            case 1:
                ((W2.r) this.f8089d).f4892Y = f2;
                return;
            default:
                ((W2.t) this.f8089d).f4902Q = f2;
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void b(boolean z3) {
        switch (this.f8086a) {
            case 0:
                this.f8088c = z3;
                ((C0647f) this.f8089d).f4842a0 = z3;
                return;
            case 1:
                this.f8088c = z3;
                ((W2.r) this.f8089d).f4895b0 = z3;
                return;
            default:
                this.f8088c = z3;
                ((W2.t) this.f8089d).f4905Z = z3;
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public void c(int i6) {
        switch (this.f8086a) {
            case 0:
                ((C0647f) this.f8089d).f4838Q = i6;
                return;
            default:
                ((W2.r) this.f8089d).f4890Q = i6;
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public void d(boolean z3) {
        switch (this.f8086a) {
            case 1:
                ((W2.r) this.f8089d).f4894a0 = z3;
                return;
            default:
                ((W2.t) this.f8089d).f4904Y = z3;
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public void e(ArrayList arrayList) {
        switch (this.f8086a) {
            case 1:
                W2.r rVar = (W2.r) this.f8089d;
                rVar.getClass();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    rVar.f4887H.add((LatLng) it.next());
                }
                return;
            default:
                W2.t tVar = (W2.t) this.f8089d;
                tVar.getClass();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    tVar.f4899H.add((LatLng) it2.next());
                }
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public void f(int i6) {
        switch (this.f8086a) {
            case 0:
                ((C0647f) this.f8089d).f4839X = i6;
                return;
            default:
                ((W2.r) this.f8089d).f4891X = i6;
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public void g(float f2) {
        switch (this.f8086a) {
            case 0:
                ((C0647f) this.f8089d).f4837M = f2 * this.f8087b;
                return;
            default:
                ((W2.r) this.f8089d).f4889M = f2 * this.f8087b;
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public void h(C0645d c0645d) {
        W2.t tVar = (W2.t) this.f8089d;
        tVar.getClass();
        tVar.f4906a0 = c0645d;
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public void i(int i6) {
        ((W2.t) this.f8089d).f4908c0 = i6;
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public void j(float f2) {
        ((W2.t) this.f8089d).f4900L = f2 * this.f8087b;
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public void k(ArrayList arrayList) {
        ((W2.t) this.f8089d).f4909d0 = arrayList;
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public void l(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            W2.r rVar = (W2.r) this.f8089d;
            rVar.getClass();
            v2.v.h("points must not be null.", list);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add((LatLng) it2.next());
            }
            rVar.f4888L.add(arrayList2);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c
    public void m(double d6) {
        ((C0647f) this.f8089d).f4836L = d6;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c
    public void n(LatLng latLng) {
        ((C0647f) this.f8089d).f4835H = latLng;
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public void o(int i6) {
        ((W2.t) this.f8089d).f4901M = i6;
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public void p(C0645d c0645d) {
        W2.t tVar = (W2.t) this.f8089d;
        tVar.getClass();
        tVar.f4907b0 = c0645d;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void setVisible(boolean z3) {
        switch (this.f8086a) {
            case 0:
                ((C0647f) this.f8089d).f4841Z = z3;
                return;
            case 1:
                ((W2.r) this.f8089d).f4893Z = z3;
                return;
            default:
                ((W2.t) this.f8089d).f4903X = z3;
                return;
        }
    }
}
