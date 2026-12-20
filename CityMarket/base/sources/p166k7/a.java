package p166k7;

import android.support.v4.media.session.c;
import java.util.Arrays;
import p150j7.k;

/* JADX INFO: compiled from: Bytes.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f31069a;

    private a(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f31069a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    public static a a(int i10, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("data must be non-null");
        }
        if (i10 > bArr.length) {
            i10 = bArr.length;
        }
        return new a(bArr, 0, i10);
    }

    public static a b(byte[] bArr) {
        if (bArr != null) {
            return a(bArr.length, bArr);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final byte[] c() {
        byte[] bArr = this.f31069a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(((a) obj).f31069a, this.f31069a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f31069a);
    }

    public final String toString() {
        return c.k("Bytes(", k.b(this.f31069a), ")");
    }
}
