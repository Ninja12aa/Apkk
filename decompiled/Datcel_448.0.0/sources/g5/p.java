package g5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: b, reason: collision with root package name */
    public static final p f12244b = new p();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12245a = new HashMap();

    public static C0771n a(C0762e c0762e, o oVar) {
        C0771n c0771n;
        p pVar = f12244b;
        pVar.getClass();
        synchronized (c0762e) {
            if (!c0762e.l) {
                c0762e.l = true;
                c0762e.d();
            }
        }
        String str = "https://" + oVar.f12241a + "/" + oVar.f12243c;
        synchronized (pVar.f12245a) {
            try {
                if (!pVar.f12245a.containsKey(c0762e)) {
                    pVar.f12245a.put(c0762e, new HashMap());
                }
                Map map = (Map) pVar.f12245a.get(c0762e);
                if (map.containsKey(str)) {
                    throw new IllegalStateException("createLocalRepo() called for existing repo.");
                }
                c0771n = new C0771n(c0762e, oVar);
                map.put(str, c0771n);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0771n;
    }
}
