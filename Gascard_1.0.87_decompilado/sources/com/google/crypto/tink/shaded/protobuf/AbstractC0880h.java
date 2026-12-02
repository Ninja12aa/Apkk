package com.google.crypto.tink.shaded.protobuf;

import B.AbstractC0025m0;
import O2.AbstractC0410z6;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0880h implements Iterable, Serializable {

    /* renamed from: L, reason: collision with root package name */
    public static final C0879g f7017L = new C0879g(F.f6966b);

    /* renamed from: M, reason: collision with root package name */
    public static final C0877e f7018M;

    /* renamed from: H, reason: collision with root package name */
    public int f7019H;

    static {
        C0877e c0877e;
        if (AbstractC0875c.a()) {
            c0877e = new C0877e(1);
        } else {
            c0877e = new C0877e(0);
        }
        f7018M = c0877e;
    }

    public static int e(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) < 0) {
            if (i6 >= 0) {
                if (i7 < i6) {
                    throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, i7, "Beginning index larger than ending index: ", ", "));
                }
                throw new IndexOutOfBoundsException(AbstractC0025m0.h(i7, i8, "End index: ", " >= "));
            }
            throw new IndexOutOfBoundsException(AbstractC0025m0.k("Beginning index: ", i6, " < 0"));
        }
        return i9;
    }

    public static C0879g f(byte[] bArr, int i6, int i7) {
        byte[] copyOfRange;
        e(i6, i6 + i7, bArr.length);
        switch (f7018M.f7003a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i6, i7 + i6);
                break;
            default:
                copyOfRange = new byte[i7];
                System.arraycopy(bArr, i6, copyOfRange, 0, i7);
                break;
        }
        return new C0879g(copyOfRange);
    }

    public abstract byte d(int i6);

    public abstract void g(byte[] bArr, int i6);

    public final byte[] h() {
        int size = size();
        if (size == 0) {
            return F.f6966b;
        }
        byte[] bArr = new byte[size];
        g(bArr, size);
        return bArr;
    }

    public final int hashCode() {
        int i6 = this.f7019H;
        if (i6 == 0) {
            int size = size();
            C0879g c0879g = (C0879g) this;
            int i7 = c0879g.i();
            int i8 = size;
            for (int i9 = i7; i9 < i7 + size; i9++) {
                i8 = (i8 * 31) + c0879g.f7012Q[i9];
            }
            if (i8 == 0) {
                i8 = 1;
            }
            this.f7019H = i8;
            return i8;
        }
        return i6;
    }

    public abstract int size();

    public final String toString() {
        C0879g c0878f;
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = AbstractC0410z6.a(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            C0879g c0879g = (C0879g) this;
            int e5 = e(0, 47, c0879g.size());
            if (e5 == 0) {
                c0878f = f7017L;
            } else {
                c0878f = new C0878f(c0879g.f7012Q, c0879g.i(), e5);
            }
            sb2.append(AbstractC0410z6.a(c0878f));
            sb2.append("...");
            sb = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("<ByteString@");
        sb3.append(hexString);
        sb3.append(" size=");
        sb3.append(size);
        sb3.append(" contents=\"");
        return AbstractC0025m0.o(sb3, sb, "\">");
    }
}
