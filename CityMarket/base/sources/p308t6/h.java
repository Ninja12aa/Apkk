package p308t6;

/* JADX INFO: compiled from: FadeThroughUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    private h() {
    }

    public static void a(float f10, float[] fArr) {
        if (f10 <= 0.5f) {
            fArr[0] = 1.0f - (f10 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f10 * 2.0f) - 1.0f;
        }
    }
}
