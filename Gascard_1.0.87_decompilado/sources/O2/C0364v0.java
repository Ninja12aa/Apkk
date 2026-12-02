package O2;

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
/* renamed from: O2.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0364v0 implements A3.e {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f3084f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    public static final A3.c f3085g;

    /* renamed from: h, reason: collision with root package name */
    public static final A3.c f3086h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0354u0 f3087i;

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f3088a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f3089b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f3090c;

    /* renamed from: d, reason: collision with root package name */
    public final A3.d f3091d;

    /* renamed from: e, reason: collision with root package name */
    public final D3.j f3092e = new D3.j(this, 1);

    static {
        EnumC0334s0 enumC0334s0 = EnumC0334s0.zza;
        f3085g = new A3.c("key", AbstractC0025m0.u(AbstractC0025m0.s(InterfaceC0344t0.class, new C0315q0(1, enumC0334s0))));
        f3086h = new A3.c("value", AbstractC0025m0.u(AbstractC0025m0.s(InterfaceC0344t0.class, new C0315q0(2, enumC0334s0))));
        f3087i = new C0354u0(0);
    }

    public C0364v0(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, A3.d dVar) {
        this.f3088a = byteArrayOutputStream;
        this.f3089b = hashMap;
        this.f3090c = hashMap2;
        this.f3091d = dVar;
    }

    public static int g(A3.c cVar) {
        InterfaceC0344t0 interfaceC0344t0 = (InterfaceC0344t0) cVar.b(InterfaceC0344t0.class);
        if (interfaceC0344t0 != null) {
            return ((C0315q0) interfaceC0344t0).f3036a;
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
                    byte[] bytes = charSequence.toString().getBytes(f3084f);
                    i(bytes.length);
                    this.f3088a.write(bytes);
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
                    h(f3087i, cVar, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (!z3 || doubleValue != 0.0d) {
                    i((g(cVar) << 3) | 1);
                    this.f3088a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(doubleValue).array());
                    return;
                }
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z3 || floatValue != 0.0f) {
                    i((g(cVar) << 3) | 5);
                    this.f3088a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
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
                this.f3088a.write(bArr);
                return;
            }
            A3.d dVar = (A3.d) this.f3089b.get(obj.getClass());
            if (dVar != null) {
                h(dVar, cVar, obj, z3);
                return;
            }
            A3.f fVar = (A3.f) this.f3090c.get(obj.getClass());
            if (fVar != null) {
                D3.j jVar = this.f3092e;
                jVar.f763b = false;
                jVar.f765d = cVar;
                jVar.f764c = z3;
                fVar.a(obj, jVar);
                return;
            }
            if (obj instanceof InterfaceC0324r0) {
                c(cVar, ((InterfaceC0324r0) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(cVar, ((Enum) obj).ordinal(), true);
            } else {
                h(this.f3091d, cVar, obj, z3);
            }
        }
    }

    public final void c(A3.c cVar, int i6, boolean z3) {
        if (!z3 || i6 != 0) {
            InterfaceC0344t0 interfaceC0344t0 = (InterfaceC0344t0) cVar.b(InterfaceC0344t0.class);
            if (interfaceC0344t0 != null) {
                C0315q0 c0315q0 = (C0315q0) interfaceC0344t0;
                int i7 = c0315q0.f3036a;
                int ordinal = c0315q0.f3037b.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        i((i7 << 3) | 5);
                        this.f3088a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i6).array());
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
            InterfaceC0344t0 interfaceC0344t0 = (InterfaceC0344t0) cVar.b(InterfaceC0344t0.class);
            if (interfaceC0344t0 != null) {
                C0315q0 c0315q0 = (C0315q0) interfaceC0344t0;
                int i6 = c0315q0.f3036a;
                int ordinal = c0315q0.f3037b.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        i((i6 << 3) | 1);
                        this.f3088a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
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
        D3.c cVar2 = new D3.c(1);
        cVar2.f750L = 0L;
        try {
            OutputStream outputStream = this.f3088a;
            this.f3088a = cVar2;
            try {
                dVar.a(obj, this);
                this.f3088a = outputStream;
                long j = cVar2.f750L;
                cVar2.close();
                if (z3 && j == 0) {
                    return;
                }
                i((g(cVar) << 3) | 2);
                j(j);
                dVar.a(obj, this);
            } catch (Throwable th) {
                this.f3088a = outputStream;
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
        while (true) {
            int i7 = i6 & 127;
            if ((i6 & (-128)) != 0) {
                this.f3088a.write(i7 | RecognitionOptions.ITF);
                i6 >>>= 7;
            } else {
                this.f3088a.write(i7);
                return;
            }
        }
    }

    public final void j(long j) {
        while (true) {
            int i6 = ((int) j) & 127;
            if (((-128) & j) != 0) {
                this.f3088a.write(i6 | RecognitionOptions.ITF);
                j >>>= 7;
            } else {
                this.f3088a.write(i6);
                return;
            }
        }
    }
}
