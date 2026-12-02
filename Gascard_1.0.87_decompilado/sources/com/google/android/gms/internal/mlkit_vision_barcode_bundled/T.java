package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class T implements Iterable, Serializable {

    /* renamed from: L, reason: collision with root package name */
    public static final S f6768L = new S(AbstractC0851o0.f6880b);

    /* renamed from: H, reason: collision with root package name */
    public int f6769H = 0;

    static {
        int i6 = L.f6739a;
    }

    public static T f(Iterator it, int i6) {
        if (i6 > 0) {
            if (i6 == 1) {
                return (T) it.next();
            }
            int i7 = i6 >>> 1;
            T f2 = f(it, i7);
            T f6 = f(it, i6 - i7);
            if (Integer.MAX_VALUE - f2.g() >= f6.g()) {
                if (f6.g() == 0) {
                    return f2;
                }
                if (f2.g() == 0) {
                    return f6;
                }
                int g6 = f6.g() + f2.g();
                if (g6 < 128) {
                    int g7 = f2.g();
                    int g8 = f6.g();
                    int i8 = g7 + g8;
                    byte[] bArr = new byte[i8];
                    s(0, g7, f2.g());
                    s(0, g7, i8);
                    if (g7 > 0) {
                        f2.h(0, 0, g7, bArr);
                    }
                    s(0, g8, f6.g());
                    s(g7, i8, i8);
                    if (g8 > 0) {
                        f6.h(0, g7, g8, bArr);
                    }
                    return new S(bArr);
                }
                if (f2 instanceof I0) {
                    I0 i02 = (I0) f2;
                    T t6 = i02.f6733Q;
                    T t7 = i02.f6734X;
                    if (f6.g() + t7.g() < 128) {
                        int g9 = t7.g();
                        int g10 = f6.g();
                        int i9 = g9 + g10;
                        byte[] bArr2 = new byte[i9];
                        s(0, g9, t7.g());
                        s(0, g9, i9);
                        if (g9 > 0) {
                            t7.h(0, 0, g9, bArr2);
                        }
                        s(0, g10, f6.g());
                        s(g9, i9, i9);
                        if (g10 > 0) {
                            f6.h(0, g9, g10, bArr2);
                        }
                        return new I0(t6, new S(bArr2));
                    }
                    if (t6.i() > t7.i() && i02.f6736Z > f6.i()) {
                        return new I0(t6, new I0(t7, f6));
                    }
                }
                if (g6 >= I0.y(Math.max(f2.i(), f6.i()) + 1)) {
                    return new I0(f2, f6);
                }
                C0862u0 c0862u0 = new C0862u0(3);
                c0862u0.c(f2);
                c0862u0.c(f6);
                ArrayDeque arrayDeque = (ArrayDeque) c0862u0.f6906a;
                T t8 = (T) arrayDeque.pop();
                while (!arrayDeque.isEmpty()) {
                    t8 = new I0((T) arrayDeque.pop(), t8);
                }
                return t8;
            }
            throw new IllegalArgumentException(AbstractC0025m0.h(f2.g(), f6.g(), "ByteString would be too long: ", "+"));
        }
        throw new IllegalArgumentException(AbstractC0025m0.k("length (", i6, ") must be >= 1"));
    }

    public static int s(int i6, int i7, int i8) {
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

    public static S v(byte[] bArr, int i6, int i7) {
        s(i6, i6 + i7, bArr.length);
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return new S(bArr2);
    }

    public static T w(InputStream inputStream) {
        S v6;
        ArrayList arrayList = new ArrayList();
        int i6 = RecognitionOptions.QR_CODE;
        while (true) {
            byte[] bArr = new byte[i6];
            int i7 = 0;
            while (i7 < i6) {
                int read = inputStream.read(bArr, i7, i6 - i7);
                if (read == -1) {
                    break;
                }
                i7 += read;
            }
            if (i7 == 0) {
                v6 = null;
            } else {
                v6 = v(bArr, 0, i7);
            }
            if (v6 == null) {
                break;
            }
            arrayList.add(v6);
            i6 = Math.min(i6 + i6, 8192);
        }
        int size = arrayList.size();
        if (size == 0) {
            return f6768L;
        }
        return f(arrayList.iterator(), size);
    }

    public static void x(int i6, int i7) {
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC0025m0.i(i6, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC0025m0.h(i6, i7, "Index > length: ", ", "));
        }
    }

    public abstract byte d(int i6);

    public abstract byte e(int i6);

    public abstract int g();

    public abstract void h(int i6, int i7, int i8, byte[] bArr);

    public final int hashCode() {
        int i6 = this.f6769H;
        if (i6 == 0) {
            int g6 = g();
            i6 = k(g6, 0, g6);
            if (i6 == 0) {
                i6 = 1;
            }
            this.f6769H = i6;
        }
        return i6;
    }

    public abstract int i();

    public abstract boolean j();

    public abstract int k(int i6, int i7, int i8);

    public abstract int l(int i6, int i7, int i8);

    public abstract T m(int i6, int i7);

    public abstract String n(Charset charset);

    public abstract void p(U u6);

    public abstract boolean r();

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int g6 = g();
        if (g() <= 50) {
            concat = N.b(this);
        } else {
            concat = N.b(m(0, 47)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(g6);
        sb.append(" contents=\"");
        return AbstractC0025m0.o(sb, concat, "\">");
    }

    @Override // java.lang.Iterable
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public P iterator() {
        return new O(this);
    }
}
