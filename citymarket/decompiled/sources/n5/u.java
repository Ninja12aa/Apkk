package n5;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: c, reason: collision with root package name */
    private static boolean f31620c;

    /* renamed from: a, reason: collision with root package name */
    public static final a f31618a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static AtomicBoolean f31619b = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    private static String f31621d = "";

    /* renamed from: e, reason: collision with root package name */
    private static String f31622e = "";

    /* renamed from: f, reason: collision with root package name */
    private static String f31623f = "";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final String a() {
            return u.f31623f;
        }

        public final synchronized boolean b() {
            return u.f31619b.get();
        }

        public final void c(boolean z10) {
            u.f31620c = z10;
        }
    }
}
