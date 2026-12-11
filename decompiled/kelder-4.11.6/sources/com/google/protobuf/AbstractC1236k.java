package com.google.protobuf;

import B.AbstractC0020i;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import u.AbstractC1781v;

/* renamed from: com.google.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1236k implements Iterable, Serializable {

    /* renamed from: T, reason: collision with root package name */
    public static final C1234j f8359T = new C1234j(V.f8301b);

    /* renamed from: U, reason: collision with root package name */
    public static final C1228g f8360U;
    private static final long serialVersionUID = 1;

    /* renamed from: S, reason: collision with root package name */
    public int f8361S;

    static {
        f8360U = AbstractC1224e.a() ? new C1228g(1) : new C1228g(0);
    }

    public static int b(int i5, int i6, int i7) {
        int i8 = i6 - i5;
        if ((i5 | i6 | i8 | (i7 - i6)) >= 0) {
            return i8;
        }
        if (i5 < 0) {
            throw new IndexOutOfBoundsException(AbstractC1781v.c(i5, "Beginning index: ", " < 0"));
        }
        if (i6 < i5) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i6, i7, "End index: ", " >= "));
    }

    public static C1234j c(byte[] bArr, int i5, int i6) {
        byte[] copyOfRange;
        b(i5, i5 + i6, bArr.length);
        switch (f8360U.f8346a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i5, i6 + i5);
                break;
            default:
                copyOfRange = new byte[i6];
                System.arraycopy(bArr, i5, copyOfRange, 0, i6);
                break;
        }
        return new C1234j(copyOfRange);
    }

    public static C1234j f(String str) {
        return new C1234j(str.getBytes(V.f8300a));
    }

    public abstract byte a(int i5);

    public final int hashCode() {
        int i5 = this.f8361S;
        if (i5 == 0) {
            int size = size();
            i5 = o(size, size);
            if (i5 == 0) {
                i5 = 1;
            }
            this.f8361S = i5;
        }
        return i5;
    }

    public abstract byte i(int i5);

    public abstract boolean j();

    public abstract AbstractC1244o l();

    public abstract int o(int i5, int i6);

    public abstract AbstractC1236k p(int i5);

    public abstract String q(Charset charset);

    public final String r() {
        return size() == 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : q(V.f8300a);
    }

    public abstract void s(AbstractC1251s abstractC1251s);

    public abstract int size();

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = F0.r(this);
        } else {
            str = F0.r(p(47)) + "...";
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return AbstractC0020i.m(sb, str, "\">");
    }
}
