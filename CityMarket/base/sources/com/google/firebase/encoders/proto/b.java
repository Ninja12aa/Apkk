package com.google.firebase.encoders.proto;

import E.z;
import G7.c;
import G7.d;
import G7.e;
import G7.f;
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

/* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f22137f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f22138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f22139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final J7.c f22140i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f22141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, d<?>> f22142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, f<?>> f22143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d<Object> f22144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J7.f f22145e = new J7.f(this);

    /* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22146a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            f22146a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22146a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22146a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        c.b bVar = new c.b(Constants.KEY);
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
        aVar.f22133a = 1;
        f22138g = z.i(aVar, bVar);
        c.b bVar2 = new c.b("value");
        com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a();
        aVar2.f22133a = 2;
        f22139h = z.i(aVar2, bVar2);
        f22140i = new J7.c();
    }

    public b(OutputStream outputStream, Map<Class<?>, d<?>> map, Map<Class<?>, f<?>> map2, d<Object> dVar) {
        this.f22141a = outputStream;
        this.f22142b = map;
        this.f22143c = map2;
        this.f22144d = dVar;
    }

    public static int f(c cVar) {
        Protobuf protobuf = (Protobuf) cVar.b(Protobuf.class);
        if (protobuf != null) {
            return ((com.google.firebase.encoders.proto.a.C0270a) protobuf).f22135b;
        }
        throw new G7.b("Field has no @Protobuf config");
    }

    public final void a(@NonNull c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return;
        }
        g((f(cVar) << 3) | 1);
        this.f22141a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d10).array());
    }

    @Override // G7.e
    @NonNull
    public final e add(@NonNull c cVar, double d10) throws IOException {
        a(cVar, d10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final e add(@NonNull c cVar, int i10) throws IOException {
        b(cVar, i10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final e add(@NonNull c cVar, long j10) throws IOException {
        c(cVar, j10, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final e add(@NonNull c cVar, Object obj) throws IOException {
        d(cVar, obj, true);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final e add(@NonNull c cVar, boolean z10) throws IOException {
        b(cVar, z10 ? 1 : 0, true);
        return this;
    }

    public final void b(@NonNull c cVar, int i10, boolean z10) throws IOException {
        if (z10 && i10 == 0) {
            return;
        }
        Protobuf protobuf = (Protobuf) cVar.b(Protobuf.class);
        if (protobuf == null) {
            throw new G7.b("Field has no @Protobuf config");
        }
        com.google.firebase.encoders.proto.a.C0270a c0270a = (com.google.firebase.encoders.proto.a.C0270a) protobuf;
        int i11 = a.f22146a[c0270a.f22136c.ordinal()];
        int i12 = c0270a.f22135b;
        if (i11 == 1) {
            g(i12 << 3);
            g(i10);
        } else if (i11 == 2) {
            g(i12 << 3);
            g((i10 << 1) ^ (i10 >> 31));
        } else {
            if (i11 != 3) {
                return;
            }
            g((i12 << 3) | 5);
            this.f22141a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i10).array());
        }
    }

    public final void c(@NonNull c cVar, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return;
        }
        Protobuf protobuf = (Protobuf) cVar.b(Protobuf.class);
        if (protobuf == null) {
            throw new G7.b("Field has no @Protobuf config");
        }
        com.google.firebase.encoders.proto.a.C0270a c0270a = (com.google.firebase.encoders.proto.a.C0270a) protobuf;
        int i10 = a.f22146a[c0270a.f22136c.ordinal()];
        int i11 = c0270a.f22135b;
        if (i10 == 1) {
            g(i11 << 3);
            h(j10);
        } else if (i10 == 2) {
            g(i11 << 3);
            h((j10 >> 63) ^ (j10 << 1));
        } else {
            if (i10 != 3) {
                return;
            }
            g((i11 << 3) | 1);
            this.f22141a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j10).array());
        }
    }

    public final void d(@NonNull c cVar, Object obj, boolean z10) throws IOException {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return;
            }
            g((f(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f22137f);
            g(bytes.length);
            this.f22141a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                d(cVar, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                e(f22140i, cVar, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            a(cVar, ((Double) obj).doubleValue(), z10);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z10 && fFloatValue == 0.0f) {
                return;
            }
            g((f(cVar) << 3) | 5);
            this.f22141a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            c(cVar, ((Number) obj).longValue(), z10);
            return;
        }
        if (obj instanceof Boolean) {
            b(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z10 && bArr.length == 0) {
                return;
            }
            g((f(cVar) << 3) | 2);
            g(bArr.length);
            this.f22141a.write(bArr);
            return;
        }
        d<?> dVar = this.f22142b.get(obj.getClass());
        if (dVar != null) {
            e(dVar, cVar, obj, z10);
            return;
        }
        f<?> fVar = this.f22143c.get(obj.getClass());
        if (fVar != null) {
            J7.f fVar2 = this.f22145e;
            fVar2.f3826a = false;
            fVar2.f3828c = cVar;
            fVar2.f3827b = z10;
            fVar.encode(obj, fVar2);
            return;
        }
        if (obj instanceof J7.b) {
            b(cVar, ((J7.b) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            b(cVar, ((Enum) obj).ordinal(), true);
        } else {
            e(this.f22144d, cVar, obj, z10);
        }
    }

    public final void e(d dVar, c cVar, Object obj, boolean z10) throws IOException {
        J7.a aVar = new J7.a();
        try {
            OutputStream outputStream = this.f22141a;
            this.f22141a = aVar;
            try {
                dVar.encode(obj, this);
                this.f22141a = outputStream;
                long j10 = aVar.f3818a;
                aVar.close();
                if (z10 && j10 == 0) {
                    return;
                }
                g((f(cVar) << 3) | 2);
                h(j10);
                dVar.encode(obj, this);
            } catch (Throwable th) {
                this.f22141a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                aVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void g(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f22141a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f22141a.write(i10 & 127);
    }

    public final void h(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f22141a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f22141a.write(((int) j10) & 127);
    }
}
