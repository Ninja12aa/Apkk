package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import okio.Segment;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class H0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G0 f19146b = new G0(C2312q1.f19300b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19147a = 0;

    static {
        int i10 = C2335v0.f19341a;
    }

    public static void A(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 >= 0) {
                throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, i11, "Index > length: ", ", "));
            }
            throw new ArrayIndexOutOfBoundsException(Dc.a.k(i10, "Index < 0: "));
        }
    }

    public static H0 d(Iterator it, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(p183l7.i.h("length (", i10, ") must be >= 1"));
        }
        if (i10 == 1) {
            return (H0) it.next();
        }
        int i11 = i10 >>> 1;
        H0 h0D = d(it, i11);
        H0 h0D2 = d(it, i10 - i11);
        if (Integer.MAX_VALUE - h0D.e() >= h0D2.e()) {
            return C2258f2.C(h0D, h0D2);
        }
        throw new IllegalArgumentException(android.support.v4.media.session.c.e(h0D.e(), h0D2.e(), "ByteString would be too long: ", "+"));
    }

    public static int w(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(p183l7.i.h("Beginning index: ", i10, " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, i11, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i11, i12, "End index: ", " >= "));
    }

    public static G0 y(int i10, int i11, byte[] bArr) {
        w(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new G0(bArr2);
    }

    public static H0 z(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                int i11 = inputStream.read(bArr, i10, iMin - i10);
                if (i11 == -1) {
                    break;
                }
                i10 += i11;
            }
            G0 g0Y = i10 == 0 ? null : y(0, i10, bArr);
            if (g0Y == null) {
                break;
            }
            arrayList.add(g0Y);
            iMin = Math.min(iMin + iMin, Segment.SIZE);
        }
        int size = arrayList.size();
        return size == 0 ? f19146b : d(arrayList.iterator(), size);
    }

    public abstract byte b(int i10);

    public abstract byte c(int i10);

    public abstract int e();

    public abstract boolean equals(Object obj);

    public abstract void f(int i10, byte[] bArr, int i11, int i12);

    public abstract int g();

    public abstract boolean h();

    public final int hashCode() {
        int i10 = this.f19147a;
        if (i10 == 0) {
            int iE = e();
            i10 = i(iE, 0, iE);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f19147a = i10;
        }
        return i10;
    }

    public abstract int i(int i10, int i11, int i12);

    public abstract int p(int i10, int i11, int i12);

    public abstract H0 q(int i10, int i11);

    public abstract String s(Charset charset);

    public abstract void t(M0 m1);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iE = e();
        String strY = e() <= 50 ? B8.h.y(this) : B8.h.y(q(0, 47)).concat("...");
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iE);
        sb2.append(" contents=\"");
        return p246p8.a.h(strY, "\">", sb2);
    }

    public abstract boolean v();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public B0 iterator() {
        return new A0(this);
    }
}
