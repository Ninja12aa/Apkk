package F1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f949a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f950b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f951c;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r3 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str) {
        if (R1.a.b(this)) {
            return false;
        }
        try {
            String str2 = null;
            if (!R1.a.b(this)) {
                try {
                    float[] fArr = new float[30];
                    for (int i6 = 0; i6 < 30; i6++) {
                        fArr[i6] = 0.0f;
                    }
                    String[] f2 = H1.g.f(H1.d.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
                    if (f2 != null) {
                        str2 = f2[0];
                    }
                    str2 = "none";
                } catch (Throwable th) {
                    R1.a.a(th, this);
                }
            }
            return !"none".equals(str2);
        } catch (Throwable th2) {
            R1.a.a(th2, this);
            return false;
        }
    }
}
