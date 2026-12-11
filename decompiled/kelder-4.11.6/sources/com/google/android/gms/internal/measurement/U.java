package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import androidx.datastore.preferences.protobuf.C0621d;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class U implements Iterable, Serializable {

    /* renamed from: T, reason: collision with root package name */
    public static final T f7135T = new T(AbstractC0938r0.f7526a);

    /* renamed from: S, reason: collision with root package name */
    public int f7136S;

    static {
        int i5 = O.f7054a;
    }

    public static T o(byte[] bArr, int i5, int i6) {
        try {
            return p(bArr, i5, i6);
        } catch (C0974v0 e6) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e6);
        }
    }

    public static T p(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return f7135T;
        }
        r(i5, i5 + i6, bArr.length);
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        return new T(bArr2);
    }

    public static int r(int i5, int i6, int i7) {
        int i8 = i6 - i5;
        if ((i5 | i6 | i8 | (i7 - i6)) >= 0) {
            return i8;
        }
        if (i5 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i5);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i6 < i5) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 44 + String.valueOf(i6).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i5);
            sb2.append(", ");
            sb2.append(i6);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i6).length() + 15 + String.valueOf(i7).length());
        sb3.append("End index: ");
        sb3.append(i6);
        sb3.append(" >= ");
        sb3.append(i7);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean s(int i5, int i6, int i7, byte[] bArr, byte[] bArr2) {
        int i8 = i5 + i7;
        r(i5, i8, bArr.length);
        r(i6, i7 + i6, bArr2.length);
        while (i5 < i8) {
            if (bArr[i5] != bArr2[i6]) {
                return false;
            }
            i5++;
            i6++;
        }
        return true;
    }

    public abstract byte a(int i5);

    public abstract int b();

    public abstract S c(int i5, int i6);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u3 = (U) obj;
        int b2 = b();
        if (b2 != u3.b()) {
            return false;
        }
        if (b2 == 0) {
            return true;
        }
        int i5 = this.f7136S;
        int i6 = u3.f7136S;
        if (i5 == 0 || i6 == 0 || i5 == i6) {
            return j(u3);
        }
        return false;
    }

    public abstract void f(byte[] bArr, int i5);

    public final int hashCode() {
        int i5 = this.f7136S;
        if (i5 == 0) {
            int b2 = b();
            i5 = l(b2, b2);
            if (i5 == 0) {
                i5 = 1;
            }
            this.f7136S = i5;
        }
        return i5;
    }

    public abstract void i(AbstractC0773a0 abstractC0773a0);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0621d(this);
    }

    public abstract boolean j(U u3);

    public abstract int l(int i5, int i6);

    public final byte[] q() {
        int b2 = b();
        if (b2 == 0) {
            return AbstractC0938r0.f7526a;
        }
        byte[] bArr = new byte[b2];
        f(bArr, b2);
        return bArr;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int b2 = b();
        String d4 = b() <= 50 ? AbstractC0842h.d(q()) : AbstractC0842h.d(c(0, 47).q()).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(b2);
        sb.append(" contents=\"");
        return AbstractC0020i.m(sb, d4, "\">");
    }
}
