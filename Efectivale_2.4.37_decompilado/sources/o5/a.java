package o5;

import t5.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends n5.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: o5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0157a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0157a f14040a = new C0157a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f14041b;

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
                f14041b = num2;
            }
            num = null;
            if (num != null) {
                num2 = num;
            }
            f14041b = num2;
        }

        private C0157a() {
        }
    }

    private final boolean c(int i6) {
        Integer num = C0157a.f14041b;
        if (num != null && num.intValue() < i6) {
            return false;
        }
        return true;
    }

    @Override // m5.a
    public c b() {
        if (c(34)) {
            return new u5.a();
        }
        return super.b();
    }
}
