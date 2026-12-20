package HTTPClient;

/* loaded from: classes.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    private static w f245a;

    public static w a() {
        return b(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0004, code lost:
    
        if (r0 != null) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w b(boolean z10) {
        w wVar;
        if (z10) {
            wVar = f245a;
        } else {
            f245a = null;
        }
        if (Boolean.getBoolean("HTTPClient.sslUseTLS")) {
            try {
                y0 y0Var = new y0();
                f245a = y0Var;
                return y0Var;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (!Boolean.getBoolean("HTTPClient.sslDontUseJSSE")) {
            try {
                f245a = new y();
            } catch (Throwable unused) {
            }
        }
        if (f245a == null) {
            f245a = new q();
        }
        wVar = f245a;
        return (w) wVar.clone();
    }
}
