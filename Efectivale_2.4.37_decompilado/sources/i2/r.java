package i2;

import com.google.android.gms.internal.firebase_messaging.zzq;
import com.google.android.gms.internal.firebase_messaging.zzs;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.b;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r implements ObjectEncoderContext {

    /* renamed from: f, reason: collision with root package name */
    private static final Charset f12006f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f12007g;

    /* renamed from: h, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f12008h;

    /* renamed from: i, reason: collision with root package name */
    private static final ObjectEncoder f12009i;

    /* renamed from: a, reason: collision with root package name */
    private OutputStream f12010a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f12011b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f12012c;

    /* renamed from: d, reason: collision with root package name */
    private final ObjectEncoder f12013d;

    /* renamed from: e, reason: collision with root package name */
    private final v f12014e = new v(this);

    static {
        b.C0120b a7 = com.google.firebase.encoders.b.a("key");
        n nVar = new n();
        nVar.a(1);
        f12007g = a7.b(nVar.b()).a();
        b.C0120b a8 = com.google.firebase.encoders.b.a("value");
        n nVar2 = new n();
        nVar2.a(2);
        f12008h = a8.b(nVar2.b()).a();
        f12009i = new ObjectEncoder() { // from class: i2.q
            @Override // com.google.firebase.encoders.ObjectEncoder
            public final void a(Object obj, Object obj2) {
                r.k((Map.Entry) obj, (ObjectEncoderContext) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(OutputStream outputStream, Map map, Map map2, ObjectEncoder objectEncoder) {
        this.f12010a = outputStream;
        this.f12011b = map;
        this.f12012c = map2;
        this.f12013d = objectEncoder;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void k(Map.Entry entry, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.f(f12007g, entry.getKey());
        objectEncoderContext.f(f12008h, entry.getValue());
    }

    private static int l(com.google.firebase.encoders.b bVar) {
        zzs zzsVar = (zzs) bVar.c(zzs.class);
        if (zzsVar != null) {
            return zzsVar.zza();
        }
        throw new com.google.firebase.encoders.a("Field has no @Protobuf config");
    }

    private final long m(ObjectEncoder objectEncoder, Object obj) {
        o oVar = new o();
        try {
            OutputStream outputStream = this.f12010a;
            this.f12010a = oVar;
            try {
                objectEncoder.a(obj, this);
                this.f12010a = outputStream;
                long b7 = oVar.b();
                oVar.close();
                return b7;
            } catch (Throwable th) {
                this.f12010a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                oVar.close();
            } catch (Throwable unused) {
            }
            throw th2;
        }
    }

    private static zzs n(com.google.firebase.encoders.b bVar) {
        zzs zzsVar = (zzs) bVar.c(zzs.class);
        if (zzsVar != null) {
            return zzsVar;
        }
        throw new com.google.firebase.encoders.a("Field has no @Protobuf config");
    }

    private final r o(ObjectEncoder objectEncoder, com.google.firebase.encoders.b bVar, Object obj, boolean z6) {
        long m6 = m(objectEncoder, obj);
        if (z6 && m6 == 0) {
            return this;
        }
        r((l(bVar) << 3) | 2);
        s(m6);
        objectEncoder.a(obj, this);
        return this;
    }

    private final r p(ValueEncoder valueEncoder, com.google.firebase.encoders.b bVar, Object obj, boolean z6) {
        this.f12014e.a(bVar, z6);
        valueEncoder.a(obj, this.f12014e);
        return this;
    }

    private static ByteBuffer q(int i6) {
        return ByteBuffer.allocate(i6).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void r(int i6) {
        while ((i6 & (-128)) != 0) {
            this.f12010a.write((i6 & 127) | 128);
            i6 >>>= 7;
        }
        this.f12010a.write(i6 & 127);
    }

    private final void s(long j6) {
        while (((-128) & j6) != 0) {
            this.f12010a.write((((int) j6) & 127) | 128);
            j6 >>>= 7;
        }
        this.f12010a.write(((int) j6) & 127);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* synthetic */ ObjectEncoderContext a(com.google.firebase.encoders.b bVar, boolean z6) {
        h(bVar, z6 ? 1 : 0, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* synthetic */ ObjectEncoderContext b(com.google.firebase.encoders.b bVar, long j6) {
        i(bVar, j6, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* synthetic */ ObjectEncoderContext c(com.google.firebase.encoders.b bVar, int i6) {
        h(bVar, i6, true);
        return this;
    }

    final ObjectEncoderContext d(com.google.firebase.encoders.b bVar, double d6, boolean z6) {
        if (z6 && d6 == 0.0d) {
            return this;
        }
        r((l(bVar) << 3) | 1);
        this.f12010a.write(q(8).putDouble(d6).array());
        return this;
    }

    final ObjectEncoderContext e(com.google.firebase.encoders.b bVar, float f6, boolean z6) {
        if (z6 && f6 == 0.0f) {
            return this;
        }
        r((l(bVar) << 3) | 5);
        this.f12010a.write(q(4).putFloat(f6).array());
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext f(com.google.firebase.encoders.b bVar, Object obj) {
        g(bVar, obj, true);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ObjectEncoderContext g(com.google.firebase.encoders.b bVar, Object obj, boolean z6) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z6 || charSequence.length() != 0) {
                    r((l(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f12006f);
                    r(bytes.length);
                    this.f12010a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    g(bVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    o(f12009i, bVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    d(bVar, ((Double) obj).doubleValue(), z6);
                    return this;
                }
                if (obj instanceof Float) {
                    e(bVar, ((Float) obj).floatValue(), z6);
                    return this;
                }
                if (obj instanceof Number) {
                    i(bVar, ((Number) obj).longValue(), z6);
                    return this;
                }
                if (obj instanceof Boolean) {
                    h(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z6);
                    return this;
                }
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    if (!z6 || bArr.length != 0) {
                        r((l(bVar) << 3) | 2);
                        r(bArr.length);
                        this.f12010a.write(bArr);
                        return this;
                    }
                } else {
                    ObjectEncoder objectEncoder = (ObjectEncoder) this.f12011b.get(obj.getClass());
                    if (objectEncoder != null) {
                        o(objectEncoder, bVar, obj, z6);
                        return this;
                    }
                    ValueEncoder valueEncoder = (ValueEncoder) this.f12012c.get(obj.getClass());
                    if (valueEncoder != null) {
                        p(valueEncoder, bVar, obj, z6);
                        return this;
                    }
                    if (obj instanceof zzq) {
                        h(bVar, ((zzq) obj).a(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        h(bVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    o(this.f12013d, bVar, obj, z6);
                    return this;
                }
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final r h(com.google.firebase.encoders.b bVar, int i6, boolean z6) {
        if (!z6 || i6 != 0) {
            zzs n6 = n(bVar);
            p pVar = p.DEFAULT;
            int ordinal = n6.zzb().ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        r((n6.zza() << 3) | 5);
                        this.f12010a.write(q(4).putInt(i6).array());
                        return this;
                    }
                } else {
                    r(n6.zza() << 3);
                    r((i6 + i6) ^ (i6 >> 31));
                    return this;
                }
            } else {
                r(n6.zza() << 3);
                r(i6);
                return this;
            }
        }
        return this;
    }

    final r i(com.google.firebase.encoders.b bVar, long j6, boolean z6) {
        if (!z6 || j6 != 0) {
            zzs n6 = n(bVar);
            p pVar = p.DEFAULT;
            int ordinal = n6.zzb().ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        r((n6.zza() << 3) | 1);
                        this.f12010a.write(q(8).putLong(j6).array());
                        return this;
                    }
                } else {
                    r(n6.zza() << 3);
                    s((j6 >> 63) ^ (j6 + j6));
                    return this;
                }
            } else {
                r(n6.zza() << 3);
                s(j6);
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final r j(Object obj) {
        if (obj == null) {
            return this;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.f12011b.get(obj.getClass());
        if (objectEncoder != null) {
            objectEncoder.a(obj, this);
            return this;
        }
        throw new com.google.firebase.encoders.a("No encoder for ".concat(String.valueOf(obj.getClass())));
    }
}
