package p055d7;

import V6.m;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MutableKeyDerivationRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f26545b = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f26546a = new ConcurrentHashMap();

    /* JADX INFO: compiled from: MutableKeyDerivationRegistry.java */
    public interface a<ParametersT extends m> {
    }

    public final <ParametersT extends m> void a(a<ParametersT> aVar, Class<ParametersT> cls) throws GeneralSecurityException {
        a aVar2 = (a) this.f26546a.putIfAbsent(cls, aVar);
        if (aVar2 != null && !aVar2.equals(aVar)) {
            throw new GeneralSecurityException("Different key creator for parameters class already inserted");
        }
    }
}
