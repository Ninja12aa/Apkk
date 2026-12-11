package G0;

import C0.C0042c;
import C0.D0;
import C0.u0;
import F4.p;
import G4.k;
import G4.v;
import X2.AbstractC0335v;
import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC0626i;
import androidx.datastore.preferences.protobuf.AbstractC0641y;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.C0625h;
import androidx.datastore.preferences.protobuf.C0632o;
import androidx.datastore.preferences.protobuf.InterfaceC0642z;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class i implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i f1698a = new i();

    @Override // C0.u0
    public final Object getDefaultValue() {
        return new b(true);
    }

    @Override // C0.u0
    public final Object readFrom(InputStream inputStream, I4.f fVar) {
        byte[] bArr;
        try {
            F0.e o6 = F0.e.o((FileInputStream) inputStream);
            b bVar = new b(false);
            f[] pairs = (f[]) Arrays.copyOf(new f[0], 0);
            l.f(pairs, "pairs");
            bVar.c();
            if (pairs.length > 0) {
                f fVar2 = pairs[0];
                throw null;
            }
            Map m6 = o6.m();
            l.e(m6, "preferencesProto.preferencesMap");
            for (Map.Entry entry : m6.entrySet()) {
                String name = (String) entry.getKey();
                F0.i value = (F0.i) entry.getValue();
                l.e(name, "name");
                l.e(value, "value");
                int C4 = value.C();
                switch (C4 == 0 ? -1 : h.f1697a[AbstractC1781v.j(C4)]) {
                    case -1:
                        throw new C0042c("Value case is null.", null);
                    case 0:
                    default:
                        throw new F4.f();
                    case 1:
                        bVar.f(AbstractC0335v.a(name), Boolean.valueOf(value.t()));
                        break;
                    case 2:
                        bVar.f(new e(name), Float.valueOf(value.x()));
                        break;
                    case 3:
                        bVar.f(new e(name), Double.valueOf(value.w()));
                        break;
                    case 4:
                        bVar.f(new e(name), Integer.valueOf(value.y()));
                        break;
                    case 5:
                        bVar.f(AbstractC0335v.b(name), Long.valueOf(value.z()));
                        break;
                    case 6:
                        e c6 = AbstractC0335v.c(name);
                        String A6 = value.A();
                        l.e(A6, "value.string");
                        bVar.f(c6, A6);
                        break;
                    case 7:
                        e d4 = AbstractC0335v.d(name);
                        InterfaceC0642z n4 = value.B().n();
                        l.e(n4, "value.stringSet.stringsList");
                        bVar.f(d4, k.v(n4));
                        break;
                    case 8:
                        e eVar = new e(name);
                        AbstractC0626i u3 = value.u();
                        int size = u3.size();
                        if (size == 0) {
                            bArr = A.f5645b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            u3.f(bArr2, size);
                            bArr = bArr2;
                        }
                        l.e(bArr, "value.bytes.toByteArray()");
                        bVar.f(eVar, bArr);
                        break;
                    case 9:
                        throw new C0042c("Value not set.", null);
                }
            }
            return new b(v.i(bVar.a()), true);
        } catch (C e6) {
            throw new C0042c("Unable to parse preferences proto.", e6);
        }
    }

    @Override // C0.u0
    public final Object writeTo(Object obj, OutputStream outputStream, I4.f fVar) {
        AbstractC0641y b2;
        Map a3 = ((g) obj).a();
        F0.c n4 = F0.e.n();
        for (Map.Entry entry : a3.entrySet()) {
            e eVar = (e) entry.getKey();
            Object value = entry.getValue();
            String str = eVar.f1696a;
            if (value instanceof Boolean) {
                F0.h D5 = F0.i.D();
                boolean booleanValue = ((Boolean) value).booleanValue();
                D5.f();
                F0.i.q((F0.i) D5.f5811T, booleanValue);
                b2 = D5.b();
            } else if (value instanceof Float) {
                F0.h D6 = F0.i.D();
                float floatValue = ((Number) value).floatValue();
                D6.f();
                F0.i.r((F0.i) D6.f5811T, floatValue);
                b2 = D6.b();
            } else if (value instanceof Double) {
                F0.h D7 = F0.i.D();
                double doubleValue = ((Number) value).doubleValue();
                D7.f();
                F0.i.o((F0.i) D7.f5811T, doubleValue);
                b2 = D7.b();
            } else if (value instanceof Integer) {
                F0.h D8 = F0.i.D();
                int intValue = ((Number) value).intValue();
                D8.f();
                F0.i.s((F0.i) D8.f5811T, intValue);
                b2 = D8.b();
            } else if (value instanceof Long) {
                F0.h D9 = F0.i.D();
                long longValue = ((Number) value).longValue();
                D9.f();
                F0.i.l((F0.i) D9.f5811T, longValue);
                b2 = D9.b();
            } else if (value instanceof String) {
                F0.h D10 = F0.i.D();
                D10.f();
                F0.i.m((F0.i) D10.f5811T, (String) value);
                b2 = D10.b();
            } else if (value instanceof Set) {
                F0.h D11 = F0.i.D();
                F0.f o6 = F0.g.o();
                l.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                o6.f();
                F0.g.l((F0.g) o6.f5811T, (Set) value);
                D11.f();
                F0.i.n((F0.i) D11.f5811T, (F0.g) o6.b());
                b2 = D11.b();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                F0.h D12 = F0.i.D();
                byte[] bArr = (byte[]) value;
                C0625h c0625h = AbstractC0626i.f5737T;
                C0625h c6 = AbstractC0626i.c(bArr, 0, bArr.length);
                D12.f();
                F0.i.p((F0.i) D12.f5811T, c6);
                b2 = D12.b();
            }
            n4.getClass();
            str.getClass();
            n4.f();
            F0.e.l((F0.e) n4.f5811T).put(str, (F0.i) b2);
        }
        F0.e eVar2 = (F0.e) n4.b();
        int a6 = eVar2.a(null);
        Logger logger = C0632o.f5771f;
        if (a6 > 4096) {
            a6 = 4096;
        }
        C0632o c0632o = new C0632o((D0) outputStream, a6);
        eVar2.b(c0632o);
        if (c0632o.f5776d > 0) {
            c0632o.l();
        }
        return p.f1660a;
    }
}
