package com.google.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.google.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0626i implements Iterable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final C0625h f11359b = new C0625h(D.f11275b);

    /* renamed from: c, reason: collision with root package name */
    public static final C0621e f11360c;
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    public int f11361a;

    static {
        f11360c = AbstractC0617c.a() ? new C0621e(1) : new C0621e(0);
    }

    public static int v(int i9, int i10, int i11) {
        int i12 = i10 - i9;
        if ((i9 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException(U4.e.g("Beginning index: ", i9, " < 0"));
        }
        if (i10 < i9) {
            throw new IndexOutOfBoundsException(U4.e.f("Beginning index larger than ending index: ", i9, i10, ", "));
        }
        throw new IndexOutOfBoundsException(U4.e.f("End index: ", i10, i11, " >= "));
    }

    public static C0625h w(byte[] bArr, int i9, int i10) {
        byte[] copyOfRange;
        v(i9, i9 + i10, bArr.length);
        switch (f11360c.f11345a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i9, i10 + i9);
                break;
            default:
                copyOfRange = new byte[i10];
                System.arraycopy(bArr, i9, copyOfRange, 0, i10);
                break;
        }
        return new C0625h(copyOfRange);
    }

    public final int hashCode() {
        int i9 = this.f11361a;
        if (i9 != 0) {
            return i9;
        }
        int size = size();
        C0625h c0625h = (C0625h) this;
        int y8 = c0625h.y();
        int i10 = size;
        for (int i11 = y8; i11 < y8 + size; i11++) {
            i10 = (i10 * 31) + c0625h.f11358d[i11];
        }
        if (i10 == 0) {
            i10 = 1;
        }
        this.f11361a = i10;
        return i10;
    }

    public abstract byte i(int i9);

    public abstract int size();

    public final String toString() {
        C0625h c0623f;
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = j0.o(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            C0625h c0625h = (C0625h) this;
            int v9 = v(0, 47, c0625h.size());
            if (v9 == 0) {
                c0623f = f11359b;
            } else {
                c0623f = new C0623f(c0625h.f11358d, c0625h.y(), v9);
            }
            sb2.append(j0.o(c0623f));
            sb2.append("...");
            sb = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("<ByteString@");
        sb3.append(hexString);
        sb3.append(" size=");
        sb3.append(size);
        sb3.append(" contents=\"");
        return B2.v.n(sb3, sb, "\">");
    }

    public abstract byte x(int i9);
}
