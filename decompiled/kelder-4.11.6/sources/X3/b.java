package X3;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final a f4040a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f4041b;

    public b(a aVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f4040a = aVar;
        int length = iArr.length;
        int i5 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f4041b = iArr;
            return;
        }
        while (i5 < length && iArr[i5] == 0) {
            i5++;
        }
        if (i5 == length) {
            this.f4041b = new int[]{0};
            return;
        }
        int i6 = length - i5;
        int[] iArr2 = new int[i6];
        this.f4041b = iArr2;
        System.arraycopy(iArr, i5, iArr2, 0, i6);
    }

    public final b a(b bVar) {
        a aVar = bVar.f4040a;
        a aVar2 = this.f4040a;
        if (!aVar2.equals(aVar)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        int[] iArr = this.f4041b;
        if (iArr[0] == 0) {
            return bVar;
        }
        int[] iArr2 = bVar.f4041b;
        if (iArr2[0] == 0) {
            return this;
        }
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i5 = length; i5 < iArr.length; i5++) {
            iArr3[i5] = iArr2[i5 - length] ^ iArr[i5];
        }
        return new b(aVar2, iArr3);
    }

    public final int b() {
        return this.f4041b.length - 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int b2 = b(); b2 >= 0; b2--) {
            int[] iArr = this.f4041b;
            int i5 = iArr[(iArr.length - 1) - b2];
            if (i5 != 0) {
                if (i5 < 0) {
                    sb.append(" - ");
                    i5 = -i5;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b2 == 0 || i5 != 1) {
                    a aVar = this.f4040a;
                    if (i5 == 0) {
                        aVar.getClass();
                        throw new IllegalArgumentException();
                    }
                    int i6 = aVar.f4035b[i5];
                    if (i6 == 0) {
                        sb.append('1');
                    } else if (i6 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i6);
                    }
                }
                if (b2 != 0) {
                    if (b2 == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(b2);
                    }
                }
            }
        }
        return sb.toString();
    }
}
