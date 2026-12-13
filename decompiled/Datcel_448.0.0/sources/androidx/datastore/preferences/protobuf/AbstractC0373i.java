package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import o4.AbstractC1032b;

/* renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0373i implements Iterable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final C0372h f8956b = new C0372h(AbstractC0389z.f9031b);

    /* renamed from: c, reason: collision with root package name */
    public static final C0369e f8957c;
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    public int f8958a;

    static {
        f8957c = AbstractC0367c.a() ? new C0369e(1) : new C0369e(0);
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

    public static C0372h w(byte[] bArr, int i9, int i10) {
        byte[] copyOfRange;
        v(i9, i9 + i10, bArr.length);
        switch (f8957c.f8945a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i9, i10 + i9);
                break;
            default:
                copyOfRange = new byte[i10];
                System.arraycopy(bArr, i9, copyOfRange, 0, i10);
                break;
        }
        return new C0372h(copyOfRange);
    }

    public final int hashCode() {
        int i9 = this.f8958a;
        if (i9 != 0) {
            return i9;
        }
        int size = size();
        C0372h c0372h = (C0372h) this;
        int z8 = c0372h.z();
        int i10 = size;
        for (int i11 = z8; i11 < z8 + size; i11++) {
            i10 = (i10 * 31) + c0372h.f8954d[i11];
        }
        if (i10 == 0) {
            i10 = 1;
        }
        this.f8958a = i10;
        return i10;
    }

    public abstract byte i(int i9);

    public abstract int size();

    public final String toString() {
        C0372h c0370f;
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = AbstractC1032b.r(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            C0372h c0372h = (C0372h) this;
            int v9 = v(0, 47, c0372h.size());
            if (v9 == 0) {
                c0370f = f8956b;
            } else {
                c0370f = new C0370f(c0372h.f8954d, c0372h.z(), v9);
            }
            sb2.append(AbstractC1032b.r(c0370f));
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

    public abstract byte y(int i9);
}
