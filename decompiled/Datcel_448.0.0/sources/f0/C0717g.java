package f0;

import B.j;
import androidx.datastore.preferences.protobuf.AbstractC0373i;
import androidx.datastore.preferences.protobuf.AbstractC0387x;
import androidx.datastore.preferences.protobuf.AbstractC0389z;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C0372h;
import androidx.datastore.preferences.protobuf.C0378n;
import androidx.datastore.preferences.protobuf.InterfaceC0388y;
import c0.C0482b;
import c0.C0499j0;
import e0.C0666c;
import e0.C0668e;
import e0.C0669f;
import e0.C0670g;
import e0.C0671h;
import e0.C0672i;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.jvm.internal.k;
import org.apache.tika.fork.ContentHandlerProxy;
import y7.s;

/* renamed from: f0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0717g {

    /* renamed from: a, reason: collision with root package name */
    public static final C0717g f11923a = new C0717g();

    public final C0712b a(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            C0668e o8 = C0668e.o(fileInputStream);
            C0712b c0712b = new C0712b(false);
            AbstractC0715e[] pairs = (AbstractC0715e[]) Arrays.copyOf(new AbstractC0715e[0], 0);
            k.f(pairs, "pairs");
            c0712b.b();
            if (pairs.length > 0) {
                AbstractC0715e abstractC0715e = pairs[0];
                throw null;
            }
            Map m = o8.m();
            k.e(m, "preferencesProto.preferencesMap");
            for (Map.Entry entry : m.entrySet()) {
                String name = (String) entry.getKey();
                C0672i value = (C0672i) entry.getValue();
                k.e(name, "name");
                k.e(value, "value");
                int C8 = value.C();
                switch (C8 == 0 ? -1 : AbstractC0716f.f11922a[j.d(C8)]) {
                    case -1:
                        throw new C0482b("Value case is null.", null);
                    case 0:
                    default:
                        throw new B6.b();
                    case 1:
                        c0712b.d(new C0714d(name), Boolean.valueOf(value.t()));
                        break;
                    case 2:
                        c0712b.d(new C0714d(name), Float.valueOf(value.x()));
                        break;
                    case 3:
                        c0712b.d(new C0714d(name), Double.valueOf(value.w()));
                        break;
                    case 4:
                        c0712b.d(new C0714d(name), Integer.valueOf(value.y()));
                        break;
                    case 5:
                        c0712b.d(new C0714d(name), Long.valueOf(value.z()));
                        break;
                    case 6:
                        C0714d c0714d = new C0714d(name);
                        String A8 = value.A();
                        k.e(A8, "value.string");
                        c0712b.d(c0714d, A8);
                        break;
                    case 7:
                        C0714d c0714d2 = new C0714d(name);
                        InterfaceC0388y n2 = value.B().n();
                        k.e(n2, "value.stringSet.stringsList");
                        c0712b.d(c0714d2, y7.g.g0(n2));
                        break;
                    case 8:
                        C0714d c0714d3 = new C0714d(name);
                        AbstractC0373i u6 = value.u();
                        int size = u6.size();
                        if (size == 0) {
                            bArr = AbstractC0389z.f9031b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            u6.x(bArr2, size);
                            bArr = bArr2;
                        }
                        k.e(bArr, "value.bytes.toByteArray()");
                        c0712b.d(c0714d3, bArr);
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        throw new C0482b("Value not set.", null);
                }
            }
            return new C0712b(s.J(c0712b.a()), true);
        } catch (B e9) {
            throw new C0482b("Unable to parse preferences proto.", e9);
        }
    }

    public final void b(Object obj, C0499j0 c0499j0) {
        AbstractC0387x a2;
        Map a4 = ((C0712b) obj).a();
        C0666c n2 = C0668e.n();
        for (Map.Entry entry : a4.entrySet()) {
            C0714d c0714d = (C0714d) entry.getKey();
            Object value = entry.getValue();
            String str = c0714d.f11921a;
            if (value instanceof Boolean) {
                C0671h D8 = C0672i.D();
                boolean booleanValue = ((Boolean) value).booleanValue();
                D8.c();
                C0672i.q((C0672i) D8.f9029b, booleanValue);
                a2 = D8.a();
            } else if (value instanceof Float) {
                C0671h D9 = C0672i.D();
                float floatValue = ((Number) value).floatValue();
                D9.c();
                C0672i.r((C0672i) D9.f9029b, floatValue);
                a2 = D9.a();
            } else if (value instanceof Double) {
                C0671h D10 = C0672i.D();
                double doubleValue = ((Number) value).doubleValue();
                D10.c();
                C0672i.o((C0672i) D10.f9029b, doubleValue);
                a2 = D10.a();
            } else if (value instanceof Integer) {
                C0671h D11 = C0672i.D();
                int intValue = ((Number) value).intValue();
                D11.c();
                C0672i.s((C0672i) D11.f9029b, intValue);
                a2 = D11.a();
            } else if (value instanceof Long) {
                C0671h D12 = C0672i.D();
                long longValue = ((Number) value).longValue();
                D12.c();
                C0672i.l((C0672i) D12.f9029b, longValue);
                a2 = D12.a();
            } else if (value instanceof String) {
                C0671h D13 = C0672i.D();
                D13.c();
                C0672i.m((C0672i) D13.f9029b, (String) value);
                a2 = D13.a();
            } else if (value instanceof Set) {
                C0671h D14 = C0672i.D();
                C0669f o8 = C0670g.o();
                k.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                o8.c();
                C0670g.l((C0670g) o8.f9029b, (Set) value);
                D14.c();
                C0672i.n((C0672i) D14.f9029b, (C0670g) o8.a());
                a2 = D14.a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                C0671h D15 = C0672i.D();
                byte[] bArr = (byte[]) value;
                C0372h c0372h = AbstractC0373i.f8956b;
                C0372h w9 = AbstractC0373i.w(bArr, 0, bArr.length);
                D15.c();
                C0672i.p((C0672i) D15.f9029b, w9);
                a2 = D15.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            C0668e.l((C0668e) n2.f9029b).put(str, (C0672i) a2);
        }
        C0668e c0668e = (C0668e) n2.a();
        int a6 = c0668e.a(null);
        Logger logger = C0378n.f8988j;
        if (a6 > 4096) {
            a6 = 4096;
        }
        C0378n c0378n = new C0378n(c0499j0, a6);
        c0668e.b(c0378n);
        if (c0378n.f8993h > 0) {
            c0378n.O();
        }
    }
}
