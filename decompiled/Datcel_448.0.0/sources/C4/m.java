package C4;

import java.util.Arrays;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class m implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f1109a;

    public m(byte[] bArr) {
        this.f1109a = Arrays.copyOf(bArr, bArr.length);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        m mVar = (m) obj;
        byte[] bArr = this.f1109a;
        int length = bArr.length;
        byte[] bArr2 = mVar.f1109a;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i9 = 0; i9 < bArr.length; i9++) {
            byte b9 = bArr[i9];
            byte b10 = mVar.f1109a[i9];
            if (b9 != b10) {
                return b9 - b10;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return Arrays.equals(this.f1109a, ((m) obj).f1109a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1109a);
    }

    public final String toString() {
        return AbstractC1404c.i(this.f1109a);
    }
}
