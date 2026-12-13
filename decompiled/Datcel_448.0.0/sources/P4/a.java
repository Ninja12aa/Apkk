package P4;

import java.util.Arrays;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f5316a;

    public a(byte[] bArr, int i9) {
        byte[] bArr2 = new byte[i9];
        this.f5316a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i9);
    }

    public static a a(byte[] bArr) {
        if (bArr != null) {
            return new a(bArr, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(((a) obj).f5316a, this.f5316a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5316a);
    }

    public final String toString() {
        return "Bytes(" + AbstractC1404c.i(this.f5316a) + ")";
    }
}
