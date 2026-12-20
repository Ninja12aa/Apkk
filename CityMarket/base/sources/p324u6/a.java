package p324u6;

/* JADX INFO: compiled from: MathUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private a() {
    }

    public static float a(float f10, float f11, float f12, float f13) {
        return (float) Math.hypot(f12 - f10, f13 - f11);
    }

    public static float b(float f10, float f11, float f12, float f13) {
        float fA = a(f10, f11, 0.0f, 0.0f);
        float fA2 = a(f10, f11, f12, 0.0f);
        float fA3 = a(f10, f11, f12, f13);
        float fA4 = a(f10, f11, 0.0f, f13);
        if (fA > fA2 && fA > fA3 && fA > fA4) {
            return fA;
        }
        if (fA2 <= fA3 || fA2 <= fA4) {
            return fA3 > fA4 ? fA3 : fA4;
        }
        return fA2;
    }
}
