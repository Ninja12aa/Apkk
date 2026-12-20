package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1754m1 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1737l1 f18152b = new C1737l1(W1.f17788a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18153a = 0;

    static {
        int i10 = C1585c1.f17929a;
    }

    public static C1737l1 i(int i10, int i11, byte[] bArr) {
        try {
            return p(i10, i11, bArr);
        } catch (C1603d2 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    public static C1737l1 p(int i10, int i11, byte[] bArr) {
        if (i11 == 0) {
            return f18152b;
        }
        s(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C1737l1(bArr2);
    }

    public static int s(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 21);
            sb2.append("Beginning index: ");
            sb2.append(i10);
            sb2.append(" < 0");
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < i10) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 44 + String.valueOf(i11).length());
            sb3.append("Beginning index larger than ending index: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(i11).length() + 15 + String.valueOf(i12).length());
        sb4.append("End index: ");
        sb4.append(i11);
        sb4.append(" >= ");
        sb4.append(i12);
        throw new IndexOutOfBoundsException(sb4.toString());
    }

    public static /* synthetic */ boolean t(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = i10 + i12;
        s(i10, i13, bArr.length);
        s(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public abstract byte b(int i10);

    public abstract int c();

    public abstract AbstractC1720k1 d(int i10, int i11);

    public abstract void e(int i10, byte[] bArr);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1754m1)) {
            return false;
        }
        AbstractC1754m1 abstractC1754m1 = (AbstractC1754m1) obj;
        int iC = c();
        if (iC != abstractC1754m1.c()) {
            return false;
        }
        if (iC == 0) {
            return true;
        }
        int i10 = this.f18153a;
        int i11 = abstractC1754m1.f18153a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return g(abstractC1754m1);
        }
        return false;
    }

    public abstract void f(AbstractC1923w1 abstractC1923w1);

    public abstract boolean g(AbstractC1754m1 abstractC1754m1);

    public abstract int h(int i10, int i11);

    public final int hashCode() {
        int iH = this.f18153a;
        if (iH == 0) {
            int iC = c();
            iH = h(iC, iC);
            if (iH == 0) {
                iH = 1;
            }
            this.f18153a = iH;
        }
        return iH;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1670h1(this);
    }

    public final byte[] q() {
        int iC = c();
        if (iC == 0) {
            return W1.f17788a;
        }
        byte[] bArr = new byte[iC];
        e(iC, bArr);
        return bArr;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iC = c();
        if (c() <= 50) {
            String[] strArr = J2.f17496a;
            strConcat = J2.a(q());
        } else {
            AbstractC1720k1 abstractC1720k1D = d(0, 47);
            String[] strArr2 = J2.f17496a;
            strConcat = J2.a(abstractC1720k1D.q()).concat("...");
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iC);
        sb2.append(" contents=\"");
        return p246p8.a.h(strConcat, "\">", sb2);
    }
}
