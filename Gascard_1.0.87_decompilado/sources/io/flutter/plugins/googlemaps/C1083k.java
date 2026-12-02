package io.flutter.plugins.googlemaps;

import O2.N6;
import O2.O6;
import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import g5.InterfaceC1008b;
import g5.InterfaceC1012f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1083k {

    /* renamed from: a, reason: collision with root package name */
    public final D f8202a = D.f8017d;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1012f f8203b;

    /* renamed from: c, reason: collision with root package name */
    public final A2.f f8204c;

    /* JADX WARN: Type inference failed for: r7v1, types: [R4.s, java.lang.Object] */
    public C1083k(InterfaceC1012f interfaceC1012f, Context context, A2.f fVar) {
        this.f8203b = interfaceC1012f;
        this.f8204c = fVar;
        final ?? obj = new Object();
        obj.f3989a = false;
        obj.f3990b = context;
        D d6 = D.f8017d;
        Object obj2 = null;
        final int i6 = 0;
        new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.google_maps_flutter_android.MapsInitializerApi.initializeWithPreferredRenderer", (Object) d6, obj2).J(new InterfaceC1008b() { // from class: io.flutter.plugins.googlemaps.B
            @Override // g5.InterfaceC1008b
            public final void K(Object obj3, V0.a aVar) {
                switch (i6) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        w0 w0Var = (w0) ((ArrayList) obj3).get(0);
                        A a6 = new A(arrayList, aVar, 2);
                        R4.s sVar = obj;
                        U2.g gVar = null;
                        if (!sVar.f3989a && R4.s.f3988c == null) {
                            R4.s.f3988c = a6;
                            if (w0Var != null) {
                                int i7 = AbstractC1075g.f8131c[w0Var.ordinal()];
                                if (i7 != 1) {
                                    if (i7 == 2) {
                                        gVar = U2.g.LEGACY;
                                    }
                                } else {
                                    gVar = U2.g.LATEST;
                                }
                            }
                            U2.h.a((Context) sVar.f3990b, gVar, sVar);
                            return;
                        }
                        a6.b(new C1097y("Renderer already initialized", "Renderer initialization called multiple times", null));
                        return;
                    default:
                        R4.s sVar2 = obj;
                        ArrayList arrayList2 = new ArrayList();
                        try {
                            sVar2.g();
                            arrayList2.add(0, null);
                        } catch (Throwable th) {
                            arrayList2 = O6.b(th);
                        }
                        aVar.K(arrayList2);
                        return;
                }
            }
        });
        O3.y yVar = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.google_maps_flutter_android.MapsInitializerApi.warmup", (Object) d6, obj2);
        final int i7 = 1;
        yVar.J(new InterfaceC1008b() { // from class: io.flutter.plugins.googlemaps.B
            @Override // g5.InterfaceC1008b
            public final void K(Object obj3, V0.a aVar) {
                switch (i7) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        w0 w0Var = (w0) ((ArrayList) obj3).get(0);
                        A a6 = new A(arrayList, aVar, 2);
                        R4.s sVar = obj;
                        U2.g gVar = null;
                        if (!sVar.f3989a && R4.s.f3988c == null) {
                            R4.s.f3988c = a6;
                            if (w0Var != null) {
                                int i72 = AbstractC1075g.f8131c[w0Var.ordinal()];
                                if (i72 != 1) {
                                    if (i72 == 2) {
                                        gVar = U2.g.LEGACY;
                                    }
                                } else {
                                    gVar = U2.g.LATEST;
                                }
                            }
                            U2.h.a((Context) sVar.f3990b, gVar, sVar);
                            return;
                        }
                        a6.b(new C1097y("Renderer already initialized", "Renderer initialization called multiple times", null));
                        return;
                    default:
                        R4.s sVar2 = obj;
                        ArrayList arrayList2 = new ArrayList();
                        try {
                            sVar2.g();
                            arrayList2.add(0, null);
                        } catch (Throwable th) {
                            arrayList2 = O6.b(th);
                        }
                        aVar.K(arrayList2);
                        return;
                }
            }
        });
    }

    public final C1081j a(Context context, int i6, Object obj) {
        p0 p0Var = (p0) obj;
        Objects.requireNonNull(p0Var);
        C1077h c1077h = new C1077h();
        n0 n0Var = p0Var.f8234b;
        N6.h(n0Var, c1077h);
        L l4 = p0Var.f8233a;
        CameraPosition cameraPosition = new CameraPosition(N6.n(l4.f8057b), l4.f8059d.floatValue(), l4.f8058c.floatValue(), l4.f8056a.floatValue());
        GoogleMapOptions googleMapOptions = c1077h.f8141H;
        googleMapOptions.f6941Q = cameraPosition;
        c1077h.f8149b0 = p0Var.f8241i;
        c1077h.f8148a0 = p0Var.f8236d;
        c1077h.f8150c0 = p0Var.f8237e;
        c1077h.f8151d0 = p0Var.f8238f;
        c1077h.f8152e0 = p0Var.f8235c;
        c1077h.f8153f0 = p0Var.f8239g;
        c1077h.f8154g0 = p0Var.f8240h;
        c1077h.h0 = p0Var.j;
        String str = n0Var.f8228s;
        if (str != null) {
            googleMapOptions.f6955l0 = str;
        }
        C1081j c1081j = new C1081j(i6, context, this.f8203b, this.f8204c, googleMapOptions);
        ((C1087n) c1081j.f8187k0.f35L).f8210H.a(c1081j);
        U2.f fVar = c1081j.f8175X;
        fVar.getClass();
        if (Looper.getMainLooper() == Looper.myLooper()) {
            L4.a aVar = fVar.f4425H;
            C1567k c1567k = (C1567k) aVar.f1918b;
            if (c1567k != null) {
                c1567k.r(c1081j);
            } else {
                ((ArrayList) aVar.f1925i).add(c1081j);
            }
            c1081j.q(c1077h.f8143M);
            c1081j.e(c1077h.f8144Q);
            c1081j.f8181d0 = c1077h.f8145X;
            c1081j.v(c1077h.f8146Y);
            c1081j.f8183f0 = c1077h.f8147Z;
            c1081j.f8177Z = c1077h.f8142L;
            List list = c1077h.f8149b0;
            c1081j.f8198w0 = list;
            if (c1081j.f8176Y != null && list != null) {
                c1081j.f8189m0.a(list);
            }
            List list2 = c1077h.f8148a0;
            c1081j.f8197v0 = list2;
            if (c1081j.f8176Y != null && list2 != null) {
                C1096x c1096x = c1081j.f8188l0;
                c1096x.getClass();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    c1096x.a((q0) it.next());
                }
            }
            List list3 = c1077h.f8150c0;
            c1081j.f8199x0 = list3;
            if (c1081j.f8176Y != null && list3 != null) {
                c1081j.f8190n0.b(list3);
            }
            List list4 = c1077h.f8151d0;
            c1081j.f8200y0 = list4;
            if (c1081j.f8176Y != null && list4 != null) {
                c1081j.f8191o0.a(list4);
            }
            List list5 = c1077h.f8152e0;
            c1081j.f8201z0 = list5;
            if (c1081j.f8176Y != null && list5 != null) {
                c1081j.f8192p0.a(list5);
            }
            List list6 = c1077h.f8153f0;
            c1081j.f8165A0 = list6;
            if (c1081j.f8176Y != null && list6 != null) {
                c1081j.f8193q0.b(list6);
            }
            Rect rect = c1077h.f8155i0;
            c1081j.b(rect.top, rect.left, rect.bottom, rect.right);
            List list7 = c1077h.f8154g0;
            c1081j.f8166B0 = list7;
            if (c1081j.f8176Y != null && list7 != null) {
                c1081j.f8194r0.u(list7);
            }
            List list8 = c1077h.h0;
            c1081j.f8167C0 = list8;
            if (c1081j.f8176Y != null && list8 != null) {
                c1081j.f8195s0.a(list8);
            }
            c1081j.s(c1077h.f8156j0);
            return c1081j;
        }
        throw new IllegalStateException("getMapAsync() must be called on the main thread");
    }
}
