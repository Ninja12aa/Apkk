package io.flutter.plugins.googlemaps;

import B.C0036y;
import O2.N6;
import O2.O6;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.libraries.barhopper.RecognitionOptions;
import g5.InterfaceC1008b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1098z implements InterfaceC1008b {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f8314H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1081j f8315L;

    public /* synthetic */ C1098z(C1081j c1081j, int i6) {
        this.f8314H = i6;
        this.f8315L = c1081j;
    }

    @Override // g5.InterfaceC1008b
    public final void K(Object obj, V0.a aVar) {
        io.sentry.internal.debugmeta.b bVar;
        C1094v c1094v;
        C1094v c1094v2;
        boolean d6;
        io.sentry.internal.debugmeta.b bVar2;
        A.j J6;
        A.j J7;
        A.j J8;
        int i6 = this.f8314H;
        boolean z3 = true;
        C1081j c1081j = this.f8315L;
        switch (i6) {
            case 0:
                A a6 = new A(new ArrayList(), aVar, 0);
                if (c1081j.f8176Y == null) {
                    c1081j.f8185i0 = a6;
                    return;
                } else {
                    a6.e();
                    return;
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                try {
                    arrayList.add(0, Boolean.valueOf(c1081j.T((String) ((ArrayList) obj).get(0))));
                } catch (Throwable th) {
                    arrayList = O6.b(th);
                }
                aVar.K(arrayList);
                return;
            case 2:
                ArrayList arrayList2 = new ArrayList();
                n0 n0Var = (n0) ((ArrayList) obj).get(0);
                try {
                    c1081j.getClass();
                    N6.h(n0Var, c1081j);
                    arrayList2.add(0, null);
                } catch (Throwable th2) {
                    arrayList2 = O6.b(th2);
                }
                aVar.K(arrayList2);
                return;
            case 3:
                ArrayList arrayList3 = new ArrayList();
                try {
                    arrayList3.add(0, Boolean.valueOf(c1081j.f8169E0));
                } catch (Throwable th3) {
                    arrayList3 = O6.b(th3);
                }
                aVar.K(arrayList3);
                return;
            case 4:
                ArrayList arrayList4 = new ArrayList();
                String str = (String) ((ArrayList) obj).get(0);
                try {
                    e3.m mVar = c1081j.f8194r0;
                    if (str == null) {
                        mVar.getClass();
                    } else {
                        I0 i02 = (I0) ((HashMap) mVar.f7337M).get(str);
                        if (i02 != null) {
                            W2.z zVar = i02.f8043H;
                            zVar.getClass();
                            try {
                                M2.j jVar = (M2.j) zVar.f4922a;
                                jVar.r(jVar.o(), 2);
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        }
                    }
                    arrayList4.add(0, null);
                } catch (Throwable th4) {
                    arrayList4 = O6.b(th4);
                }
                aVar.K(arrayList4);
                return;
            case 5:
                A a7 = new A(new ArrayList(), aVar, 1);
                io.sentry.internal.debugmeta.b bVar3 = c1081j.f8176Y;
                if (bVar3 == null) {
                    a7.b(new C1097y("GoogleMap uninitialized", "takeSnapshot", null));
                    return;
                }
                C0036y c0036y = new C0036y(27, a7);
                try {
                    V2.g gVar = (V2.g) bVar3.f9933L;
                    U2.i iVar = new U2.i(bVar3, c0036y);
                    Parcel o6 = gVar.o();
                    M2.o.d(o6, iVar);
                    o6.writeStrongBinder(null);
                    gVar.r(o6, 38);
                    return;
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = (ArrayList) obj;
                try {
                    c1081j.P((List) arrayList6.get(0), (List) arrayList6.get(1), (List) arrayList6.get(2));
                    arrayList5.add(0, null);
                } catch (Throwable th5) {
                    arrayList5 = O6.b(th5);
                }
                aVar.K(arrayList5);
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = (ArrayList) obj;
                try {
                    c1081j.S((List) arrayList8.get(0), (List) arrayList8.get(1), (List) arrayList8.get(2));
                    arrayList7.add(0, null);
                } catch (Throwable th6) {
                    arrayList7 = O6.b(th6);
                }
                aVar.K(arrayList7);
                return;
            case 8:
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = (ArrayList) obj;
                try {
                    c1081j.Q((List) arrayList10.get(0), (List) arrayList10.get(1));
                    arrayList9.add(0, null);
                } catch (Throwable th7) {
                    arrayList9 = O6.b(th7);
                }
                aVar.K(arrayList9);
                return;
            case 9:
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = (ArrayList) obj;
                try {
                    c1081j.U((List) arrayList12.get(0), (List) arrayList12.get(1), (List) arrayList12.get(2));
                    arrayList11.add(0, null);
                } catch (Throwable th8) {
                    arrayList11 = O6.b(th8);
                }
                aVar.K(arrayList11);
                return;
            case 10:
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = (ArrayList) obj;
                try {
                    c1081j.W((List) arrayList14.get(0), (List) arrayList14.get(1), (List) arrayList14.get(2));
                    arrayList13.add(0, null);
                } catch (Throwable th9) {
                    arrayList13 = O6.b(th9);
                }
                aVar.K(arrayList13);
                return;
            case 11:
                ArrayList arrayList15 = new ArrayList();
                try {
                    arrayList15.add(0, c1081j.G((C1084k0) ((ArrayList) obj).get(0)));
                } catch (Throwable th10) {
                    arrayList15 = O6.b(th10);
                }
                aVar.K(arrayList15);
                return;
            case 12:
                ArrayList arrayList16 = new ArrayList();
                ArrayList arrayList17 = (ArrayList) obj;
                try {
                    c1081j.X((List) arrayList17.get(0), (List) arrayList17.get(1), (List) arrayList17.get(2));
                    arrayList16.add(0, null);
                } catch (Throwable th11) {
                    arrayList16 = O6.b(th11);
                }
                aVar.K(arrayList16);
                return;
            case 13:
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = (ArrayList) obj;
                try {
                    c1081j.Y((List) arrayList19.get(0), (List) arrayList19.get(1), (List) arrayList19.get(2));
                    arrayList18.add(0, null);
                } catch (Throwable th12) {
                    arrayList18 = O6.b(th12);
                }
                aVar.K(arrayList18);
                return;
            case 14:
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = (ArrayList) obj;
                try {
                    c1081j.R((List) arrayList21.get(0), (List) arrayList21.get(1), (List) arrayList21.get(2));
                    arrayList20.add(0, null);
                } catch (Throwable th13) {
                    arrayList20 = O6.b(th13);
                }
                aVar.K(arrayList20);
                return;
            case 15:
                ArrayList arrayList22 = new ArrayList();
                try {
                    arrayList22.add(0, c1081j.F((t0) ((ArrayList) obj).get(0)));
                } catch (Throwable th14) {
                    arrayList22 = O6.b(th14);
                }
                aVar.K(arrayList22);
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                ArrayList arrayList23 = new ArrayList();
                try {
                    bVar = c1081j.f8176Y;
                } catch (Throwable th15) {
                    arrayList23 = O6.b(th15);
                }
                if (bVar != null) {
                    arrayList23.add(0, N6.m(bVar.I().h().f4824X));
                    aVar.K(arrayList23);
                    return;
                }
                throw new C1097y("GoogleMap uninitialized", "getVisibleRegion called prior to map initialization", null);
            case 17:
                ArrayList arrayList24 = new ArrayList();
                try {
                    c1081j.K((N) ((ArrayList) obj).get(0));
                    arrayList24.add(0, null);
                } catch (Throwable th16) {
                    arrayList24 = O6.b(th16);
                }
                aVar.K(arrayList24);
                return;
            case 18:
                ArrayList arrayList25 = new ArrayList();
                ArrayList arrayList26 = (ArrayList) obj;
                try {
                    c1081j.A((N) arrayList26.get(0), (Long) arrayList26.get(1));
                    arrayList25.add(0, null);
                } catch (Throwable th17) {
                    arrayList25 = O6.b(th17);
                }
                aVar.K(arrayList25);
                return;
            case 19:
                ArrayList arrayList27 = new ArrayList();
                try {
                } catch (Throwable th18) {
                    arrayList27 = O6.b(th18);
                }
                if (c1081j.f8176Y != null) {
                    arrayList27.add(0, Double.valueOf(r0.G().f6958L));
                    aVar.K(arrayList27);
                    return;
                }
                throw new C1097y("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
            case 20:
                ArrayList arrayList28 = new ArrayList();
                try {
                    c1094v = (C1094v) c1081j.f8188l0.f8297b.get((String) ((ArrayList) obj).get(0));
                } catch (Throwable th19) {
                    arrayList28 = O6.b(th19);
                }
                if (c1094v != null) {
                    W2.n nVar = (W2.n) c1094v.f8282a.get();
                    if (nVar != null) {
                        nVar.j();
                    }
                    arrayList28.add(0, null);
                    aVar.K(arrayList28);
                    return;
                }
                throw new C1097y("Invalid markerId", "showInfoWindow called with invalid markerId", null);
            case 21:
                ArrayList arrayList29 = new ArrayList();
                try {
                    c1081j.J((String) ((ArrayList) obj).get(0));
                    arrayList29.add(0, null);
                } catch (Throwable th20) {
                    arrayList29 = O6.b(th20);
                }
                aVar.K(arrayList29);
                return;
            case 22:
                ArrayList arrayList30 = new ArrayList();
                try {
                    c1094v2 = (C1094v) c1081j.f8188l0.f8297b.get((String) ((ArrayList) obj).get(0));
                } catch (Throwable th21) {
                    arrayList30 = O6.b(th21);
                }
                if (c1094v2 != null) {
                    W2.n nVar2 = (W2.n) c1094v2.f8282a.get();
                    if (nVar2 == null) {
                        d6 = false;
                    } else {
                        d6 = nVar2.d();
                    }
                    arrayList30.add(0, Boolean.valueOf(d6));
                    aVar.K(arrayList30);
                    return;
                }
                throw new C1097y("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
            case 23:
                ArrayList arrayList31 = new ArrayList();
                try {
                    bVar2 = c1081j.f8176Y;
                    Objects.requireNonNull(bVar2);
                } catch (Throwable th22) {
                    arrayList31 = O6.b(th22);
                }
                try {
                    V2.g gVar2 = (V2.g) bVar2.f9933L;
                    Parcel n6 = gVar2.n(gVar2.o(), 40);
                    int i7 = M2.o.f2110a;
                    if (n6.readInt() == 0) {
                        z3 = false;
                    }
                    n6.recycle();
                    arrayList31.add(0, Boolean.valueOf(z3));
                    aVar.K(arrayList31);
                    return;
                } catch (RemoteException e7) {
                    throw new RuntimeException(e7);
                }
            case 24:
                ArrayList arrayList32 = new ArrayList();
                try {
                    io.sentry.internal.debugmeta.b bVar4 = c1081j.f8176Y;
                    Objects.requireNonNull(bVar4);
                    J6 = bVar4.J();
                    J6.getClass();
                } catch (Throwable th23) {
                    arrayList32 = O6.b(th23);
                }
                try {
                    V2.c cVar = (V2.c) J6.f24L;
                    Parcel n7 = cVar.n(cVar.o(), 14);
                    int i8 = M2.o.f2110a;
                    if (n7.readInt() == 0) {
                        z3 = false;
                    }
                    n7.recycle();
                    arrayList32.add(0, Boolean.valueOf(z3));
                    aVar.K(arrayList32);
                    return;
                } catch (RemoteException e8) {
                    throw new RuntimeException(e8);
                }
            case 25:
                ArrayList arrayList33 = new ArrayList();
                try {
                    io.sentry.internal.debugmeta.b bVar5 = c1081j.f8176Y;
                    Objects.requireNonNull(bVar5);
                    J7 = bVar5.J();
                    J7.getClass();
                } catch (Throwable th24) {
                    arrayList33 = O6.b(th24);
                }
                try {
                    V2.c cVar2 = (V2.c) J7.f24L;
                    Parcel n8 = cVar2.n(cVar2.o(), 13);
                    int i9 = M2.o.f2110a;
                    if (n8.readInt() == 0) {
                        z3 = false;
                    }
                    n8.recycle();
                    arrayList33.add(0, Boolean.valueOf(z3));
                    aVar.K(arrayList33);
                    return;
                } catch (RemoteException e9) {
                    throw new RuntimeException(e9);
                }
            case 26:
                ArrayList arrayList34 = new ArrayList();
                try {
                    io.sentry.internal.debugmeta.b bVar6 = c1081j.f8176Y;
                    Objects.requireNonNull(bVar6);
                    J8 = bVar6.J();
                    J8.getClass();
                } catch (Throwable th25) {
                    arrayList34 = O6.b(th25);
                }
                try {
                    V2.c cVar3 = (V2.c) J8.f24L;
                    Parcel n9 = cVar3.n(cVar3.o(), 10);
                    int i10 = M2.o.f2110a;
                    if (n9.readInt() == 0) {
                        z3 = false;
                    }
                    n9.recycle();
                    arrayList34.add(0, Boolean.valueOf(z3));
                    aVar.K(arrayList34);
                    return;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            case 27:
                ArrayList arrayList35 = new ArrayList();
                try {
                    arrayList35.add(0, c1081j.f8174Q.f6948d0);
                } catch (Throwable th26) {
                    arrayList35 = O6.b(th26);
                }
                aVar.K(arrayList35);
                return;
            case 28:
                ArrayList arrayList36 = new ArrayList();
                try {
                    io.sentry.internal.debugmeta.b bVar7 = c1081j.f8176Y;
                    Objects.requireNonNull(bVar7);
                    A.j J9 = bVar7.J();
                    J9.getClass();
                    try {
                        V2.c cVar4 = (V2.c) J9.f24L;
                        Parcel n10 = cVar4.n(cVar4.o(), 19);
                        int i11 = M2.o.f2110a;
                        if (n10.readInt() == 0) {
                            z3 = false;
                        }
                        n10.recycle();
                        arrayList36.add(0, Boolean.valueOf(z3));
                    } catch (RemoteException e11) {
                        throw new RuntimeException(e11);
                    }
                } catch (Throwable th27) {
                    arrayList36 = O6.b(th27);
                }
                aVar.K(arrayList36);
                return;
            default:
                ArrayList arrayList37 = new ArrayList();
                try {
                    io.sentry.internal.debugmeta.b bVar8 = c1081j.f8176Y;
                    Objects.requireNonNull(bVar8);
                    A.j J10 = bVar8.J();
                    J10.getClass();
                    try {
                        V2.c cVar5 = (V2.c) J10.f24L;
                        Parcel n11 = cVar5.n(cVar5.o(), 11);
                        int i12 = M2.o.f2110a;
                        if (n11.readInt() == 0) {
                            z3 = false;
                        }
                        n11.recycle();
                        arrayList37.add(0, Boolean.valueOf(z3));
                    } catch (RemoteException e12) {
                        throw new RuntimeException(e12);
                    }
                } catch (Throwable th28) {
                    arrayList37 = O6.b(th28);
                }
                aVar.K(arrayList37);
                return;
        }
    }
}
