package p055d7;

import B.l;
import V6.f;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: renamed from: d7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyManagerRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2683e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f26524c = Logger.getLogger(C2683e.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2683e f26525d = new C2683e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f26526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f26527b;

    public C2683e() {
        this.f26526a = new ConcurrentHashMap();
        this.f26527b = new ConcurrentHashMap();
    }

    public C2683e(C2683e c2683e) {
        this.f26526a = new ConcurrentHashMap(c2683e.f26526a);
        this.f26527b = new ConcurrentHashMap(c2683e.f26527b);
    }

    public final f a(Class cls, String str) throws GeneralSecurityException {
        f<?> fVarB = b(str);
        if (fVarB.a().equals(cls)) {
            return fVarB;
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(fVarB.getClass());
        String strValueOf2 = String.valueOf(fVarB.a());
        StringBuilder sbM = l.m("Primitive type ", name, " not supported by key manager of type ", strValueOf, ", which only supports: ");
        sbM.append(strValueOf2);
        throw new GeneralSecurityException(sbM.toString());
    }

    public final synchronized f<?> b(String str) {
        if (!this.f26526a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (f) this.f26526a.get(str);
    }

    public final synchronized void c(C2688j c2688j) {
        try {
            String str = c2688j.f26532a;
            if (this.f26527b.containsKey(str) && !((Boolean) this.f26527b.get(str)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
            }
            f fVar = (f) this.f26526a.get(str);
            if (fVar != null && !fVar.getClass().equals(c2688j.getClass())) {
                f26524c.warning("Attempted overwrite of a registered key manager for key type " + str);
                throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + fVar.getClass().getName() + ", cannot be re-registered with " + c2688j.getClass().getName());
            }
            this.f26526a.putIfAbsent(str, c2688j);
            this.f26527b.put(str, Boolean.TRUE);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(C2688j c2688j) {
        e(c2688j, TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS);
    }

    public final synchronized void e(C2688j c2688j, TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility) {
        if (!algorithmFipsCompatibility.isCompatible()) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        c(c2688j);
    }
}
