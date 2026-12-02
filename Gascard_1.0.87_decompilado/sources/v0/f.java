package v0;

import G5.i;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.C0684g;
import androidx.datastore.preferences.protobuf.C0691n;
import androidx.datastore.preferences.protobuf.D;
import androidx.datastore.preferences.protobuf.E;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import s0.Z;
import s5.C1677e;
import t5.AbstractC1729h;
import t5.s;
import u0.g;
import u0.h;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f13691a = new Object();

    public final C1827a a(FileInputStream fileInputStream) {
        int i6;
        byte[] bArr;
        try {
            u0.e o6 = u0.e.o(fileInputStream);
            C1827a c1827a = new C1827a(false);
            d[] dVarArr = (d[]) Arrays.copyOf(new d[0], 0);
            i.f("pairs", dVarArr);
            c1827a.b();
            if (dVarArr.length <= 0) {
                Map m6 = o6.m();
                i.e("getPreferencesMap(...)", m6);
                for (Map.Entry entry : m6.entrySet()) {
                    String str = (String) entry.getKey();
                    j jVar = (j) entry.getValue();
                    i.c(str);
                    i.c(jVar);
                    u0.i C6 = jVar.C();
                    if (C6 == null) {
                        i6 = -1;
                    } else {
                        i6 = e.f13690a[C6.ordinal()];
                    }
                    switch (i6) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new C1677e();
                        case 1:
                            c1827a.d(new c(str), Boolean.valueOf(jVar.t()));
                            break;
                        case 2:
                            c1827a.d(new c(str), Float.valueOf(jVar.x()));
                            break;
                        case 3:
                            c1827a.d(new c(str), Double.valueOf(jVar.w()));
                            break;
                        case 4:
                            c1827a.d(new c(str), Integer.valueOf(jVar.y()));
                            break;
                        case 5:
                            c1827a.d(new c(str), Long.valueOf(jVar.z()));
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            c1827a.d(new c(str), jVar.A());
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            c cVar = new c(str);
                            C n6 = jVar.B().n();
                            i.e("getStringsList(...)", n6);
                            c1827a.d(cVar, AbstractC1729h.A(n6));
                            break;
                        case 8:
                            c cVar2 = new c(str);
                            C0684g u6 = jVar.u();
                            int size = u6.size();
                            if (size == 0) {
                                bArr = D.f5837b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                u6.g(bArr2, size);
                                bArr = bArr2;
                            }
                            c1827a.d(cVar2, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new C1827a(s.i(c1827a.a()), true);
            }
            d dVar = dVarArr[0];
            throw null;
        } catch (E e5) {
            throw new IOException("Unable to parse preferences proto.", e5);
        }
    }

    public final void b(Object obj, Z z3) {
        B a6;
        Map a7 = ((C1827a) obj).a();
        u0.c n6 = u0.e.n();
        for (Map.Entry entry : a7.entrySet()) {
            c cVar = (c) entry.getKey();
            Object value = entry.getValue();
            String str = cVar.f13689a;
            if (value instanceof Boolean) {
                h D4 = j.D();
                boolean booleanValue = ((Boolean) value).booleanValue();
                D4.c();
                j.q((j) D4.f5974L, booleanValue);
                a6 = D4.a();
            } else if (value instanceof Float) {
                h D5 = j.D();
                float floatValue = ((Number) value).floatValue();
                D5.c();
                j.r((j) D5.f5974L, floatValue);
                a6 = D5.a();
            } else if (value instanceof Double) {
                h D6 = j.D();
                double doubleValue = ((Number) value).doubleValue();
                D6.c();
                j.o((j) D6.f5974L, doubleValue);
                a6 = D6.a();
            } else if (value instanceof Integer) {
                h D7 = j.D();
                int intValue = ((Number) value).intValue();
                D7.c();
                j.s((j) D7.f5974L, intValue);
                a6 = D7.a();
            } else if (value instanceof Long) {
                h D8 = j.D();
                long longValue = ((Number) value).longValue();
                D8.c();
                j.l((j) D8.f5974L, longValue);
                a6 = D8.a();
            } else if (value instanceof String) {
                h D9 = j.D();
                D9.c();
                j.m((j) D9.f5974L, (String) value);
                a6 = D9.a();
            } else if (value instanceof Set) {
                h D10 = j.D();
                u0.f o6 = g.o();
                o6.c();
                g.l((g) o6.f5974L, (Set) value);
                D10.c();
                j.n((j) D10.f5974L, (g) o6.a());
                a6 = D10.a();
            } else if (value instanceof byte[]) {
                h D11 = j.D();
                byte[] bArr = (byte[]) value;
                C0684g f2 = C0684g.f(bArr, 0, bArr.length);
                D11.c();
                j.p((j) D11.f5974L, f2);
                a6 = D11.a();
            } else {
                throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
            }
            n6.getClass();
            str.getClass();
            n6.c();
            u0.e.l((u0.e) n6.f5974L).put(str, (j) a6);
        }
        u0.e eVar = (u0.e) n6.a();
        int a8 = eVar.a(null);
        Logger logger = C0691n.f5942f;
        if (a8 > 4096) {
            a8 = 4096;
        }
        C0691n c0691n = new C0691n(z3, a8);
        eVar.b(c0691n);
        if (c0691n.f5947d > 0) {
            c0691n.l();
        }
    }
}
