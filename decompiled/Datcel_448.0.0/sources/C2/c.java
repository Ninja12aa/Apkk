package C2;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f1057a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1058b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f1059c;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r4 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str) {
        if (O2.a.b(this)) {
            return false;
        }
        try {
            String str2 = null;
            if (!O2.a.b(this)) {
                try {
                    float[] fArr = new float[30];
                    for (int i9 = 0; i9 < 30; i9++) {
                        fArr[i9] = 0.0f;
                    }
                    String[] f9 = E2.d.f(1, new float[][]{fArr}, new String[]{str});
                    if (f9 != null) {
                        str2 = f9[0];
                    }
                    str2 = "none";
                } catch (Throwable th) {
                    O2.a.a(th, this);
                }
            }
            return !"none".equals(str2);
        } catch (Throwable th2) {
            O2.a.a(th2, this);
            return false;
        }
    }
}
