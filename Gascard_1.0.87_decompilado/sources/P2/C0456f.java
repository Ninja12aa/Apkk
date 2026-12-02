package P2;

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
/* renamed from: P2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0456f implements A3.e {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f3543f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    public static final A3.c f3544g;

    /* renamed from: h, reason: collision with root package name */
    public static final A3.c f3545h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0450e f3546i;

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f3547a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f3548b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f3549c;

    /* renamed from: d, reason: collision with root package name */
    public final A3.d f3550d;

    /* renamed from: e, reason: collision with root package name */
    public final D3.j f3551e = new D3.j(this, 2);

    static {
        EnumC0438c enumC0438c = EnumC0438c.zza;
        C0426a c0426a = new C0426a(1, enumC0438c);
        HashMap hashMap = new HashMap();
        hashMap.put(InterfaceC0444d.class, c0426a);
        f3544g = new A3.c("key", AbstractC0025m0.u(hashMap));
        C0426a c0426a2 = new C0426a(2, enumC0438c);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(InterfaceC0444d.class, c0426a2);
        f3545h = new A3.c("value", AbstractC0025m0.u(hashMap2));
        f3546i = C0450e.f3537b;
    }

    public C0456f(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, A3.d dVar) {
        this.f3547a = byteArrayOutputStream;
        this.f3548b = hashMap;
        this.f3549c = hashMap2;
        this.f3550d = dVar;
    }

    public static int g(A3.c cVar) {
        InterfaceC0444d interfaceC0444d = (InterfaceC0444d) cVar.b(InterfaceC0444d.class);
        if (interfaceC0444d != null) {
            return ((C0426a) interfaceC0444d).f3513a;
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override // A3.e
    public final A3.e a(A3.c cVar, Object obj) {
        b(cVar, obj, true);
        return this;
    }

    public final void b(A3.c cVar, Object obj, boolean z3) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z3 || charSequence.length() != 0) {
                    i((g(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f3543f);
                    i(bytes.length);
                    this.f3547a.write(bytes);
                    return;
                }
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    b(cVar, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    h(f3546i, cVar, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (!z3 || doubleValue != 0.0d) {
                    i((g(cVar) << 3) | 1);
                    this.f3547a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(doubleValue).array());
                    return;
                }
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z3 || floatValue != 0.0f) {
                    i((g(cVar) << 3) | 5);
                    this.f3547a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                    return;
                }
                return;
            }
            if (obj instanceof Number) {
                f(cVar, ((Number) obj).longValue(), z3);
                return;
            }
            if (obj instanceof Boolean) {
                c(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z3);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z3 && bArr.length == 0) {
                    return;
                }
                i((g(cVar) << 3) | 2);
                i(bArr.length);
                this.f3547a.write(bArr);
                return;
            }
            A3.d dVar = (A3.d) this.f3548b.get(obj.getClass());
            if (dVar != null) {
                h(dVar, cVar, obj, z3);
                return;
            }
            A3.f fVar = (A3.f) this.f3549c.get(obj.getClass());
            if (fVar != null) {
                D3.j jVar = this.f3551e;
                jVar.f763b = false;
                jVar.f765d = cVar;
                jVar.f764c = z3;
                fVar.a(obj, jVar);
                return;
            }
            if (obj instanceof InterfaceC0432b) {
                c(cVar, ((InterfaceC0432b) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(cVar, ((Enum) obj).ordinal(), true);
            } else {
                h(this.f3550d, cVar, obj, z3);
            }
        }
    }

    public final void c(A3.c cVar, int i6, boolean z3) {
        if (!z3 || i6 != 0) {
            InterfaceC0444d interfaceC0444d = (InterfaceC0444d) cVar.b(InterfaceC0444d.class);
            if (interfaceC0444d != null) {
                C0426a c0426a = (C0426a) interfaceC0444d;
                int i7 = c0426a.f3513a;
                int ordinal = c0426a.f3514b.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        i((i7 << 3) | 5);
                        this.f3547a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i6).array());
                        return;
                    }
                    i(i7 << 3);
                    i((i6 + i6) ^ (i6 >> 31));
                    return;
                }
                i(i7 << 3);
                i(i6);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override // A3.e
    public final /* synthetic */ A3.e d(A3.c cVar, long j) {
        f(cVar, j, true);
        return this;
    }

    @Override // A3.e
    public final /* synthetic */ A3.e e(A3.c cVar, int i6) {
        c(cVar, i6, true);
        return this;
    }

    public final void f(A3.c cVar, long j, boolean z3) {
        if (!z3 || j != 0) {
            InterfaceC0444d interfaceC0444d = (InterfaceC0444d) cVar.b(InterfaceC0444d.class);
            if (interfaceC0444d != null) {
                C0426a c0426a = (C0426a) interfaceC0444d;
                int i6 = c0426a.f3513a;
                int ordinal = c0426a.f3514b.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        i((i6 << 3) | 1);
                        this.f3547a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    i(i6 << 3);
                    j((j >> 63) ^ (j + j));
                    return;
                }
                i(i6 << 3);
                j(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void h(A3.d dVar, A3.c cVar, Object obj, boolean z3) {
        D3.c cVar2 = new D3.c(2);
        cVar2.f750L = 0L;
        try {
            OutputStream outputStream = this.f3547a;
            this.f3547a = cVar2;
            try {
                dVar.a(obj, this);
                this.f3547a = outputStream;
                long j = cVar2.f750L;
                cVar2.close();
                if (z3 && j == 0) {
                    return;
                }
                i((g(cVar) << 3) | 2);
                j(j);
                dVar.a(obj, this);
            } catch (Throwable th) {
                this.f3547a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                cVar2.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final void i(int i6) {
        while ((i6 & (-128)) != 0) {
            this.f3547a.write((i6 & 127) | RecognitionOptions.ITF);
            i6 >>>= 7;
        }
        this.f3547a.write(i6 & 127);
    }

    public final void j(long j) {
        while (((-128) & j) != 0) {
            this.f3547a.write((((int) j) & 127) | RecognitionOptions.ITF);
            j >>>= 7;
        }
        this.f3547a.write(((int) j) & 127);
    }
}
