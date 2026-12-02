package s3;

import O2.AbstractC0411z7;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1668a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f12805a;

    public C1668a(byte[] bArr, int i6) {
        byte[] bArr2 = new byte[i6];
        this.f12805a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i6);
    }

    public static C1668a a(byte[] bArr) {
        if (bArr != null) {
            return new C1668a(bArr, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1668a)) {
            return false;
        }
        return Arrays.equals(((C1668a) obj).f12805a, this.f12805a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12805a);
    }

    public final String toString() {
        return "Bytes(" + AbstractC0411z7.b(this.f12805a) + ")";
    }
}
