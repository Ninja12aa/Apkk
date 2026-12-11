package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import B.AbstractC0020i;
import X2.AbstractC0221b4;
import androidx.datastore.preferences.protobuf.C0621d;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import u.AbstractC1781v;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.j5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1096j5 implements Iterable, Serializable {

    /* renamed from: T, reason: collision with root package name */
    public static final C1088i5 f7893T = new C1088i5(F5.f7707b);

    /* renamed from: S, reason: collision with root package name */
    public int f7894S;

    static {
        int i5 = AbstractC1048d5.f7856a;
    }

    public static int f(int i5, int i6, int i7) {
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

    public static C1088i5 i(byte[] bArr, int i5, int i6) {
        f(i5, i5 + i6, bArr.length);
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        return new C1088i5(bArr2);
    }

    public abstract byte a(int i5);

    public abstract byte b(int i5);

    public abstract int c();

    public final int hashCode() {
        int i5 = this.f7894S;
        if (i5 != 0) {
            return i5;
        }
        int c6 = c();
        C1088i5 c1088i5 = (C1088i5) this;
        int i6 = c6;
        for (int i7 = 0; i7 < c6; i7++) {
            i6 = (i6 * 31) + c1088i5.f7885U[i7];
        }
        if (i6 == 0) {
            i6 = 1;
        }
        this.f7894S = i6;
        return i6;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0621d(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int c6 = c();
        if (c() <= 50) {
            concat = AbstractC0221b4.a(this);
        } else {
            C1088i5 c1088i5 = (C1088i5) this;
            int f6 = f(0, 47, c1088i5.c());
            concat = AbstractC0221b4.a(f6 == 0 ? f7893T : new C1072g5(c1088i5.f7885U, f6)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(c6);
        sb.append(" contents=\"");
        return AbstractC0020i.m(sb, concat, "\">");
    }
}
