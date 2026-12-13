package x5;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import u5.C1290b;
import u5.C1291c;
import u5.InterfaceC1292d;
import w5.C1420a;

/* loaded from: classes.dex */
public final class f implements u5.e {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f17628f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    public static final C1291c f17629g = new C1291c(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, U4.e.m(U4.e.l(e.class, new C1491a(1))));

    /* renamed from: h, reason: collision with root package name */
    public static final C1291c f17630h = new C1291c(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, U4.e.m(U4.e.l(e.class, new C1491a(2))));

    /* renamed from: i, reason: collision with root package name */
    public static final C1420a f17631i = new C1420a(1);

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f17632a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f17633b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f17634c;

    /* renamed from: d, reason: collision with root package name */
    public final C1420a f17635d;

    /* renamed from: e, reason: collision with root package name */
    public final h f17636e = new h(this);

    public f(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, C1420a c1420a) {
        this.f17632a = byteArrayOutputStream;
        this.f17633b = hashMap;
        this.f17634c = hashMap2;
        this.f17635d = c1420a;
    }

    public static int g(C1291c c1291c) {
        e eVar = (e) ((Annotation) c1291c.f16572b.get(e.class));
        if (eVar != null) {
            return ((C1491a) eVar).f17624a;
        }
        throw new C1290b("Field has no @Protobuf config");
    }

    @Override // u5.e
    public final u5.e a(C1291c c1291c, Object obj) {
        e(c1291c, obj, true);
        return this;
    }

    @Override // u5.e
    public final u5.e b(C1291c c1291c, long j9) {
        if (j9 == 0) {
            return this;
        }
        e eVar = (e) ((Annotation) c1291c.f16572b.get(e.class));
        if (eVar == null) {
            throw new C1290b("Field has no @Protobuf config");
        }
        h(((C1491a) eVar).f17624a << 3);
        i(j9);
        return this;
    }

    public final void c(C1291c c1291c, int i9, boolean z8) {
        if (z8 && i9 == 0) {
            return;
        }
        e eVar = (e) ((Annotation) c1291c.f16572b.get(e.class));
        if (eVar == null) {
            throw new C1290b("Field has no @Protobuf config");
        }
        h(((C1491a) eVar).f17624a << 3);
        h(i9);
    }

    @Override // u5.e
    public final u5.e d(C1291c c1291c, int i9) {
        c(c1291c, i9, true);
        return this;
    }

    public final void e(C1291c c1291c, Object obj, boolean z8) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z8 && charSequence.length() == 0) {
                return;
            }
            h((g(c1291c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f17628f);
            h(bytes.length);
            this.f17632a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                e(c1291c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                f(f17631i, c1291c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (z8 && doubleValue == 0.0d) {
                return;
            }
            h((g(c1291c) << 3) | 1);
            this.f17632a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(doubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (z8 && floatValue == 0.0f) {
                return;
            }
            h((g(c1291c) << 3) | 5);
            this.f17632a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long longValue = ((Number) obj).longValue();
            if (z8 && longValue == 0) {
                return;
            }
            e eVar = (e) ((Annotation) c1291c.f16572b.get(e.class));
            if (eVar == null) {
                throw new C1290b("Field has no @Protobuf config");
            }
            h(((C1491a) eVar).f17624a << 3);
            i(longValue);
            return;
        }
        if (obj instanceof Boolean) {
            c(c1291c, ((Boolean) obj).booleanValue() ? 1 : 0, z8);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z8 && bArr.length == 0) {
                return;
            }
            h((g(c1291c) << 3) | 2);
            h(bArr.length);
            this.f17632a.write(bArr);
            return;
        }
        InterfaceC1292d interfaceC1292d = (InterfaceC1292d) this.f17633b.get(obj.getClass());
        if (interfaceC1292d != null) {
            f(interfaceC1292d, c1291c, obj, z8);
            return;
        }
        u5.f fVar = (u5.f) this.f17634c.get(obj.getClass());
        if (fVar != null) {
            h hVar = this.f17636e;
            hVar.f17638a = false;
            hVar.f17640c = c1291c;
            hVar.f17639b = z8;
            fVar.a(obj, hVar);
            return;
        }
        if (obj instanceof c) {
            c(c1291c, ((c) obj).a(), true);
        } else if (obj instanceof Enum) {
            c(c1291c, ((Enum) obj).ordinal(), true);
        } else {
            f(this.f17635d, c1291c, obj, z8);
        }
    }

    public final void f(InterfaceC1292d interfaceC1292d, C1291c c1291c, Object obj, boolean z8) {
        b bVar = new b();
        bVar.f17625a = 0L;
        try {
            OutputStream outputStream = this.f17632a;
            this.f17632a = bVar;
            try {
                interfaceC1292d.a(obj, this);
                this.f17632a = outputStream;
                long j9 = bVar.f17625a;
                bVar.close();
                if (z8 && j9 == 0) {
                    return;
                }
                h((g(c1291c) << 3) | 2);
                i(j9);
                interfaceC1292d.a(obj, this);
            } catch (Throwable th) {
                this.f17632a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void h(int i9) {
        while ((i9 & (-128)) != 0) {
            this.f17632a.write((i9 & 127) | 128);
            i9 >>>= 7;
        }
        this.f17632a.write(i9 & 127);
    }

    public final void i(long j9) {
        while (((-128) & j9) != 0) {
            this.f17632a.write((((int) j9) & 127) | 128);
            j9 >>>= 7;
        }
        this.f17632a.write(((int) j9) & 127);
    }
}
