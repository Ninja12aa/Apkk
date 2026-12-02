package n5;

import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a extends m5.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: n5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0154a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0154a f13941a = new C0154a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f13942b;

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
                f13942b = num2;
            }
            num = null;
            if (num != null) {
                num2 = num;
            }
            f13942b = num2;
        }

        private C0154a() {
        }
    }

    private final boolean c(int i6) {
        Integer num = C0154a.f13942b;
        if (num != null && num.intValue() < i6) {
            return false;
        }
        return true;
    }

    @Override // m5.a
    public void a(Throwable th, Throwable th2) {
        h.f(th, "cause");
        h.f(th2, "exception");
        if (c(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
