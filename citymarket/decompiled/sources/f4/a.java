package f4;

import x3.l;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static l f27794a = new l();

    public static b a() {
        if (f27794a.size() == 0) {
            return null;
        }
        android.support.v4.media.session.b.a(f27794a.firstEntry().getValue());
        return null;
    }

    static b b(String str) {
        android.support.v4.media.session.b.a(f27794a.get(str));
        return null;
    }
}
