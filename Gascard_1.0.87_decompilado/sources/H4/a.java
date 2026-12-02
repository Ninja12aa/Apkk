package H4;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final D3.b[] f1421a;

    /* renamed from: b, reason: collision with root package name */
    public int f1422b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1423c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1424d;

    public a(int i6, int i7) {
        this.f1421a = new D3.b[i6];
        for (int i8 = 0; i8 < i6; i8++) {
            this.f1421a[i8] = new D3.b(((i7 + 4) * 17) + 1, 1);
        }
        this.f1424d = i7 * 17;
        this.f1423c = i6;
        this.f1422b = -1;
    }

    public final D3.b a() {
        return this.f1421a[this.f1422b];
    }

    public final byte[][] b(int i6, int i7) {
        int i8 = this.f1423c;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i8 * i7, this.f1424d * i6);
        int i9 = i8 * i7;
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = (i9 - i10) - 1;
            byte[] bArr2 = (byte[]) this.f1421a[i10 / i7].f748b;
            int length = bArr2.length * i6;
            byte[] bArr3 = new byte[length];
            for (int i12 = 0; i12 < length; i12++) {
                bArr3[i12] = bArr2[i12 / i6];
            }
            bArr[i11] = bArr3;
        }
        return bArr;
    }
}
