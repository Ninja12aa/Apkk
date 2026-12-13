package q6;

/* renamed from: q6.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1170d {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* renamed from: a, reason: collision with root package name */
    public final int[] f15626a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15627b;

    EnumC1170d(int[] iArr, int i9) {
        this.f15626a = iArr;
        this.f15627b = i9;
    }

    public final int a(C1172f c1172f) {
        int i9 = c1172f.f15630a;
        return this.f15626a[i9 <= 9 ? (char) 0 : i9 <= 26 ? (char) 1 : (char) 2];
    }
}
