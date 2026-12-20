package J5;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_common.zzah;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: J5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0739i implements G7.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f3558f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G7.c f3559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G7.c f3560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0732h f3561i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f3562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f3563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f3564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G7.d f3565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0766m f3566e = new C0766m(this);

    static {
        G7.c.b bVar = new G7.c.b(Constants.KEY);
        C0704d c0704d = new C0704d();
        c0704d.f3536a = 1;
        f3559g = B.l.i(c0704d, bVar);
        G7.c.b bVar2 = new G7.c.b("value");
        C0704d c0704d2 = new C0704d();
        c0704d2.f3536a = 2;
        f3560h = B.l.i(c0704d2, bVar2);
        f3561i = C0732h.f3554a;
    }

    public C0739i(OutputStream outputStream, Map map, Map map2, G7.d dVar) {
        this.f3562a = outputStream;
        this.f3563b = map;
        this.f3564c = map2;
        this.f3565d = dVar;
    }

    public static int e(G7.c cVar) {
        InterfaceC0725g interfaceC0725g = (InterfaceC0725g) cVar.b(InterfaceC0725g.class);
        if (interfaceC0725g != null) {
            return ((C0697c) interfaceC0725g).f3531b;
        }
        throw new G7.b("Field has no @Protobuf config");
    }

    public final G7.e a(@NonNull G7.c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        g((e(cVar) << 3) | 1);
        this.f3562a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d10).array());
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
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return this;
            }
            g((e(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f3558f);
            g(bytes.length);
            this.f3562a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                b(cVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                f(f3561i, cVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            a(cVar, ((Double) obj).doubleValue(), z10);
            return this;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (!z10 || fFloatValue != 0.0f) {
                g((e(cVar) << 3) | 5);
                this.f3562a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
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
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z10 && bArr.length == 0) {
                return this;
            }
            g((e(cVar) << 3) | 2);
            g(bArr.length);
            this.f3562a.write(bArr);
            return this;
        }
        G7.d dVar = (G7.d) this.f3563b.get(obj.getClass());
        if (dVar != null) {
            f(dVar, cVar, obj, z10);
            return this;
        }
        G7.f fVar = (G7.f) this.f3564c.get(obj.getClass());
        if (fVar != null) {
            C0766m c0766m = this.f3566e;
            c0766m.f3597a = false;
            c0766m.f3599c = cVar;
            c0766m.f3598b = z10;
            fVar.encode(obj, c0766m);
            return this;
        }
        if (obj instanceof InterfaceC0718f) {
            c(cVar, ((InterfaceC0718f) obj).zza(), true);
            return this;
        }
        if (obj instanceof Enum) {
            c(cVar, ((Enum) obj).ordinal(), true);
            return this;
        }
        f(this.f3565d, cVar, obj, z10);
        return this;
    }

    public final void c(@NonNull G7.c cVar, int i10, boolean z10) {
        if (z10 && i10 == 0) {
            return;
        }
        InterfaceC0725g interfaceC0725g = (InterfaceC0725g) cVar.b(InterfaceC0725g.class);
        if (interfaceC0725g == null) {
            throw new G7.b("Field has no @Protobuf config");
        }
        zzah zzahVar = zzah.DEFAULT;
        C0697c c0697c = (C0697c) interfaceC0725g;
        int iOrdinal = c0697c.f3532c.ordinal();
        int i11 = c0697c.f3531b;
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
            this.f3562a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i10).array());
        }
    }

    public final void d(@NonNull G7.c cVar, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return;
        }
        InterfaceC0725g interfaceC0725g = (InterfaceC0725g) cVar.b(InterfaceC0725g.class);
        if (interfaceC0725g == null) {
            throw new G7.b("Field has no @Protobuf config");
        }
        zzah zzahVar = zzah.DEFAULT;
        C0697c c0697c = (C0697c) interfaceC0725g;
        int iOrdinal = c0697c.f3532c.ordinal();
        int i10 = c0697c.f3531b;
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
            this.f3562a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j10).array());
        }
    }

    public final void f(G7.d dVar, G7.c cVar, Object obj, boolean z10) throws IOException {
        C0711e c0711e = new C0711e();
        try {
            OutputStream outputStream = this.f3562a;
            this.f3562a = c0711e;
            try {
                dVar.encode(obj, this);
                this.f3562a = outputStream;
                long j10 = c0711e.f3541a;
                c0711e.close();
                if (z10 && j10 == 0) {
                    return;
                }
                g((e(cVar) << 3) | 2);
                h(j10);
                dVar.encode(obj, this);
            } catch (Throwable th) {
                this.f3562a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c0711e.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final void g(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f3562a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f3562a.write(i10 & 127);
    }

    public final void h(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f3562a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f3562a.write(((int) j10) & 127);
    }
}
