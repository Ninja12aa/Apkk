package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.NonNull;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements G7.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f18583f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G7.c f18584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G7.c f18585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C f18586i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f18587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f18588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f18589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G7.d f18590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H f18591e = new H(this);

    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.gms.internal.mlkit_common.C] */
    static {
        G7.c.b bVar = new G7.c.b(Constants.KEY);
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f18584g = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
        G7.c.b bVar2 = new G7.c.b("value");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        f18585h = androidx.camera.camera2.pipe.internal.j.h(c2203x2, bVar2);
        f18586i = new G7.d() { // from class: com.google.android.gms.internal.mlkit_common.C
            @Override // G7.a
            public final void encode(Object obj, G7.e eVar) {
                Map.Entry entry = (Map.Entry) obj;
                G7.e eVar2 = eVar;
                Charset charset = D.f18583f;
                eVar2.add(D.f18584g, entry.getKey());
                eVar2.add(D.f18585h, entry.getValue());
            }
        };
    }

    public D(OutputStream outputStream, Map map, Map map2, G7.d dVar) {
        this.f18587a = outputStream;
        this.f18588b = map;
        this.f18589c = map2;
        this.f18590d = dVar;
    }

    public static int e(G7.c cVar) {
        B b10 = (B) cVar.b(B.class);
        if (b10 != null) {
            return ((C2194w) b10).f19085b;
        }
        throw new G7.b("Field has no @Protobuf config");
    }

    public final G7.e a(@NonNull G7.c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        g((e(cVar) << 3) | 1);
        this.f18587a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d10).array());
        return this;
    }

    @Override // G7.e
    @NonNull
    public final G7.e add(@NonNull G7.c cVar, double d10) throws IOException {
        a(cVar, d10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final /* synthetic */ G7.e add(@NonNull G7.c cVar, int i10) {
        c(cVar, i10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final /* synthetic */ G7.e add(@NonNull G7.c cVar, long j10) throws IOException {
        d(cVar, j10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final G7.e add(@NonNull G7.c cVar, Object obj) {
        b(cVar, obj, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final /* synthetic */ G7.e add(@NonNull G7.c cVar, boolean z10) {
        c(cVar, z10 ? 1 : 0, true);
        return this;
    }

    public final G7.e b(@NonNull G7.c cVar, Object obj, boolean z10) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    g((e(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f18583f);
                    g(bytes.length);
                    this.f18587a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    b(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    f(f18586i, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    a(cVar, ((Double) obj).doubleValue(), z10);
                    return this;
                }
                if (obj instanceof Float) {
                    float fFloatValue = ((Float) obj).floatValue();
                    if (!z10 || fFloatValue != 0.0f) {
                        g((e(cVar) << 3) | 5);
                        this.f18587a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
                    }
                    return this;
                }
                if (obj instanceof Number) {
                    d(cVar, ((Number) obj).longValue(), z10);
                    return this;
                }
                if (obj instanceof Boolean) {
                    c(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    G7.d dVar = (G7.d) this.f18588b.get(obj.getClass());
                    if (dVar != null) {
                        f(dVar, cVar, obj, z10);
                        return this;
                    }
                    G7.f fVar = (G7.f) this.f18589c.get(obj.getClass());
                    if (fVar != null) {
                        H h10 = this.f18591e;
                        h10.f18649a = false;
                        h10.f18651c = cVar;
                        h10.f18650b = z10;
                        fVar.encode(obj, h10);
                        return this;
                    }
                    if (obj instanceof A) {
                        c(cVar, ((A) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        c(cVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    f(this.f18590d, cVar, obj, z10);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    g((e(cVar) << 3) | 2);
                    g(bArr.length);
                    this.f18587a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final void c(@NonNull G7.c cVar, int i10, boolean z10) {
        if (z10 && i10 == 0) {
            return;
        }
        B b10 = (B) cVar.b(B.class);
        if (b10 == null) {
            throw new G7.b("Field has no @Protobuf config");
        }
        C2194w c2194w = (C2194w) b10;
        int iOrdinal = c2194w.f19086c.ordinal();
        int i11 = c2194w.f19085b;
        if (iOrdinal == 0) {
            g(i11 << 3);
            g(i10);
        } else if (iOrdinal == 1) {
            g(i11 << 3);
            g((i10 + i10) ^ (i10 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            g((i11 << 3) | 5);
            this.f18587a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i10).array());
        }
    }

    public final void d(@NonNull G7.c cVar, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return;
        }
        B b10 = (B) cVar.b(B.class);
        if (b10 == null) {
            throw new G7.b("Field has no @Protobuf config");
        }
        C2194w c2194w = (C2194w) b10;
        int iOrdinal = c2194w.f19086c.ordinal();
        int i10 = c2194w.f19085b;
        if (iOrdinal == 0) {
            g(i10 << 3);
            h(j10);
        } else if (iOrdinal == 1) {
            g(i10 << 3);
            h((j10 >> 63) ^ (j10 + j10));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            g((i10 << 3) | 1);
            this.f18587a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j10).array());
        }
    }

    public final void f(G7.d dVar, G7.c cVar, Object obj, boolean z10) throws IOException {
        C2212y c2212y = new C2212y();
        try {
            OutputStream outputStream = this.f18587a;
            this.f18587a = c2212y;
            try {
                dVar.encode(obj, this);
                this.f18587a = outputStream;
                long j10 = c2212y.f19114a;
                c2212y.close();
                if (z10 && j10 == 0) {
                    return;
                }
                g((e(cVar) << 3) | 2);
                h(j10);
                dVar.encode(obj, this);
            } catch (Throwable th) {
                this.f18587a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c2212y.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void g(int i10) throws IOException {
        while (true) {
            int i11 = i10 & 127;
            if ((i10 & (-128)) == 0) {
                this.f18587a.write(i11);
                return;
            } else {
                this.f18587a.write(i11 | 128);
                i10 >>>= 7;
            }
        }
    }

    public final void h(long j10) throws IOException {
        while (true) {
            int i10 = ((int) j10) & 127;
            if (((-128) & j10) == 0) {
                this.f18587a.write(i10);
                return;
            } else {
                this.f18587a.write(i10 | 128);
                j10 >>>= 7;
            }
        }
    }
}
