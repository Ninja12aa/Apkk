package M1;

import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;
import o4.C1501b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H {

    /* renamed from: d, reason: collision with root package name */
    public static final C1501b f1999d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f2000e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final t1.F f2001a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2002b;

    /* renamed from: c, reason: collision with root package name */
    public StringBuilder f2003c;

    public H(t1.F f2) {
        G5.i.f("behavior", f2);
        this.f2001a = f2;
        AbstractC0138j.l("Request", RRWebEvent.JsonKeys.TAG);
        this.f2002b = "FacebookSDK.".concat("Request");
        this.f2003c = new StringBuilder();
    }

    public final void a(String str, Object obj) {
        G5.i.f("key", str);
        G5.i.f("value", obj);
        b();
    }

    public final void b() {
        t1.s.h(this.f2001a);
    }
}
