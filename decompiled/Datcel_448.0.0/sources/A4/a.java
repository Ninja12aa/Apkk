package A4;

import java.io.Serializable;
import java.util.Arrays;
import u2.i;

/* loaded from: classes.dex */
public final class a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final a f111c = new a(new int[0]);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f112a;

    /* renamed from: b, reason: collision with root package name */
    public final int f113b;

    public a(int[] iArr) {
        int length = iArr.length;
        this.f112a = iArr;
        this.f113b = length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            int i9 = aVar.f113b;
            int i10 = this.f113b;
            if (i10 == i9) {
                for (int i11 = 0; i11 < i10; i11++) {
                    i.j(i11, i10);
                    int i12 = this.f112a[i11];
                    i.j(i11, aVar.f113b);
                    if (i12 == aVar.f112a[i11]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.f113b; i10++) {
            i9 = (i9 * 31) + this.f112a[i10];
        }
        return i9;
    }

    public Object readResolve() {
        return this.f113b == 0 ? f111c : this;
    }

    public final String toString() {
        int i9 = this.f113b;
        if (i9 == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i9 * 5);
        sb.append('[');
        int[] iArr = this.f112a;
        sb.append(iArr[0]);
        for (int i10 = 1; i10 < i9; i10++) {
            sb.append(", ");
            sb.append(iArr[i10]);
        }
        sb.append(']');
        return sb.toString();
    }

    public Object writeReplace() {
        int[] iArr = this.f112a;
        int length = iArr.length;
        int i9 = this.f113b;
        return i9 < length ? new a(Arrays.copyOfRange(iArr, 0, i9)) : this;
    }
}
