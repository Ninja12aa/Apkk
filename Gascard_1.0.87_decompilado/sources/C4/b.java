package C4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final a f726a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f727b;

    public b(a aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f726a = aVar;
            int length = iArr.length;
            int i6 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i6 < length && iArr[i6] == 0) {
                    i6++;
                }
                if (i6 == length) {
                    this.f727b = new int[]{0};
                    return;
                }
                int i7 = length - i6;
                int[] iArr2 = new int[i7];
                this.f727b = iArr2;
                System.arraycopy(iArr, i6, iArr2, 0, i7);
                return;
            }
            this.f727b = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final b a(b bVar) {
        a aVar = bVar.f726a;
        a aVar2 = this.f726a;
        if (aVar2.equals(aVar)) {
            int[] iArr = this.f727b;
            if (iArr[0] == 0) {
                return bVar;
            }
            int[] iArr2 = bVar.f727b;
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
            for (int i6 = length; i6 < iArr.length; i6++) {
                iArr3[i6] = iArr2[i6 - length] ^ iArr[i6];
            }
            return new b(aVar2, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    public final int b() {
        return this.f727b.length - 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int b6 = b(); b6 >= 0; b6--) {
            int[] iArr = this.f727b;
            int i6 = iArr[(iArr.length - 1) - b6];
            if (i6 != 0) {
                if (i6 < 0) {
                    sb.append(" - ");
                    i6 = -i6;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b6 == 0 || i6 != 1) {
                    a aVar = this.f726a;
                    if (i6 != 0) {
                        int i7 = aVar.f721b[i6];
                        if (i7 == 0) {
                            sb.append('1');
                        } else if (i7 == 1) {
                            sb.append('a');
                        } else {
                            sb.append("a^");
                            sb.append(i7);
                        }
                    } else {
                        aVar.getClass();
                        throw new IllegalArgumentException();
                    }
                }
                if (b6 != 0) {
                    if (b6 == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(b6);
                    }
                }
            }
        }
        return sb.toString();
    }
}
