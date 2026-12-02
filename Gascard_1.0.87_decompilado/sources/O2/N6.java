package O2;

import W2.C0643b;
import W2.C0644c;
import W2.C0645d;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Parcel;
import android.os.RemoteException;
import b4.InterfaceC0735a;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import io.flutter.plugins.googlemaps.AbstractC1075g;
import io.flutter.plugins.googlemaps.C1064a0;
import io.flutter.plugins.googlemaps.C1068c0;
import io.flutter.plugins.googlemaps.C1070d0;
import io.flutter.plugins.googlemaps.C1072e0;
import io.flutter.plugins.googlemaps.C1074f0;
import io.flutter.plugins.googlemaps.C1076g0;
import io.flutter.plugins.googlemaps.C1078h0;
import io.flutter.plugins.googlemaps.C1080i0;
import io.flutter.plugins.googlemaps.C1084k0;
import io.flutter.plugins.googlemaps.C1093u;
import io.flutter.plugins.googlemaps.C1097y;
import io.flutter.plugins.googlemaps.InterfaceC1067c;
import io.flutter.plugins.googlemaps.InterfaceC1086m;
import io.flutter.plugins.googlemaps.InterfaceC1089p;
import io.flutter.plugins.googlemaps.InterfaceC1092t;
import io.flutter.plugins.googlemaps.InterfaceC1095w;
import io.sentry.protocol.SdkVersion;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p4.C1546a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class N6 {
    /* JADX WARN: Type inference failed for: r3v1, types: [io.flutter.plugins.googlemaps.L, java.lang.Object] */
    public static io.flutter.plugins.googlemaps.L a(CameraPosition cameraPosition) {
        Double valueOf = Double.valueOf(cameraPosition.f6960Q);
        C1084k0 o6 = o(cameraPosition.f6957H);
        Double valueOf2 = Double.valueOf(cameraPosition.f6959M);
        Double valueOf3 = Double.valueOf(cameraPosition.f6958L);
        ?? obj = new Object();
        obj.f8056a = valueOf;
        obj.f8057b = o6;
        obj.f8058c = valueOf2;
        obj.f8059d = valueOf3;
        return obj;
    }

    public static Q3.c b(io.flutter.plugins.googlemaps.N n6, float f2) {
        Point point;
        Object obj = n6.f8061a;
        if (obj instanceof io.flutter.plugins.googlemaps.O) {
            io.flutter.plugins.googlemaps.L l4 = ((io.flutter.plugins.googlemaps.O) obj).f8062a;
            CameraPosition cameraPosition = new CameraPosition(n(l4.f8057b), l4.f8059d.floatValue(), l4.f8058c.floatValue(), l4.f8056a.floatValue());
            try {
                V2.a a6 = I5.a();
                Parcel o6 = a6.o();
                M2.o.c(o6, cameraPosition);
                Parcel n7 = a6.n(o6, 7);
                F2.a r6 = F2.b.r(n7.readStrongBinder());
                n7.recycle();
                return new Q3.c(r6);
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.P) {
            LatLng n8 = n(((io.flutter.plugins.googlemaps.P) obj).f8063a);
            try {
                V2.a a7 = I5.a();
                Parcel o7 = a7.o();
                M2.o.c(o7, n8);
                Parcel n9 = a7.n(o7, 8);
                F2.a r7 = F2.b.r(n9.readStrongBinder());
                n9.recycle();
                return new Q3.c(r7);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.S) {
            io.flutter.plugins.googlemaps.S s6 = (io.flutter.plugins.googlemaps.S) obj;
            LatLng n10 = n(s6.f8066a);
            float floatValue = s6.f8067b.floatValue();
            try {
                V2.a a8 = I5.a();
                Parcel o8 = a8.o();
                M2.o.c(o8, n10);
                o8.writeFloat(floatValue);
                Parcel n11 = a8.n(o8, 9);
                F2.a r8 = F2.b.r(n11.readStrongBinder());
                n11.recycle();
                return new Q3.c(r8);
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.Q) {
            io.flutter.plugins.googlemaps.Q q6 = (io.flutter.plugins.googlemaps.Q) obj;
            io.flutter.plugins.googlemaps.l0 l0Var = q6.f8064a;
            LatLngBounds latLngBounds = new LatLngBounds(n(l0Var.f8209b), n(l0Var.f8208a));
            int doubleValue = (int) (q6.f8065b.doubleValue() * f2);
            try {
                V2.a a9 = I5.a();
                Parcel o9 = a9.o();
                M2.o.c(o9, latLngBounds);
                o9.writeInt(doubleValue);
                Parcel n12 = a9.n(o9, 10);
                F2.a r9 = F2.b.r(n12.readStrongBinder());
                n12.recycle();
                return new Q3.c(r9);
            } catch (RemoteException e8) {
                throw new RuntimeException(e8);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.T) {
            io.flutter.plugins.googlemaps.T t6 = (io.flutter.plugins.googlemaps.T) obj;
            float floatValue2 = t6.f8068a.floatValue() * f2;
            float floatValue3 = t6.f8069b.floatValue() * f2;
            try {
                V2.a a10 = I5.a();
                Parcel o10 = a10.o();
                o10.writeFloat(floatValue2);
                o10.writeFloat(floatValue3);
                Parcel n13 = a10.n(o10, 3);
                F2.a r10 = F2.b.r(n13.readStrongBinder());
                n13.recycle();
                return new Q3.c(r10);
            } catch (RemoteException e9) {
                throw new RuntimeException(e9);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.V) {
            io.flutter.plugins.googlemaps.V v6 = (io.flutter.plugins.googlemaps.V) obj;
            C1070d0 c1070d0 = v6.f8072b;
            if (c1070d0 == null) {
                point = null;
            } else {
                double d6 = f2;
                point = new Point((int) (c1070d0.f8104a.doubleValue() * d6), (int) (c1070d0.f8105b.doubleValue() * d6));
            }
            if (point != null) {
                float floatValue4 = v6.f8071a.floatValue();
                try {
                    V2.a a11 = I5.a();
                    int i6 = point.x;
                    int i7 = point.y;
                    Parcel o11 = a11.o();
                    o11.writeFloat(floatValue4);
                    o11.writeInt(i6);
                    o11.writeInt(i7);
                    Parcel n14 = a11.n(o11, 6);
                    F2.a r11 = F2.b.r(n14.readStrongBinder());
                    n14.recycle();
                    return new Q3.c(r11);
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            }
            float floatValue5 = v6.f8071a.floatValue();
            try {
                V2.a a12 = I5.a();
                Parcel o12 = a12.o();
                o12.writeFloat(floatValue5);
                Parcel n15 = a12.n(o12, 5);
                F2.a r12 = F2.b.r(n15.readStrongBinder());
                n15.recycle();
                return new Q3.c(r12);
            } catch (RemoteException e11) {
                throw new RuntimeException(e11);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.W) {
            float floatValue6 = ((io.flutter.plugins.googlemaps.W) obj).f8073a.floatValue();
            try {
                V2.a a13 = I5.a();
                Parcel o13 = a13.o();
                o13.writeFloat(floatValue6);
                Parcel n16 = a13.n(o13, 4);
                F2.a r13 = F2.b.r(n16.readStrongBinder());
                n16.recycle();
                return new Q3.c(r13);
            } catch (RemoteException e12) {
                throw new RuntimeException(e12);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.U) {
            if (((io.flutter.plugins.googlemaps.U) obj).f8070a.booleanValue()) {
                try {
                    V2.a a14 = I5.a();
                    Parcel n17 = a14.n(a14.o(), 2);
                    F2.a r14 = F2.b.r(n17.readStrongBinder());
                    n17.recycle();
                    return new Q3.c(r14);
                } catch (RemoteException e13) {
                    throw new RuntimeException(e13);
                }
            }
            try {
                V2.a a15 = I5.a();
                Parcel n18 = a15.n(a15.o(), 1);
                F2.a r15 = F2.b.r(n18.readStrongBinder());
                n18.recycle();
                return new Q3.c(r15);
            } catch (RemoteException e14) {
                throw new RuntimeException(e14);
            }
        }
        throw new IllegalArgumentException("PlatformCameraUpdate's cameraUpdate field must be one of the PlatformCameraUpdate... case classes.");
    }

    public static C0645d c(io.flutter.plugins.googlemaps.X x6, AssetManager assetManager, float f2) {
        int i6 = AbstractC1075g.f8134f[x6.f8074a.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 == 4) {
                        if (x6.f8076c != null) {
                            return new W2.g(q(x6.f8075b, assetManager, f2, new C1546a(10)), x6.f8076c.floatValue());
                        }
                        throw new IllegalArgumentException("A Custom Cap must specify a refWidth value.");
                    }
                    throw new IllegalArgumentException("Unrecognized PlatformCap type: " + x6.f8074a);
                }
                return new C0644c(2);
            }
            return new C0644c(1);
        }
        return new C0644c(0);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [io.flutter.plugins.googlemaps.a0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [W2.l, java.lang.Object] */
    public static C1064a0 d(String str, InterfaceC0735a interfaceC0735a) {
        int c6 = interfaceC0735a.c();
        String[] strArr = new String[c6];
        C1093u[] c1093uArr = (C1093u[]) interfaceC0735a.b().toArray(new C1093u[c6]);
        ?? obj = new Object();
        obj.f4861a = Double.POSITIVE_INFINITY;
        obj.f4862b = Double.NEGATIVE_INFINITY;
        obj.f4863c = Double.NaN;
        obj.f4864d = Double.NaN;
        for (int i6 = 0; i6 < c6; i6++) {
            C1093u c1093u = c1093uArr[i6];
            obj.b(c1093u.f8269a.f4867H);
            strArr[i6] = c1093u.f8271c;
        }
        C1084k0 o6 = o(interfaceC0735a.getPosition());
        io.flutter.plugins.googlemaps.l0 m6 = m(obj.a());
        List asList = Arrays.asList(strArr);
        ?? obj2 = new Object();
        if (str != null) {
            obj2.f8090a = str;
            obj2.f8091b = o6;
            obj2.f8092c = m6;
            if (asList != null) {
                obj2.f8093d = asList;
                return obj2;
            }
            throw new IllegalStateException("Nonnull field \"markerIds\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"clusterManagerId\" is null.");
    }

    public static String e(io.flutter.plugins.googlemaps.Z z3, InterfaceC1067c interfaceC1067c) {
        interfaceC1067c.b(z3.f8077a.booleanValue());
        interfaceC1067c.f(z3.f8078b.f8098a.intValue());
        interfaceC1067c.c(z3.f8079c.f8098a.intValue());
        interfaceC1067c.g((float) z3.f8081e.longValue());
        interfaceC1067c.a(z3.f8082f.floatValue());
        interfaceC1067c.n(n(z3.f8083g));
        interfaceC1067c.m(z3.f8084h.doubleValue());
        interfaceC1067c.setVisible(z3.f8080d.booleanValue());
        return z3.f8085i;
    }

    public static String f(C1074f0 c1074f0, InterfaceC1089p interfaceC1089p, AssetManager assetManager, float f2, C1546a c1546a) {
        interfaceC1089p.b(c1074f0.f8125h.floatValue());
        interfaceC1089p.a(c1074f0.j.floatValue());
        interfaceC1089p.setVisible(c1074f0.f8127k.booleanValue());
        C1070d0 c1070d0 = c1074f0.f8124g;
        if (c1070d0 != null) {
            interfaceC1089p.c(c1070d0.f8104a.floatValue(), c1074f0.f8124g.f8105b.floatValue());
        }
        interfaceC1089p.o(c1074f0.f8126i.floatValue());
        interfaceC1089p.g(c1074f0.f8128l.booleanValue());
        interfaceC1089p.m(q(c1074f0.f8119b, assetManager, f2, c1546a));
        C1084k0 c1084k0 = c1074f0.f8120c;
        if (c1084k0 != null) {
            Float f6 = null;
            if (c1074f0.f8122e != null) {
                LatLng n6 = n(c1084k0);
                Float valueOf = Float.valueOf(c1074f0.f8122e.floatValue());
                Double d6 = c1074f0.f8123f;
                if (d6 != null) {
                    f6 = Float.valueOf(d6.floatValue());
                }
                interfaceC1089p.h(n6, valueOf, f6);
            } else {
                throw new C1097y("Invalid GroundOverlay", "Width is required when using a ground overlay with a position.", null);
            }
        } else {
            io.flutter.plugins.googlemaps.l0 l0Var = c1074f0.f8121d;
            if (l0Var != null) {
                interfaceC1089p.l(new LatLngBounds(n(l0Var.f8209b), n(l0Var.f8208a)));
            }
        }
        return c1074f0.f8118a;
    }

    public static String g(C1076g0 c1076g0, InterfaceC1092t interfaceC1092t) {
        List<io.flutter.plugins.googlemaps.A0> list = c1076g0.f8136b;
        ArrayList arrayList = new ArrayList(list.size());
        for (io.flutter.plugins.googlemaps.A0 a02 : list) {
            arrayList.add(new g4.e(n(a02.f8009a), a02.f8010b.doubleValue()));
        }
        interfaceC1092t.f(arrayList);
        C1078h0 c1078h0 = c1076g0.f8137c;
        if (c1078h0 != null) {
            List list2 = c1078h0.f8157a;
            int[] iArr = new int[list2.size()];
            for (int i6 = 0; i6 < list2.size(); i6++) {
                iArr[i6] = ((C1068c0) list2.get(i6)).f8098a.intValue();
            }
            List list3 = c1078h0.f8158b;
            float[] fArr = new float[list3.size()];
            for (int i7 = 0; i7 < list3.size(); i7++) {
                fArr[i7] = ((Double) list3.get(i7)).floatValue();
            }
            interfaceC1092t.g(new M4.j(iArr, fArr, c1078h0.f8159c.intValue()));
        }
        Double d6 = c1076g0.f8140f;
        if (d6 != null) {
            interfaceC1092t.j(d6.doubleValue());
        }
        interfaceC1092t.m(c1076g0.f8138d.doubleValue());
        interfaceC1092t.e(c1076g0.f8139e.intValue());
        return c1076g0.f8135a;
    }

    public static void h(io.flutter.plugins.googlemaps.n0 n0Var, InterfaceC1086m interfaceC1086m) {
        Float valueOf;
        LatLngBounds latLngBounds;
        io.flutter.plugins.googlemaps.M m6 = n0Var.f8212b;
        Float f2 = null;
        if (m6 != null) {
            io.flutter.plugins.googlemaps.l0 l0Var = m6.f8060a;
            if (l0Var == null) {
                latLngBounds = null;
            } else {
                latLngBounds = new LatLngBounds(n(l0Var.f8209b), n(l0Var.f8208a));
            }
            interfaceC1086m.n(latLngBounds);
        }
        Boolean bool = n0Var.f8211a;
        if (bool != null) {
            interfaceC1086m.f(bool.booleanValue());
        }
        Boolean bool2 = n0Var.f8215e;
        if (bool2 != null) {
            interfaceC1086m.g(bool2.booleanValue());
        }
        io.flutter.plugins.googlemaps.o0 o0Var = n0Var.f8213c;
        if (o0Var != null) {
            int i6 = AbstractC1075g.f8130b[o0Var.ordinal()];
            int i7 = 1;
            if (i6 != 1) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 == 5) {
                            i7 = 4;
                        }
                    } else {
                        i7 = 3;
                    }
                } else {
                    i7 = 2;
                }
            } else {
                i7 = 0;
            }
            interfaceC1086m.a(i7);
        }
        io.flutter.plugins.googlemaps.B0 b02 = n0Var.f8214d;
        if (b02 != null) {
            Double d6 = b02.f8013a;
            if (d6 == null) {
                valueOf = null;
            } else {
                valueOf = Float.valueOf(d6.floatValue());
            }
            Double d7 = b02.f8014b;
            if (d7 != null) {
                f2 = Float.valueOf(d7.floatValue());
            }
            interfaceC1086m.u(valueOf, f2);
        }
        C1072e0 c1072e0 = n0Var.f8223n;
        if (c1072e0 != null) {
            interfaceC1086m.b(c1072e0.f8107a.floatValue(), c1072e0.f8109c.floatValue(), c1072e0.f8108b.floatValue(), c1072e0.f8110d.floatValue());
        }
        Boolean bool3 = n0Var.f8216f;
        if (bool3 != null) {
            interfaceC1086m.x(bool3.booleanValue());
        }
        Boolean bool4 = n0Var.f8217g;
        if (bool4 != null) {
            interfaceC1086m.k(bool4.booleanValue());
        }
        Boolean bool5 = n0Var.f8218h;
        if (bool5 != null) {
            interfaceC1086m.p(bool5.booleanValue());
        }
        Boolean bool6 = n0Var.f8219i;
        if (bool6 != null) {
            interfaceC1086m.i(bool6.booleanValue());
        }
        Boolean bool7 = n0Var.f8220k;
        if (bool7 != null) {
            interfaceC1086m.r(bool7.booleanValue());
        }
        Boolean bool8 = n0Var.f8227r;
        if (bool8 != null) {
            interfaceC1086m.l(bool8.booleanValue());
        }
        Boolean bool9 = n0Var.f8221l;
        if (bool9 != null) {
            interfaceC1086m.q(bool9.booleanValue());
        }
        Boolean bool10 = n0Var.j;
        if (bool10 != null) {
            interfaceC1086m.t(bool10.booleanValue());
        }
        Boolean bool11 = n0Var.f8222m;
        if (bool11 != null) {
            interfaceC1086m.e(bool11.booleanValue());
        }
        Boolean bool12 = n0Var.f8224o;
        if (bool12 != null) {
            interfaceC1086m.d(bool12.booleanValue());
        }
        Boolean bool13 = n0Var.f8225p;
        if (bool13 != null) {
            interfaceC1086m.v(bool13.booleanValue());
        }
        Boolean bool14 = n0Var.f8226q;
        if (bool14 != null) {
            interfaceC1086m.c(bool14.booleanValue());
        }
        String str = n0Var.f8229t;
        if (str != null) {
            interfaceC1086m.s(str);
        }
    }

    public static void i(io.flutter.plugins.googlemaps.q0 q0Var, InterfaceC1095w interfaceC1095w, AssetManager assetManager, float f2, C1546a c1546a) {
        interfaceC1095w.d(q0Var.f8249a.floatValue());
        interfaceC1095w.c(q0Var.f8250b.f8104a.floatValue(), q0Var.f8250b.f8105b.floatValue());
        interfaceC1095w.b(q0Var.f8251c.booleanValue());
        interfaceC1095w.e(q0Var.f8252d.booleanValue());
        interfaceC1095w.f(q0Var.f8253e.booleanValue());
        interfaceC1095w.j(q(q0Var.f8254f, assetManager, f2, c1546a));
        C1080i0 c1080i0 = q0Var.f8255g;
        String str = c1080i0.f8162a;
        if (str != null) {
            interfaceC1095w.k(str, c1080i0.f8163b);
        }
        C1070d0 c1070d0 = c1080i0.f8164c;
        interfaceC1095w.g(c1070d0.f8104a.floatValue(), c1070d0.f8105b.floatValue());
        interfaceC1095w.i(n(q0Var.f8256h));
        interfaceC1095w.h(q0Var.f8257i.floatValue());
        interfaceC1095w.setVisible(q0Var.j.booleanValue());
        interfaceC1095w.a(q0Var.f8258k.floatValue());
    }

    public static String j(io.flutter.plugins.googlemaps.u0 u0Var, io.flutter.plugins.googlemaps.E0 e02) {
        e02.b(u0Var.f8274b.booleanValue());
        e02.d(u0Var.f8276d.booleanValue());
        e02.setVisible(u0Var.f8279g.booleanValue());
        e02.f(u0Var.f8275c.f8098a.intValue());
        e02.c(u0Var.f8280h.f8098a.intValue());
        e02.g((float) u0Var.f8281i.longValue());
        e02.a((float) u0Var.j.longValue());
        e02.e(p(u0Var.f8277e));
        List list = u0Var.f8278f;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(p((List) it.next()));
        }
        e02.l(arrayList);
        return u0Var.f8273a;
    }

    public static String k(io.flutter.plugins.googlemaps.v0 v0Var, io.flutter.plugins.googlemaps.G0 g02, AssetManager assetManager, float f2) {
        int i6;
        g02.b(v0Var.f8286b.booleanValue());
        g02.o(v0Var.f8287c.f8098a.intValue());
        g02.p(c(v0Var.f8293i, assetManager, f2));
        g02.h(c(v0Var.f8292h, assetManager, f2));
        g02.d(v0Var.f8288d.booleanValue());
        int i7 = AbstractC1075g.f8132d[v0Var.f8289e.ordinal()];
        if (i7 != 2) {
            if (i7 != 3) {
                i6 = 0;
            } else {
                i6 = 2;
            }
        } else {
            i6 = 1;
        }
        g02.i(i6);
        g02.setVisible(v0Var.j.booleanValue());
        g02.j((float) v0Var.f8294k.longValue());
        g02.a((float) v0Var.f8295l.longValue());
        g02.e(p(v0Var.f8291g));
        List<io.flutter.plugins.googlemaps.r0> list = v0Var.f8290f;
        ArrayList arrayList = null;
        if (!list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (io.flutter.plugins.googlemaps.r0 r0Var : list) {
                int i8 = AbstractC1075g.f8133e[r0Var.f8263a.ordinal()];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 == 3) {
                            arrayList2.add(new W2.h(r0Var.f8264b.floatValue(), 1));
                        }
                    } else {
                        arrayList2.add(new W2.h(r0Var.f8264b.floatValue(), 0));
                    }
                } else {
                    arrayList2.add(new W2.p(1, null));
                }
            }
            arrayList = arrayList2;
        }
        g02.k(arrayList);
        return v0Var.f8285a;
    }

    public static String l(io.flutter.plugins.googlemaps.z0 z0Var, io.flutter.plugins.googlemaps.J0 j02) {
        j02.e(z0Var.f8317b.booleanValue());
        j02.b(z0Var.f8318c.floatValue());
        j02.a((float) z0Var.f8319d.longValue());
        j02.setVisible(z0Var.f8320e.booleanValue());
        return z0Var.f8316a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, io.flutter.plugins.googlemaps.l0] */
    public static io.flutter.plugins.googlemaps.l0 m(LatLngBounds latLngBounds) {
        C1084k0 o6 = o(latLngBounds.f6964L);
        C1084k0 o7 = o(latLngBounds.f6963H);
        ?? obj = new Object();
        obj.f8208a = o6;
        obj.f8209b = o7;
        return obj;
    }

    public static LatLng n(C1084k0 c1084k0) {
        return new LatLng(c1084k0.f8205a.doubleValue(), c1084k0.f8206b.doubleValue());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, io.flutter.plugins.googlemaps.k0] */
    public static C1084k0 o(LatLng latLng) {
        Double valueOf = Double.valueOf(latLng.f6961H);
        Double valueOf2 = Double.valueOf(latLng.f6962L);
        ?? obj = new Object();
        obj.f8205a = valueOf;
        obj.f8206b = valueOf2;
        return obj;
    }

    public static ArrayList p(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1084k0 c1084k0 = (C1084k0) it.next();
            arrayList.add(new LatLng(c1084k0.f8205a.doubleValue(), c1084k0.f8206b.doubleValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x020a, code lost:
    
        r10 = java.lang.Double.valueOf(r0.doubleValue() * r12).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x014e, code lost:
    
        r10 = java.lang.Double.valueOf(r3.doubleValue() * r12).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a6, code lost:
    
        if (r5 != null) goto L132;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0643b q(io.flutter.plugins.googlemaps.E e5, AssetManager assetManager, float f2, C1546a c1546a) {
        int height;
        int height2;
        C0643b b6;
        Object obj = e5.f8021a;
        if (obj instanceof io.flutter.plugins.googlemaps.K) {
            Double d6 = ((io.flutter.plugins.googlemaps.K) obj).f8049a;
            if (d6 == null) {
                try {
                    M2.r rVar = Q5.f2572a;
                    v2.v.h("IBitmapDescriptorFactory is not initialized", rVar);
                    M2.p pVar = (M2.p) rVar;
                    Parcel n6 = pVar.n(pVar.o(), 4);
                    F2.a r6 = F2.b.r(n6.readStrongBinder());
                    n6.recycle();
                    return new C0643b(r6);
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
            float floatValue = d6.floatValue();
            try {
                M2.r rVar2 = Q5.f2572a;
                v2.v.h("IBitmapDescriptorFactory is not initialized", rVar2);
                M2.p pVar2 = (M2.p) rVar2;
                Parcel o6 = pVar2.o();
                o6.writeFloat(floatValue);
                Parcel n7 = pVar2.n(o6, 5);
                F2.a r7 = F2.b.r(n7.readStrongBinder());
                n7.recycle();
                return new C0643b(r7);
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.F) {
            io.flutter.plugins.googlemaps.F f6 = (io.flutter.plugins.googlemaps.F) obj;
            String str = f6.f8022a;
            String str2 = f6.f8023b;
            if (str2 == null) {
                return Q5.a(((a5.d) C1567k.B().f12438L).b(str));
            }
            a5.d dVar = (a5.d) C1567k.B().f12438L;
            StringBuilder sb = new StringBuilder(SdkVersion.JsonKeys.PACKAGES);
            String str3 = File.separator;
            sb.append(str3);
            sb.append(str2);
            sb.append(str3);
            sb.append(str);
            return Q5.a(dVar.b(sb.toString()));
        }
        if (obj instanceof io.flutter.plugins.googlemaps.G) {
            return Q5.a(((a5.d) C1567k.B().f12438L).b(((io.flutter.plugins.googlemaps.G) obj).f8027a));
        }
        if (obj instanceof io.flutter.plugins.googlemaps.I) {
            try {
                byte[] bArr = ((io.flutter.plugins.googlemaps.I) obj).f8041a;
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                if (decodeByteArray != null) {
                    return Q5.b(decodeByteArray);
                }
                throw new IllegalArgumentException("Unable to decode bytes as a valid bitmap.");
            } catch (Exception e8) {
                throw new IllegalArgumentException("Unable to interpret bytes as a valid image.", e8);
            }
        }
        if (obj instanceof io.flutter.plugins.googlemaps.H) {
            io.flutter.plugins.googlemaps.H h6 = (io.flutter.plugins.googlemaps.H) obj;
            String str4 = h6.f8030a;
            String b7 = ((a5.d) C1567k.B().f12438L).b(str4);
            if (AbstractC1075g.f8129a[h6.f8031b.ordinal()] != 1) {
                c1546a.getClass();
                return Q5.a(b7);
            }
            Double d7 = h6.f8033d;
            Double d8 = h6.f8034e;
            InputStream inputStream = null;
            try {
                try {
                    InputStream open = assetManager.open(b7);
                    Bitmap decodeStream = BitmapFactory.decodeStream(open);
                    if (d7 == null && d8 == null) {
                        Bitmap r8 = r(decodeStream, f2 / h6.f8032c.floatValue());
                        c1546a.getClass();
                        b6 = Q5.b(r8);
                        if (open == null) {
                            return b6;
                        }
                        try {
                            open.close();
                            return b6;
                        } catch (IOException e9) {
                            e9.printStackTrace();
                            return b6;
                        }
                    }
                    int width = decodeStream.getWidth();
                    if (d8 != null) {
                        height2 = Double.valueOf(d8.doubleValue() * f2).intValue();
                    } else {
                        height2 = decodeStream.getHeight();
                    }
                    if (d7 != null && d8 == null) {
                        height2 = (int) (width * (decodeStream.getHeight() / decodeStream.getWidth()));
                    } else if (d8 != null && d7 == null) {
                        width = (int) (height2 * (decodeStream.getWidth() / decodeStream.getHeight()));
                    }
                    Bitmap s6 = s(decodeStream, width, height2);
                    c1546a.getClass();
                    b6 = Q5.b(s6);
                } catch (Exception e10) {
                    throw new IllegalArgumentException("'asset' cannot open asset: " + str4, e10);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                throw th;
            }
        } else {
            if (obj instanceof io.flutter.plugins.googlemaps.J) {
                io.flutter.plugins.googlemaps.J j = (io.flutter.plugins.googlemaps.J) obj;
                try {
                    byte[] bArr2 = j.f8044a;
                    Bitmap decodeByteArray2 = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                    if (decodeByteArray2 != null) {
                        if (AbstractC1075g.f8129a[j.f8045b.ordinal()] != 1) {
                            c1546a.getClass();
                            return Q5.b(decodeByteArray2);
                        }
                        Double d9 = j.f8047d;
                        Double d10 = j.f8048e;
                        if (d9 == null && d10 == null) {
                            Bitmap r9 = r(decodeByteArray2, f2 / j.f8046c.floatValue());
                            c1546a.getClass();
                            return Q5.b(r9);
                        }
                        int width2 = decodeByteArray2.getWidth();
                        if (d10 != null) {
                            height = Double.valueOf(d10.doubleValue() * f2).intValue();
                        } else {
                            height = decodeByteArray2.getHeight();
                        }
                        if (d9 != null && d10 == null) {
                            height = (int) (width2 * (decodeByteArray2.getHeight() / decodeByteArray2.getWidth()));
                        } else if (d10 != null && d9 == null) {
                            width2 = (int) (height * (decodeByteArray2.getWidth() / decodeByteArray2.getHeight()));
                        }
                        Bitmap s7 = s(decodeByteArray2, width2, height);
                        c1546a.getClass();
                        return Q5.b(s7);
                    }
                    throw new IllegalArgumentException("Unable to decode bytes as a valid bitmap.");
                } catch (Exception e12) {
                    throw new IllegalArgumentException("Unable to interpret bytes as a valid image.", e12);
                }
            }
            throw new IllegalArgumentException("PlatformBitmap did not contain a supported subtype.");
        }
    }

    public static Bitmap r(Bitmap bitmap, float f2) {
        if (Math.abs(f2 - 1.0f) > 0.001f && f2 > 0.0f) {
            return s(bitmap, (int) (bitmap.getWidth() * f2), (int) (bitmap.getHeight() * f2));
        }
        return bitmap;
    }

    public static Bitmap s(Bitmap bitmap, int i6, int i7) {
        if (i6 > 0 && i7 > 0) {
            if (bitmap.getWidth() != i6 || bitmap.getHeight() != i7) {
                return Bitmap.createScaledBitmap(bitmap, i6, i7, true);
            }
            return bitmap;
        }
        return bitmap;
    }
}
