package kotlinx.coroutines.internal;

import n9.n;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f30349a = false;

    static {
        Object a10;
        try {
            n.a aVar = n9.n.f31755a;
            a10 = n9.n.a(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            n.a aVar2 = n9.n.f31755a;
            a10 = n9.n.a(n9.o.a(th));
        }
        n9.n.d(a10);
    }

    public static final boolean a() {
        return f30349a;
    }
}
