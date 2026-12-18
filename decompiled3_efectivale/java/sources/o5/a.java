package o5;

import t5.c;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a extends n5.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: o5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0157a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0157a f14037a = new C0157a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f14038b;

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
                f14038b = num2;
            }
            num = null;
            if (num != null) {
                num2 = num;
            }
            f14038b = num2;
        }

        private C0157a() {
        }
    }

    private final boolean c(int i6) {
        Integer num = C0157a.f14038b;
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
