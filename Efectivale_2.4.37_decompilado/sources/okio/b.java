package okio;

import com.onesignal.NotificationBundleProcessor;
import okio.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final e.a f14160a = new e.a();

    /* renamed from: b, reason: collision with root package name */
    private static final int f14161b = -1234567890;

    public static final boolean a(byte[] bArr, int i6, byte[] bArr2, int i7, int i8) {
        s5.h.f(bArr, NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY);
        s5.h.f(bArr2, "b");
        for (int i9 = 0; i9 < i8; i9++) {
            if (bArr[i9 + i6] != bArr2[i9 + i7]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j6, long j7, long j8) {
        if ((j7 | j8) >= 0 && j7 <= j6 && j6 - j7 >= j8) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("size=" + j6 + " offset=" + j7 + " byteCount=" + j8);
    }

    public static final int c() {
        return f14161b;
    }

    public static final e.a d() {
        return f14160a;
    }

    public static final int e(f fVar, int i6) {
        s5.h.f(fVar, "<this>");
        if (i6 == f14161b) {
            return fVar.z();
        }
        return i6;
    }

    public static final int f(byte[] bArr, int i6) {
        s5.h.f(bArr, "<this>");
        if (i6 == f14161b) {
            return bArr.length;
        }
        return i6;
    }

    public static final e.a g(e.a aVar) {
        s5.h.f(aVar, "unsafeCursor");
        if (aVar == f14160a) {
            return new e.a();
        }
        return aVar;
    }

    public static final int h(int i6) {
        return ((i6 & 255) << 24) | (((-16777216) & i6) >>> 24) | ((16711680 & i6) >>> 8) | ((65280 & i6) << 8);
    }

    public static final long i(long j6) {
        return ((j6 & 255) << 56) | (((-72057594037927936L) & j6) >>> 56) | ((71776119061217280L & j6) >>> 40) | ((280375465082880L & j6) >>> 24) | ((1095216660480L & j6) >>> 8) | ((4278190080L & j6) << 8) | ((16711680 & j6) << 24) | ((65280 & j6) << 40);
    }

    public static final short j(short s6) {
        return (short) (((s6 & 255) << 8) | ((65280 & s6) >>> 8));
    }

    public static final String k(byte b7) {
        return kotlin.text.l.n(new char[]{c6.b.d()[(b7 >> 4) & 15], c6.b.d()[b7 & 15]});
    }

    public static final String l(int i6) {
        if (i6 == 0) {
            return "0";
        }
        int i7 = 0;
        char[] cArr = {c6.b.d()[(i6 >> 28) & 15], c6.b.d()[(i6 >> 24) & 15], c6.b.d()[(i6 >> 20) & 15], c6.b.d()[(i6 >> 16) & 15], c6.b.d()[(i6 >> 12) & 15], c6.b.d()[(i6 >> 8) & 15], c6.b.d()[(i6 >> 4) & 15], c6.b.d()[i6 & 15]};
        while (i7 < 8 && cArr[i7] == '0') {
            i7++;
        }
        return kotlin.text.l.o(cArr, i7, 8);
    }
}
