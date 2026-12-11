package N1;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: c, reason: collision with root package name */
    public static final L3.a f2570c = new L3.a(7);

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f2571d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f2572a;

    /* renamed from: b, reason: collision with root package name */
    public StringBuilder f2573b;

    public A() {
        AbstractC0166g.n("Request", ViewHierarchyConstants.TAG_KEY);
        this.f2572a = "FacebookSDK.".concat("Request");
        this.f2573b = new StringBuilder();
    }

    public final void a(Object value, String key) {
        kotlin.jvm.internal.l.f(key, "key");
        kotlin.jvm.internal.l.f(value, "value");
        synchronized (H1.w.f1988b) {
        }
    }
}
