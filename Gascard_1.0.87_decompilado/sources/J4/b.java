package J4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum b {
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

    private final int bits;
    private final int[] characterCountBitsForVersions;

    b(int[] iArr, int i6) {
        this.characterCountBitsForVersions = iArr;
        this.bits = i6;
    }

    public final int a() {
        return this.bits;
    }

    public final int b(d dVar) {
        char c6;
        int i6 = dVar.f1587a;
        if (i6 <= 9) {
            c6 = 0;
        } else if (i6 <= 26) {
            c6 = 1;
        } else {
            c6 = 2;
        }
        return this.characterCountBitsForVersions[c6];
    }
}
