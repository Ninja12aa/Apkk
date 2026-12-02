package e3;

import j$.util.concurrent.ConcurrentHashMap;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f7323b = Logger.getLogger(f.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f7324a;

    public f(f fVar) {
        this.f7324a = new ConcurrentHashMap(fVar.f7324a);
    }

    public final synchronized e a(String str) {
        if (this.f7324a.containsKey(str)) {
        } else {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (e) this.f7324a.get(str);
    }

    public final synchronized void b(l3.e eVar) {
        if (eVar.b().a()) {
            c(new e(eVar));
        } else {
            throw new GeneralSecurityException("failed to register key manager " + eVar.getClass() + " as it is not FIPS compatible.");
        }
    }

    public final synchronized void c(e eVar) {
        try {
            l3.e eVar2 = eVar.f7322a;
            Class cls = (Class) eVar2.f11504b;
            if (!((Map) eVar2.f11505c).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + eVar2.toString() + " does not support primitive class " + cls.getName());
            }
            String c6 = eVar2.c();
            e eVar3 = (e) this.f7324a.get(c6);
            if (eVar3 != null && !eVar3.f7322a.getClass().equals(eVar.f7322a.getClass())) {
                f7323b.warning("Attempted overwrite of a registered key manager for key type ".concat(c6));
                throw new GeneralSecurityException("typeUrl (" + c6 + ") is already registered with " + eVar3.f7322a.getClass().getName() + ", cannot be re-registered with " + eVar.f7322a.getClass().getName());
            }
            this.f7324a.putIfAbsent(c6, eVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public f() {
        this.f7324a = new ConcurrentHashMap();
    }
}
