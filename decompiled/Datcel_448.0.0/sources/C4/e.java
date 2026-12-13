package C4;

import B2.v;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f1086b = Logger.getLogger(e.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f1087a;

    public e(e eVar) {
        this.f1087a = new ConcurrentHashMap(eVar.f1087a);
    }

    public final synchronized d a(String str) {
        if (!this.f1087a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (d) this.f1087a.get(str);
    }

    public final synchronized void b(com.google.crypto.tink.internal.h hVar) {
        int a2 = hVar.a();
        if (!(a2 != 1 ? v.b(a2) : v.a(a2))) {
            throw new GeneralSecurityException("failed to register key manager " + hVar.getClass() + " as it is not FIPS compatible.");
        }
        c(new d(hVar));
    }

    public final synchronized void c(d dVar) {
        try {
            com.google.crypto.tink.internal.h hVar = dVar.f1085a;
            Class cls = hVar.f10760c;
            if (!hVar.f10759b.keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + hVar.toString() + " does not support primitive class " + cls.getName());
            }
            String b9 = hVar.b();
            d dVar2 = (d) this.f1087a.get(b9);
            if (dVar2 != null && !dVar2.f1085a.getClass().equals(dVar.f1085a.getClass())) {
                f1086b.warning("Attempted overwrite of a registered key manager for key type ".concat(b9));
                throw new GeneralSecurityException("typeUrl (" + b9 + ") is already registered with " + dVar2.f1085a.getClass().getName() + ", cannot be re-registered with " + dVar.f1085a.getClass().getName());
            }
            this.f1087a.putIfAbsent(b9, dVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e() {
        this.f1087a = new ConcurrentHashMap();
    }
}
