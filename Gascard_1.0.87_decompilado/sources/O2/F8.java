package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class F8 {

    /* renamed from: a, reason: collision with root package name */
    public static N2.r f2388a;

    public static void a(String str, Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public static synchronized C8 b(String str) {
        C8 c8;
        synchronized (F8.class) {
            byte b6 = (byte) (((byte) (0 | 1)) | 2);
            if (b6 == 3) {
                C0372v8 c0372v8 = new C0372v8(str, 1);
                synchronized (F8.class) {
                    try {
                        if (f2388a == null) {
                            f2388a = new N2.r(1);
                        }
                        c8 = (C8) f2388a.d(c0372v8);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return c8;
            }
            StringBuilder sb = new StringBuilder();
            if ((b6 & 1) == 0) {
                sb.append(" enableFirelog");
            }
            if ((b6 & 2) == 0) {
                sb.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return c8;
    }
}
