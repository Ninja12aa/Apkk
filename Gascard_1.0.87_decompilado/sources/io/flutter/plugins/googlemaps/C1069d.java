package io.flutter.plugins.googlemaps;

import O2.N6;
import W2.C0646e;
import W2.C0647f;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1069d {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8099a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8100b;

    /* renamed from: c, reason: collision with root package name */
    public final V0.a f8101c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8102d;

    /* renamed from: e, reason: collision with root package name */
    public io.sentry.internal.debugmeta.b f8103e;

    public C1069d(V0.a aVar, float f2, int i6) {
        switch (i6) {
            case 1:
                this.f8099a = new HashMap();
                this.f8100b = new HashMap();
                this.f8101c = aVar;
                this.f8102d = f2;
                return;
            default:
                this.f8099a = new HashMap();
                this.f8100b = new HashMap();
                this.f8101c = aVar;
                this.f8102d = f2;
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [M2.u] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void a(List list) {
        ?? aVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Z z3 = (Z) it.next();
            float f2 = this.f8102d;
            C1063a c1063a = new C1063a(f2, 0);
            String e5 = N6.e(z3, c1063a);
            C0647f c0647f = (C0647f) c1063a.f8089d;
            boolean z4 = c1063a.f8088c;
            io.sentry.internal.debugmeta.b bVar = this.f8103e;
            bVar.getClass();
            try {
                V2.g gVar = (V2.g) bVar.f9933L;
                Parcel o6 = gVar.o();
                M2.o.c(o6, c0647f);
                Parcel n6 = gVar.n(o6, 35);
                IBinder readStrongBinder = n6.readStrongBinder();
                int i6 = M2.t.f2112f;
                if (readStrongBinder == null) {
                    aVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                    if (queryLocalInterface instanceof M2.u) {
                        aVar = (M2.u) queryLocalInterface;
                    } else {
                        aVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", 4);
                    }
                }
                n6.recycle();
                C0646e c0646e = new C0646e(aVar);
                this.f8099a.put(e5, new C1065b(c0646e, z4, f2));
                this.f8100b.put(c0646e.a(), e5);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [M2.f] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void b(List list) {
        ?? aVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            float f2 = this.f8102d;
            C1063a c1063a = new C1063a(f2, 1);
            String j = N6.j(u0Var, c1063a);
            W2.r rVar = (W2.r) c1063a.f8089d;
            boolean z3 = c1063a.f8088c;
            io.sentry.internal.debugmeta.b bVar = this.f8103e;
            bVar.getClass();
            try {
                v2.v.h("PolygonOptions must not be null", rVar);
                V2.g gVar = (V2.g) bVar.f9933L;
                Parcel o6 = gVar.o();
                M2.o.c(o6, rVar);
                Parcel n6 = gVar.n(o6, 10);
                IBinder readStrongBinder = n6.readStrongBinder();
                int i6 = M2.e.f2107f;
                if (readStrongBinder == null) {
                    aVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
                    if (queryLocalInterface instanceof M2.f) {
                        aVar = (M2.f) queryLocalInterface;
                    } else {
                        aVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolygonDelegate", 4);
                    }
                }
                n6.recycle();
                W2.q qVar = new W2.q(aVar);
                this.f8099a.put(j, new D0(qVar, z3, f2));
                this.f8100b.put(qVar.a(), j);
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
    }
}
