package v9;

import aa.k;

/* loaded from: classes3.dex */
public class a extends u9.a {

    /* renamed from: v9.a$a, reason: collision with other inner class name */
    private static final class C0299a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0299a f34827a = new C0299a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f34828b;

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
                f34828b = num2;
            }
            num = null;
            if (num != null) {
                num2 = num;
            }
            f34828b = num2;
        }

        private C0299a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0299a.f34828b;
        return num == null || num.intValue() >= i10;
    }

    @Override // u9.a
    public void a(Throwable th, Throwable th2) {
        k.f(th, "cause");
        k.f(th2, "exception");
        if (c(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
