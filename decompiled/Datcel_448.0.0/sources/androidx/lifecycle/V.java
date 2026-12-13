package androidx.lifecycle;

import java.util.Iterator;
import p0.C1053a;

/* loaded from: classes.dex */
public abstract class V {

    /* renamed from: a, reason: collision with root package name */
    public final C1053a f9086a = new C1053a();

    public final void a() {
        C1053a c1053a = this.f9086a;
        if (c1053a != null && !c1053a.f14895d) {
            c1053a.f14895d = true;
            synchronized (c1053a.f14892a) {
                try {
                    Iterator it = c1053a.f14893b.values().iterator();
                    while (it.hasNext()) {
                        C1053a.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = c1053a.f14894c.iterator();
                    while (it2.hasNext()) {
                        C1053a.a((AutoCloseable) it2.next());
                    }
                    c1053a.f14894c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b();
    }

    public void b() {
    }
}
