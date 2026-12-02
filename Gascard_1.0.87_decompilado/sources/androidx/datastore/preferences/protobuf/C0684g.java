package androidx.datastore.preferences.protobuf;

import B.AbstractC0025m0;
import O2.AbstractC0191d6;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0684g implements Iterable, Serializable {

    /* renamed from: M, reason: collision with root package name */
    public static final C0684g f5905M = new C0684g(D.f5837b);

    /* renamed from: Q, reason: collision with root package name */
    public static final C0682e f5906Q;

    /* renamed from: H, reason: collision with root package name */
    public int f5907H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final byte[] f5908L;

    static {
        C0682e c0682e;
        if (AbstractC0680c.a()) {
            c0682e = new C0682e(1);
        } else {
            c0682e = new C0682e(0);
        }
        f5906Q = c0682e;
    }

    public C0684g(byte[] bArr) {
        bArr.getClass();
        this.f5908L = bArr;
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

    public static C0684g f(byte[] bArr, int i6, int i7) {
        byte[] copyOfRange;
        e(i6, i6 + i7, bArr.length);
        switch (f5906Q.f5893a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i6, i7 + i6);
                break;
            default:
                copyOfRange = new byte[i7];
                System.arraycopy(bArr, i6, copyOfRange, 0, i7);
                break;
        }
        return new C0684g(copyOfRange);
    }

    public byte d(int i6) {
        return this.f5908L[i6];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof C0684g) && size() == ((C0684g) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof C0684g) {
                        C0684g c0684g = (C0684g) obj;
                        int i6 = this.f5907H;
                        int i7 = c0684g.f5907H;
                        if (i6 == 0 || i7 == 0 || i6 == i7) {
                            int size = size();
                            if (size <= c0684g.size()) {
                                if (size <= c0684g.size()) {
                                    byte[] bArr = c0684g.f5908L;
                                    int h6 = h() + size;
                                    int h7 = h();
                                    int h8 = c0684g.h();
                                    while (h7 < h6) {
                                        if (this.f5908L[h7] != bArr[h8]) {
                                            return false;
                                        }
                                        h7++;
                                        h8++;
                                    }
                                    return true;
                                }
                                StringBuilder p6 = AbstractC0025m0.p("Ran off end of other: 0, ", size, ", ");
                                p6.append(c0684g.size());
                                throw new IllegalArgumentException(p6.toString());
                            }
                            throw new IllegalArgumentException("Length too large: " + size + size());
                        }
                        return false;
                    }
                    return obj.equals(this);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public void g(byte[] bArr, int i6) {
        System.arraycopy(this.f5908L, 0, bArr, 0, i6);
    }

    public int h() {
        return 0;
    }

    public final int hashCode() {
        int i6 = this.f5907H;
        if (i6 == 0) {
            int size = size();
            int h6 = h();
            int i7 = size;
            for (int i8 = h6; i8 < h6 + size; i8++) {
                i7 = (i7 * 31) + this.f5908L[i8];
            }
            if (i7 == 0) {
                i7 = 1;
            }
            this.f5907H = i7;
            return i7;
        }
        return i6;
    }

    public byte i(int i6) {
        return this.f5908L[i6];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0681d(this);
    }

    public int size() {
        return this.f5908L.length;
    }

    public final String toString() {
        C0684g c0683f;
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = AbstractC0191d6.a(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            int e5 = e(0, 47, size());
            if (e5 == 0) {
                c0683f = f5905M;
            } else {
                c0683f = new C0683f(this.f5908L, h(), e5);
            }
            sb2.append(AbstractC0191d6.a(c0683f));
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
