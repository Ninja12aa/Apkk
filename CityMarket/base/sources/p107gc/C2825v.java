package p107gc;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import p183l7.i;

/* JADX INFO: renamed from: gc.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2825v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f28435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f28437c;

    public C2825v(InputStream inputStream) {
        this(inputStream, C2849z.b(inputStream));
    }

    public C2825v(InputStream inputStream, int i10) {
        this.f28435a = inputStream;
        this.f28436b = i10;
        this.f28437c = new byte[11][];
    }

    public final A a(int i10, boolean z10) {
        InputStream inputStream = this.f28435a;
        if (!z10) {
            return new C(false, i10, new R4(((C2744h1) inputStream).c()));
        }
        B3 b3C = c();
        boolean z11 = inputStream instanceof C2838x0;
        Vector vector = b3C.f27639a;
        if (z11) {
            if (vector.size() == 1) {
                return new D4(true, i10, b3C.a(0));
            }
            Z3 z12 = C3.f27643a;
            return new D4(false, i10, vector.size() < 1 ? C3.f27643a : new Z3(b3C));
        }
        if (vector.size() == 1) {
            return new C(true, i10, b3C.a(0));
        }
        C2706b c2706b = C2705a4.f28137a;
        return new C(false, i10, vector.size() < 1 ? C2705a4.f28137a : new C2832w0(b3C));
    }

    public final InterfaceC2823u3 b() throws IOException {
        InputStream inputStream = this.f28435a;
        int i10 = inputStream.read();
        if (i10 == -1) {
            return null;
        }
        if (inputStream instanceof C2838x0) {
            ((C2838x0) inputStream).c(false);
        }
        int iK = C2729e4.k(inputStream, i10);
        boolean z10 = (i10 & 32) != 0;
        int i11 = this.f28436b;
        int iA = C2729e4.a(inputStream, i11);
        if (iA < 0) {
            if (!z10) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            C2825v c2825v = new C2825v(new C2838x0(inputStream, i11), i11);
            if ((i10 & 64) != 0) {
                return new C2829v3(iK, c2825v);
            }
            if ((i10 & 128) != 0) {
                return new J4(true, iK, c2825v);
            }
            if (iK == 4) {
                return new S3(c2825v);
            }
            if (iK == 8) {
                return new T3(c2825v);
            }
            if (iK == 16) {
                return new C2735f4(c2825v);
            }
            if (iK == 17) {
                return new C2830v4(c2825v);
            }
            throw new R3("unknown BER object encountered: 0x" + Integer.toHexString(iK));
        }
        C2744h1 c2744h1 = new C2744h1(inputStream, iA);
        if ((i10 & 64) != 0) {
            return new C2788o3(z10, iK, c2744h1.c());
        }
        if ((i10 & 128) != 0) {
            return new J4(z10, iK, new C2825v(c2744h1));
        }
        if (!z10) {
            if (iK == 4) {
                return new Y4(c2744h1);
            }
            try {
                return C2729e4.e(iK, c2744h1, this.f28437c);
            } catch (IllegalArgumentException e10) {
                throw new R3("corrupted stream detected", e10);
            }
        }
        if (iK == 4) {
            return new S3(new C2825v(c2744h1));
        }
        if (iK == 8) {
            return new T3(new C2825v(c2744h1));
        }
        if (iK == 16) {
            return new C2742h(new C2825v(c2744h1));
        }
        if (iK == 17) {
            return new r(new C2825v(c2744h1));
        }
        throw new IOException(i.h("unknown tag ", iK, " encountered"));
    }

    public final B3 c() {
        B3 b10 = new B3();
        while (true) {
            InterfaceC2823u3 interfaceC2823u3B = b();
            if (interfaceC2823u3B == null) {
                return b10;
            }
            b10.b(interfaceC2823u3B instanceof InterfaceC2802r0 ? ((InterfaceC2802r0) interfaceC2823u3B).a() : interfaceC2823u3B.c());
        }
    }
}
