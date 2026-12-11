package Y2;

/* loaded from: classes.dex */
public abstract class W7 {

    /* renamed from: a, reason: collision with root package name */
    public static W2.s f4617a;

    public static synchronized T7 a(String str) {
        T7 t7;
        synchronized (W7.class) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            byte b2 = (byte) (((byte) 1) | 2);
            if (b2 != 3) {
                StringBuilder sb = new StringBuilder();
                if ((b2 & 1) == 0) {
                    sb.append(" enableFirelog");
                }
                if ((b2 & 2) == 0) {
                    sb.append(" firelogEventType");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            M7 m7 = new M7(str);
            synchronized (W7.class) {
                try {
                    if (f4617a == null) {
                        f4617a = new W2.s(2);
                    }
                    t7 = (T7) f4617a.t(m7);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return t7;
        }
        return t7;
    }
}
