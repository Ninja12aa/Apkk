package androidx.datastore.preferences.protobuf;

import B.AbstractC0020i;
import X2.M3;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import u.AbstractC1781v;

/* renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0626i implements Iterable, Serializable {

    /* renamed from: T, reason: collision with root package name */
    public static final C0625h f5737T = new C0625h(A.f5645b);

    /* renamed from: U, reason: collision with root package name */
    public static final C0622e f5738U;
    private static final long serialVersionUID = 1;

    /* renamed from: S, reason: collision with root package name */
    public int f5739S;

    static {
        f5738U = AbstractC0620c.a() ? new C0622e(1) : new C0622e(0);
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

    public static C0625h c(byte[] bArr, int i5, int i6) {
        byte[] copyOfRange;
        b(i5, i5 + i6, bArr.length);
        switch (f5738U.f5727a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i5, i6 + i5);
                break;
            default:
                copyOfRange = new byte[i6];
                System.arraycopy(bArr, i5, copyOfRange, 0, i6);
                break;
        }
        return new C0625h(copyOfRange);
    }

    public abstract byte a(int i5);

    public abstract void f(byte[] bArr, int i5);

    public final int hashCode() {
        int i5 = this.f5739S;
        if (i5 != 0) {
            return i5;
        }
        int size = size();
        C0625h c0625h = (C0625h) this;
        int j = c0625h.j();
        int i6 = size;
        for (int i7 = j; i7 < j + size; i7++) {
            i6 = (i6 * 31) + c0625h.f5736V[i7];
        }
        if (i6 == 0) {
            i6 = 1;
        }
        this.f5739S = i6;
        return i6;
    }

    public abstract byte i(int i5);

    public abstract int size();

    public final String toString() {
        C0625h c0623f;
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = M3.a(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            C0625h c0625h = (C0625h) this;
            int b2 = b(0, 47, c0625h.size());
            if (b2 == 0) {
                c0623f = f5737T;
            } else {
                c0623f = new C0623f(c0625h.f5736V, c0625h.j(), b2);
            }
            sb2.append(M3.a(c0623f));
            sb2.append("...");
            sb = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("<ByteString@");
        sb3.append(hexString);
        sb3.append(" size=");
        sb3.append(size);
        sb3.append(" contents=\"");
        return AbstractC0020i.m(sb3, sb, "\">");
    }
}
