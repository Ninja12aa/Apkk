package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;
import O2.AbstractC0321q6;
import androidx.datastore.preferences.protobuf.C0681d;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class G implements Iterable, Serializable {

    /* renamed from: M, reason: collision with root package name */
    public static final G f6563M = new G(O.f6574b);

    /* renamed from: H, reason: collision with root package name */
    public int f6564H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final byte[] f6565L;

    static {
        int i6 = C.f6552a;
    }

    public G(byte[] bArr) {
        bArr.getClass();
        this.f6565L = bArr;
    }

    public static int g(int i6, int i7, int i8) {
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

    public static G h(byte[] bArr, int i6, int i7) {
        g(i6, i6 + i7, bArr.length);
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return new G(bArr2);
    }

    public byte d(int i6) {
        return this.f6565L[i6];
    }

    public byte e(int i6) {
        return this.f6565L[i6];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof G) && f() == ((G) obj).f()) {
                if (f() != 0) {
                    if (obj instanceof G) {
                        G g6 = (G) obj;
                        int i6 = this.f6564H;
                        int i7 = g6.f6564H;
                        if (i6 == 0 || i7 == 0 || i6 == i7) {
                            int f2 = f();
                            if (f2 <= g6.f()) {
                                if (f2 <= g6.f()) {
                                    byte[] bArr = g6.f6565L;
                                    int i8 = 0;
                                    int i9 = 0;
                                    while (i8 < f2) {
                                        if (this.f6565L[i8] == bArr[i9]) {
                                            i8++;
                                            i9++;
                                        }
                                    }
                                    return true;
                                }
                                throw new IllegalArgumentException(AbstractC0025m0.h(f2, g6.f(), "Ran off end of other: 0, ", ", "));
                            }
                            throw new IllegalArgumentException("Length too large: " + f2 + f());
                        }
                    } else {
                        return obj.equals(this);
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public int f() {
        return this.f6565L.length;
    }

    public final int hashCode() {
        int i6 = this.f6564H;
        if (i6 == 0) {
            int f2 = f();
            int i7 = f2;
            for (int i8 = 0; i8 < f2; i8++) {
                i7 = (i7 * 31) + this.f6565L[i8];
            }
            if (i7 == 0) {
                i7 = 1;
            }
            this.f6564H = i7;
            return i7;
        }
        return i6;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0681d(this);
    }

    public final String toString() {
        G e5;
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int f2 = f();
        if (f() <= 50) {
            concat = AbstractC0321q6.a(this);
        } else {
            int g6 = g(0, 47, f());
            if (g6 == 0) {
                e5 = f6563M;
            } else {
                e5 = new E(this.f6565L, g6);
            }
            concat = AbstractC0321q6.a(e5).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(f2);
        sb.append(" contents=\"");
        return AbstractC0025m0.o(sb, concat, "\">");
    }
}
