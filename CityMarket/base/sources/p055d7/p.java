package p055d7;

import V6.e;
import V6.m;
import W6.o;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: MutableKeyCreationRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f26543b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26544a = new HashMap();

    static {
        o oVar = new o(2);
        p pVar = new p();
        try {
            pVar.a(oVar, l.class);
            f26543b = pVar;
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException("unexpected error.", e10);
        }
    }

    public final synchronized <ParametersT extends m> void a(InterfaceC2682d<ParametersT> interfaceC2682d, Class<ParametersT> cls) {
        try {
            InterfaceC2682d interfaceC2682d2 = (InterfaceC2682d) this.f26544a.get(cls);
            if (interfaceC2682d2 != null && !interfaceC2682d2.equals(interfaceC2682d)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + String.valueOf(cls) + " already inserted");
            }
            this.f26544a.put(cls, interfaceC2682d);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final e b(m mVar, Integer num) {
        e eVarA;
        synchronized (this) {
            InterfaceC2682d interfaceC2682d = (InterfaceC2682d) this.f26544a.get(mVar.getClass());
            if (interfaceC2682d == null) {
                throw new GeneralSecurityException("Cannot create a new key for parameters " + String.valueOf(mVar) + ": no key creator for this class was registered.");
            }
            eVarA = interfaceC2682d.a(mVar, num);
        }
        return eVarA;
    }
}
