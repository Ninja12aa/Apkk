package D3;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements A3.e {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f752f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    public static final A3.c f753g;

    /* renamed from: h, reason: collision with root package name */
    public static final A3.c f754h;

    /* renamed from: i, reason: collision with root package name */
    public static final C3.a f755i;

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f756a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f757b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f758c;

    /* renamed from: d, reason: collision with root package name */
    public final A3.d f759d;

    /* renamed from: e, reason: collision with root package name */
    public final j f760e = new j(this, 0);

    static {
        b b6 = b.b();
        b6.f747a = 1;
        f753g = new A3.c("key", AbstractC0025m0.u(AbstractC0025m0.r(f.class, b6.a())));
        b b7 = b.b();
        b7.f747a = 2;
        f754h = new A3.c("value", AbstractC0025m0.u(AbstractC0025m0.r(f.class, b7.a())));
        f755i = new C3.a(1);
    }

    public h(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, A3.d dVar) {
        this.f756a = byteArrayOutputStream;
        this.f757b = hashMap;
        this.f758c = hashMap2;
        this.f759d = dVar;
    }

    public static int h(A3.c cVar) {
        f fVar = (f) cVar.b(f.class);
        if (fVar != null) {
            return ((a) fVar).f745a;
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override // A3.e
    public final A3.e a(A3.c cVar, Object obj) {
        f(cVar, obj, true);
        return this;
    }

    public final void b(A3.c cVar, int i6, boolean z3) {
        if (!z3 || i6 != 0) {
            f fVar = (f) cVar.b(f.class);
            if (fVar != null) {
                int[] iArr = g.f751a;
                a aVar = (a) fVar;
                int i7 = aVar.f745a;
                int i8 = iArr[aVar.f746b.ordinal()];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            return;
                        }
                        i((i7 << 3) | 5);
                        this.f756a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i6).array());
                        return;
                    }
                    i(i7 << 3);
                    i((i6 << 1) ^ (i6 >> 31));
                    return;
                }
                i(i7 << 3);
                i(i6);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void c(A3.c cVar, long j, boolean z3) {
        if (!z3 || j != 0) {
            f fVar = (f) cVar.b(f.class);
            if (fVar != null) {
                int[] iArr = g.f751a;
                a aVar = (a) fVar;
                int i6 = aVar.f745a;
                int i7 = iArr[aVar.f746b.ordinal()];
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            return;
                        }
                        i((i6 << 3) | 1);
                        this.f756a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    i(i6 << 3);
                    j((j >> 63) ^ (j << 1));
                    return;
                }
                i(i6 << 3);
                j(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override // A3.e
    public final A3.e d(A3.c cVar, long j) {
        c(cVar, j, true);
        return this;
    }

    @Override // A3.e
    public final A3.e e(A3.c cVar, int i6) {
        b(cVar, i6, true);
        return this;
    }

    public final void f(A3.c cVar, Object obj, boolean z3) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z3 || charSequence.length() != 0) {
                    i((h(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f752f);
                    i(bytes.length);
                    this.f756a.write(bytes);
                    return;
                }
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(cVar, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    g(f755i, cVar, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (!z3 || doubleValue != 0.0d) {
                    i((h(cVar) << 3) | 1);
                    this.f756a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(doubleValue).array());
                    return;
                }
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z3 || floatValue != 0.0f) {
                    i((h(cVar) << 3) | 5);
                    this.f756a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                    return;
                }
                return;
            }
            if (obj instanceof Number) {
                c(cVar, ((Number) obj).longValue(), z3);
                return;
            }
            if (obj instanceof Boolean) {
                b(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z3);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z3 && bArr.length == 0) {
                    return;
                }
                i((h(cVar) << 3) | 2);
                i(bArr.length);
                this.f756a.write(bArr);
                return;
            }
            A3.d dVar = (A3.d) this.f757b.get(obj.getClass());
            if (dVar != null) {
                g(dVar, cVar, obj, z3);
                return;
            }
            A3.f fVar = (A3.f) this.f758c.get(obj.getClass());
            if (fVar != null) {
                j jVar = this.f760e;
                jVar.f763b = false;
                jVar.f765d = cVar;
                jVar.f764c = z3;
                fVar.a(obj, jVar);
                return;
            }
            if (obj instanceof d) {
                b(cVar, ((d) obj).a(), true);
            } else if (obj instanceof Enum) {
                b(cVar, ((Enum) obj).ordinal(), true);
            } else {
                g(this.f759d, cVar, obj, z3);
            }
        }
    }

    public final void g(A3.d dVar, A3.c cVar, Object obj, boolean z3) {
        c cVar2 = new c(0);
        cVar2.f750L = 0L;
        try {
            OutputStream outputStream = this.f756a;
            this.f756a = cVar2;
            try {
                dVar.a(obj, this);
                this.f756a = outputStream;
                long j = cVar2.f750L;
                cVar2.close();
                if (z3 && j == 0) {
                    return;
                }
                i((h(cVar) << 3) | 2);
                j(j);
                dVar.a(obj, this);
            } catch (Throwable th) {
                this.f756a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                cVar2.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void i(int i6) {
        while ((i6 & (-128)) != 0) {
            this.f756a.write((i6 & 127) | RecognitionOptions.ITF);
            i6 >>>= 7;
        }
        this.f756a.write(i6 & 127);
    }

    public final void j(long j) {
        while (((-128) & j) != 0) {
            this.f756a.write((((int) j) & 127) | RecognitionOptions.ITF);
            j >>>= 7;
        }
        this.f756a.write(((int) j) & 127);
    }
}
