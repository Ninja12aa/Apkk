package okhttp3.internal.publicsuffix;

import aa.g;
import aa.k;
import com.medallia.digital.mobilesdk.j3;
import fb.m;
import ga.d;
import ga.l;
import ha.r;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kb.h;
import kb.q;
import n9.u;
import o9.n;
import o9.o;
import o9.w;
import wa.c;

/* loaded from: classes3.dex */
public final class PublicSuffixDatabase {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f32429a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private final CountDownLatch f32430b = new CountDownLatch(1);

    /* renamed from: c, reason: collision with root package name */
    private byte[] f32431c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f32432d;

    /* renamed from: h, reason: collision with root package name */
    public static final a f32428h = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f32425e = {(byte) 42};

    /* renamed from: f, reason: collision with root package name */
    private static final List f32426f = n.d("*");

    /* renamed from: g, reason: collision with root package name */
    private static final PublicSuffixDatabase f32427g = new PublicSuffixDatabase();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(byte[] bArr, byte[][] bArr2, int i10) {
            int i11;
            int b10;
            boolean z10;
            int b11;
            int length = bArr.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = (i12 + length) / 2;
                while (i13 > -1 && bArr[i13] != ((byte) 10)) {
                    i13--;
                }
                int i14 = i13 + 1;
                int i15 = 1;
                while (true) {
                    i11 = i14 + i15;
                    if (bArr[i11] == ((byte) 10)) {
                        break;
                    }
                    i15++;
                }
                int i16 = i11 - i14;
                int i17 = i10;
                boolean z11 = false;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (z11) {
                        b10 = 46;
                        z10 = false;
                    } else {
                        boolean z12 = z11;
                        b10 = c.b(bArr2[i17][i18], j3.f23711c);
                        z10 = z12;
                    }
                    b11 = b10 - c.b(bArr[i14 + i19], j3.f23711c);
                    if (b11 != 0) {
                        break;
                    }
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (bArr2[i17].length != i18) {
                        z11 = z10;
                    } else {
                        if (i17 == bArr2.length - 1) {
                            break;
                        }
                        i17++;
                        z11 = true;
                        i18 = -1;
                    }
                }
                if (b11 >= 0) {
                    if (b11 <= 0) {
                        int i20 = i16 - i19;
                        int length2 = bArr2[i17].length - i18;
                        int length3 = bArr2.length;
                        for (int i21 = i17 + 1; i21 < length3; i21++) {
                            length2 += bArr2[i21].length;
                        }
                        if (length2 >= i20) {
                            if (length2 <= i20) {
                                Charset charset = StandardCharsets.UTF_8;
                                k.e(charset, "UTF_8");
                                return new String(bArr, i14, i16, charset);
                            }
                        }
                    }
                    i12 = i11 + 1;
                }
                length = i13;
            }
            return null;
        }

        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.f32427g;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
    
        r4 = ha.r.p0(r8, new char[]{'.'}, false, 0, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fc, code lost:
    
        r1 = ha.r.p0(r5, new char[]{'.'}, false, 0, 6, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List b(List list) {
        String str;
        String str2;
        String str3;
        List h10;
        List h11;
        List p02;
        if (this.f32429a.get() || !this.f32429a.compareAndSet(false, true)) {
            try {
                this.f32430b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            e();
        }
        if (!(this.f32431c != null)) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 < size; i10++) {
            String str4 = (String) list.get(i10);
            Charset charset = StandardCharsets.UTF_8;
            k.e(charset, "UTF_8");
            if (str4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str4.getBytes(charset);
            k.e(bytes, "(this as java.lang.String).getBytes(charset)");
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            str = null;
            if (i11 >= size) {
                str2 = null;
                break;
            }
            a aVar = f32428h;
            byte[] bArr2 = this.f32431c;
            if (bArr2 == null) {
                k.s("publicSuffixListBytes");
            }
            str2 = aVar.b(bArr2, bArr, i11);
            if (str2 != null) {
                break;
            }
            i11++;
        }
        if (size > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i12 = 0; i12 < length; i12++) {
                bArr3[i12] = f32425e;
                a aVar2 = f32428h;
                byte[] bArr4 = this.f32431c;
                if (bArr4 == null) {
                    k.s("publicSuffixListBytes");
                }
                String b10 = aVar2.b(bArr4, bArr3, i12);
                if (b10 != null) {
                    str3 = b10;
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            int i13 = size - 1;
            int i14 = 0;
            while (true) {
                if (i14 >= i13) {
                    break;
                }
                a aVar3 = f32428h;
                byte[] bArr5 = this.f32432d;
                if (bArr5 == null) {
                    k.s("publicSuffixExceptionListBytes");
                }
                String b11 = aVar3.b(bArr5, bArr, i14);
                if (b11 != null) {
                    str = b11;
                    break;
                }
                i14++;
            }
        }
        if (str != null) {
            p02 = r.p0('!' + str, new char[]{'.'}, false, 0, 6, null);
            return p02;
        }
        if (str2 == null && str3 == null) {
            return f32426f;
        }
        if (str2 == null || h10 == null) {
            h10 = o.h();
        }
        if (str3 == null || h11 == null) {
            h11 = o.h();
        }
        return h10.size() > h11.size() ? h10 : h11;
    }

    private final void d() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        h d10 = q.d(new kb.n(q.k(resourceAsStream)));
        try {
            byte[] A0 = d10.A0(d10.readInt());
            byte[] A02 = d10.A0(d10.readInt());
            u uVar = u.f31761a;
            x9.c.a(d10, null);
            synchronized (this) {
                k.c(A0);
                this.f32431c = A0;
                k.c(A02);
                this.f32432d = A02;
            }
            this.f32430b.countDown();
        } finally {
        }
    }

    private final void e() {
        boolean z10 = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z10 = true;
                } catch (IOException e10) {
                    m.f27882c.g().k("Failed to read public suffix list", 5, e10);
                    if (z10) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private final List f(String str) {
        List p02;
        Object I;
        List A;
        p02 = r.p0(str, new char[]{'.'}, false, 0, 6, null);
        I = w.I(p02);
        if (!k.a((String) I, "")) {
            return p02;
        }
        A = w.A(p02, 1);
        return A;
    }

    public final String c(String str) {
        d z10;
        d f10;
        String i10;
        k.f(str, "domain");
        String unicode = IDN.toUnicode(str);
        k.e(unicode, "unicodeDomain");
        List f11 = f(unicode);
        List b10 = b(f11);
        if (f11.size() == b10.size() && ((String) b10.get(0)).charAt(0) != '!') {
            return null;
        }
        char charAt = ((String) b10.get(0)).charAt(0);
        int size = f11.size();
        int size2 = b10.size();
        if (charAt != '!') {
            size2++;
        }
        int i11 = size - size2;
        z10 = w.z(f(str));
        f10 = l.f(z10, i11);
        i10 = l.i(f10, ".", null, null, 0, null, null, 62, null);
        return i10;
    }
}
