package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.google.crypto.tink.shaded.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0593i implements Iterable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final C0592h f10868b = new C0592h(B.f10793b);

    /* renamed from: c, reason: collision with root package name */
    public static final C0590f f10869c;

    /* renamed from: a, reason: collision with root package name */
    public int f10870a;

    static {
        f10869c = AbstractC0587c.a() ? new C0590f(1) : new C0590f(0);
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

    public static C0592h w(byte[] bArr, int i9, int i10) {
        byte[] copyOfRange;
        v(i9, i9 + i10, bArr.length);
        switch (f10869c.f10858a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i9, i10 + i9);
                break;
            default:
                copyOfRange = new byte[i10];
                System.arraycopy(bArr, i9, copyOfRange, 0, i10);
                break;
        }
        return new C0592h(copyOfRange);
    }

    public final int hashCode() {
        int i9 = this.f10870a;
        if (i9 != 0) {
            return i9;
        }
        int size = size();
        C0592h c0592h = (C0592h) this;
        int z8 = c0592h.z();
        int i10 = size;
        for (int i11 = z8; i11 < z8 + size; i11++) {
            i10 = (i10 * 31) + c0592h.f10867d[i11];
        }
        if (i10 == 0) {
            i10 = 1;
        }
        this.f10870a = i10;
        return i10;
    }

    public abstract byte i(int i9);

    public abstract int size();

    public final String toString() {
        C0592h c0591g;
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = P7.i.g(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            C0592h c0592h = (C0592h) this;
            int v9 = v(0, 47, c0592h.size());
            if (v9 == 0) {
                c0591g = f10868b;
            } else {
                c0591g = new C0591g(c0592h.f10867d, c0592h.z(), v9);
            }
            sb2.append(P7.i.g(c0591g));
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

    public abstract void x(byte[] bArr, int i9);

    public final byte[] y() {
        int size = size();
        if (size == 0) {
            return B.f10793b;
        }
        byte[] bArr = new byte[size];
        x(bArr, size);
        return bArr;
    }
}
