package O2;

import M1.C0153z;
import android.graphics.Point;
import android.graphics.Rect;
import io.sentry.SentryReplayEvent;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import s4.C1669a;
import s4.C1670b;
import s4.C1671c;
import s4.C1672d;
import s5.C1678f;
import t4.InterfaceC1721a;
import t5.AbstractC1731j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class A5 {
    public static final Map a(C1671c c1671c) {
        return t5.s.e(new C1678f("address", c1671c.f12822b), new C1678f("body", c1671c.f12824d), new C1678f("subject", c1671c.f12823c), new C1678f("type", Integer.valueOf(c1671c.f12821a)));
    }

    public static final Map b(s4.g gVar) {
        Map map;
        InterfaceC1721a interfaceC1721a;
        Map map2;
        ArrayList arrayList;
        C1678f c1678f;
        C1678f c1678f2;
        C1678f c1678f3;
        Map map3;
        Map map4;
        Map map5;
        Map map6;
        byte[] bArr;
        Object obj;
        Map map7;
        Map map8;
        C1678f c1678f4;
        Map map9;
        C1678f c1678f5;
        Map map10;
        String str;
        String str2;
        InterfaceC1721a interfaceC1721a2 = gVar.f12832a;
        n.H0 t6 = interfaceC1721a2.t();
        if (t6 != null) {
            C1678f c1678f6 = new C1678f("description", (String) t6.f11848L);
            U3.f fVar = (U3.f) t6.f11853Z;
            if (fVar != null) {
                str = fVar.f4442L;
            } else {
                str = null;
            }
            C1678f c1678f7 = new C1678f("end", str);
            C1678f c1678f8 = new C1678f("location", (String) t6.f11849M);
            C1678f c1678f9 = new C1678f("organizer", (String) t6.f11850Q);
            U3.f fVar2 = (U3.f) t6.f11852Y;
            if (fVar2 != null) {
                str2 = fVar2.f4442L;
            } else {
                str2 = null;
            }
            map = t5.s.e(c1678f6, c1678f7, c1678f8, c1678f9, new C1678f("start", str2), new C1678f("status", (String) t6.f11851X), new C1678f("summary", (String) t6.f11847H));
        } else {
            map = null;
        }
        C1678f c1678f10 = new C1678f("calendarEvent", map);
        n.H0 N6 = interfaceC1721a2.N();
        if (N6 != null) {
            ArrayList arrayList2 = (ArrayList) N6.f11853Z;
            ArrayList arrayList3 = new ArrayList(AbstractC1731j.f(arrayList2));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C1669a c1669a = (C1669a) it.next();
                G5.i.c(c1669a);
                String[] strArr = c1669a.f12807b;
                G5.i.e("getAddressLines(...)", strArr);
                ArrayList arrayList4 = new ArrayList(strArr.length);
                for (String str3 : strArr) {
                    arrayList4.add(str3.toString());
                }
                arrayList3.add(t5.s.e(new C1678f("addressLines", arrayList4), new C1678f("type", Integer.valueOf(c1669a.f12806a))));
            }
            C1678f c1678f11 = new C1678f("addresses", arrayList3);
            ArrayList arrayList5 = (ArrayList) N6.f11851X;
            ArrayList arrayList6 = new ArrayList(AbstractC1731j.f(arrayList5));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                C1671c c1671c = (C1671c) it2.next();
                G5.i.c(c1671c);
                arrayList6.add(a(c1671c));
            }
            C1678f c1678f12 = new C1678f("emails", arrayList6);
            n.H0 h0 = (n.H0) N6.f11847H;
            if (h0 != null) {
                interfaceC1721a = interfaceC1721a2;
                c1678f5 = c1678f11;
                map10 = t5.s.e(new C1678f("first", (String) h0.f11850Q), new C1678f("formattedName", (String) h0.f11847H), new C1678f("last", (String) h0.f11852Y), new C1678f("middle", (String) h0.f11851X), new C1678f("prefix", (String) h0.f11849M), new C1678f("pronunciation", (String) h0.f11848L), new C1678f("suffix", (String) h0.f11853Z));
            } else {
                interfaceC1721a = interfaceC1721a2;
                c1678f5 = c1678f11;
                map10 = null;
            }
            C1678f c1678f13 = new C1678f("name", map10);
            C1678f c1678f14 = new C1678f("organization", (String) N6.f11848L);
            ArrayList arrayList7 = (ArrayList) N6.f11850Q;
            ArrayList arrayList8 = new ArrayList(AbstractC1731j.f(arrayList7));
            Iterator it3 = arrayList7.iterator();
            while (it3.hasNext()) {
                s4.e eVar = (s4.e) it3.next();
                G5.i.c(eVar);
                arrayList8.add(t5.s.e(new C1678f("number", eVar.f12827a), new C1678f("type", Integer.valueOf(eVar.f12828b))));
            }
            map2 = t5.s.e(c1678f5, c1678f12, c1678f13, c1678f14, new C1678f("phones", arrayList8), new C1678f("title", (String) N6.f11849M), new C1678f(SentryReplayEvent.JsonKeys.URLS, (List) N6.f11852Y));
        } else {
            interfaceC1721a = interfaceC1721a2;
            map2 = null;
        }
        C1678f c1678f15 = new C1678f("contactInfo", map2);
        Point[] pointArr = gVar.f12834c;
        if (pointArr != null) {
            arrayList = new ArrayList(pointArr.length);
            for (Point point : pointArr) {
                G5.i.c(point);
                arrayList.add(t5.s.e(new C1678f("x", Double.valueOf(r10.x)), new C1678f("y", Double.valueOf(r10.y))));
            }
        } else {
            arrayList = null;
        }
        C1678f c1678f16 = new C1678f("corners", arrayList);
        C1678f c1678f17 = new C1678f("displayValue", interfaceC1721a.l());
        C1670b i6 = interfaceC1721a.i();
        if (i6 != null) {
            c1678f = c1678f16;
            c1678f2 = c1678f15;
            c1678f3 = c1678f10;
            map3 = t5.s.e(new C1678f("addressCity", i6.f12814g), new C1678f("addressState", i6.f12815h), new C1678f("addressStreet", i6.f12813f), new C1678f("addressZip", i6.f12816i), new C1678f("birthDate", i6.f12819m), new C1678f("documentType", i6.f12808a), new C1678f("expiryDate", i6.f12818l), new C1678f("firstName", i6.f12809b), new C1678f("gender", i6.f12812e), new C1678f("issueDate", i6.f12817k), new C1678f("issuingCountry", i6.f12820n), new C1678f("lastName", i6.f12811d), new C1678f("licenseNumber", i6.j), new C1678f("middleName", i6.f12810c));
        } else {
            c1678f = c1678f16;
            c1678f2 = c1678f15;
            c1678f3 = c1678f10;
            map3 = null;
        }
        C1678f c1678f18 = new C1678f("driverLicense", map3);
        C1671c x6 = interfaceC1721a.x();
        if (x6 != null) {
            map4 = a(x6);
        } else {
            map4 = null;
        }
        C1678f c1678f19 = new C1678f(User.JsonKeys.EMAIL, map4);
        int format = interfaceC1721a.getFormat();
        if (format > 4096 || format == 0) {
            format = -1;
        }
        C1678f c1678f20 = new C1678f("format", Integer.valueOf(format));
        C1672d z3 = interfaceC1721a.z();
        if (z3 != null) {
            map5 = t5.s.e(new C1678f("latitude", Double.valueOf(z3.f12825a)), new C1678f("longitude", Double.valueOf(z3.f12826b)));
        } else {
            map5 = null;
        }
        C1678f c1678f21 = new C1678f("geoPoint", map5);
        s4.e a6 = interfaceC1721a.a();
        if (a6 != null) {
            map6 = t5.s.e(new C1678f("number", a6.f12827a), new C1678f("type", Integer.valueOf(a6.f12828b)));
        } else {
            map6 = null;
        }
        C1678f c1678f22 = new C1678f("phone", map6);
        byte[] r6 = interfaceC1721a.r();
        if (r6 != null) {
            bArr = Arrays.copyOf(r6, r6.length);
        } else {
            bArr = null;
        }
        C1678f c1678f23 = new C1678f("rawBytes", bArr);
        C1678f c1678f24 = new C1678f("rawValue", interfaceC1721a.s());
        Rect rect = gVar.f12833b;
        if (rect != null) {
            if (rect.left <= rect.right && rect.top <= rect.bottom) {
                obj = t5.s.e(new C1678f("width", Double.valueOf(rect.width())), new C1678f("height", Double.valueOf(rect.height())));
            } else {
                obj = t5.q.f13079H;
            }
        } else {
            obj = null;
        }
        C1678f c1678f25 = new C1678f("size", obj);
        C0153z E6 = interfaceC1721a.E();
        if (E6 != null) {
            map7 = t5.s.e(new C1678f("message", E6.f2105a), new C1678f("phoneNumber", E6.f2106b));
        } else {
            map7 = null;
        }
        C1678f c1678f26 = new C1678f("sms", map7);
        C1678f c1678f27 = new C1678f("type", Integer.valueOf(interfaceC1721a.u()));
        C0153z url = interfaceC1721a.getUrl();
        if (url != null) {
            map8 = t5.s.e(new C1678f("title", url.f2105a), new C1678f("url", url.f2106b));
        } else {
            map8 = null;
        }
        C1678f c1678f28 = new C1678f("url", map8);
        s4.f K6 = interfaceC1721a.K();
        if (K6 != null) {
            c1678f4 = c1678f26;
            map9 = t5.s.e(new C1678f("encryptionType", Integer.valueOf(K6.f12831c)), new C1678f("password", K6.f12830b), new C1678f("ssid", K6.f12829a));
        } else {
            c1678f4 = c1678f26;
            map9 = null;
        }
        return t5.s.e(c1678f3, c1678f2, c1678f, c1678f17, c1678f18, c1678f19, c1678f20, c1678f21, c1678f22, c1678f23, c1678f24, c1678f25, c1678f4, c1678f27, c1678f28, new C1678f("wifi", map9));
    }
}
