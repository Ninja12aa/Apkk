package C3;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f866a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f867b;

    /* renamed from: c, reason: collision with root package name */
    public final int f868c;

    public b(int[] iArr, float[] fArr, int i5) {
        this.f866a = iArr;
        this.f867b = fArr;
        this.f868c = i5;
        if (iArr.length != fArr.length) {
            throw new IllegalArgumentException("colors and startPoints should be same length");
        }
        if (iArr.length == 0) {
            throw new IllegalArgumentException("No colors have been defined");
        }
        int length = fArr.length;
        for (int i6 = 1; i6 < length; i6++) {
            float[] fArr2 = this.f867b;
            if (fArr2[i6] <= fArr2[i6 - 1]) {
                throw new IllegalArgumentException("startPoints should be in increasing order");
            }
        }
    }
}
