package e3;

import O2.AbstractC0411z7;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements Comparable {

    /* renamed from: H, reason: collision with root package name */
    public final byte[] f7348H;

    public q(byte[] bArr) {
        this.f7348H = Arrays.copyOf(bArr, bArr.length);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q qVar = (q) obj;
        byte[] bArr = this.f7348H;
        int length = bArr.length;
        byte[] bArr2 = qVar.f7348H;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i6 = 0; i6 < bArr.length; i6++) {
            byte b6 = bArr[i6];
            byte b7 = qVar.f7348H[i6];
            if (b6 != b7) {
                return b6 - b7;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        return Arrays.equals(this.f7348H, ((q) obj).f7348H);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7348H);
    }

    public final String toString() {
        return AbstractC0411z7.b(this.f7348H);
    }
}
