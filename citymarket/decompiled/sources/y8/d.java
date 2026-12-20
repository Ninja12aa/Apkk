package y8;

import java.util.logging.Level;
import java.util.logging.Logger;
import y8.b;

/* loaded from: classes3.dex */
final class d extends b.e {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f36562a = Logger.getLogger(d.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f36563b = new ThreadLocal();

    d() {
    }

    @Override // y8.b.e
    public b a() {
        return (b) f36563b.get();
    }

    @Override // y8.b.e
    public void b(b bVar, b bVar2) {
        if (a() != bVar) {
            f36562a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        c(bVar2);
    }

    @Override // y8.b.e
    public b c(b bVar) {
        b a10 = a();
        f36563b.set(bVar);
        return a10;
    }
}
