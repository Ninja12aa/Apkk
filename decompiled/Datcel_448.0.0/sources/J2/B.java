package J2;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: c, reason: collision with root package name */
    public static final i4.e f3472c = new i4.e(7);

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f3473d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f3474a;

    /* renamed from: b, reason: collision with root package name */
    public StringBuilder f3475b;

    public B() {
        AbstractC0082i.j("Request", "tag");
        this.f3474a = "FacebookSDK.".concat("Request");
        this.f3475b = new StringBuilder();
    }

    public final void a(Object value, String key) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(value, "value");
        synchronized (q2.s.f15566b) {
        }
    }
}
