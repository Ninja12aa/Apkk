package w9;

import ca.c;

/* loaded from: classes3.dex */
public class a extends v9.a {

    /* renamed from: w9.a$a, reason: collision with other inner class name */
    private static final class C0315a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0315a f35458a = new C0315a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f35459b;

        static {
            Integer num;
            Object obj;
            Integer num2 = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            if (obj instanceof Integer) {
                num = (Integer) obj;
                if (num != null && num.intValue() > 0) {
                    num2 = num;
                }
                f35459b = num2;
            }
            num = null;
            if (num != null) {
                num2 = num;
            }
            f35459b = num2;
        }

        private C0315a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0315a.f35459b;
        return num == null || num.intValue() >= i10;
    }

    @Override // u9.a
    public c b() {
        return c(34) ? new da.a() : super.b();
    }
}
