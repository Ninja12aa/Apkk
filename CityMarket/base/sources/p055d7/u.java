package p055d7;

import B.l;
import V6.e;
import V6.m;
import V6.p;
import android.support.v4.media.session.c;
import androidx.camera.camera2.pipe.internal.j;
import com.google.crypto.tink.d;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MutableSerializationRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f26554b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<H> f26555a = new AtomicReference<>(new H(new H.a(), 0));

    static {
        try {
            u uVar = new u();
            uVar.d(new C2686h(k.class, new c(16)));
            uVar.f(z.a(new j(23), l.class));
            f26554b = uVar;
        } catch (Exception e10) {
            throw new I(e10);
        }
    }

    public final e a(com.google.crypto.tink.c cVar, p pVar) throws GeneralSecurityException {
        H h10 = this.f26555a.get();
        h10.getClass();
        String str = cVar.f21118a;
        HashMap map = h10.f26508b;
        if (map.containsKey(str)) {
            return ((AbstractC2685g) map.get(str)).a(cVar, pVar);
        }
        throw new GeneralSecurityException(c.k("No Key Parser for requested key type ", str, " available"));
    }

    public final m b(d dVar) throws GeneralSecurityException {
        H h10 = this.f26555a.get();
        h10.getClass();
        HashMap map = h10.f26510d;
        String str = dVar.f21139b;
        if (map.containsKey(str)) {
            return ((x) map.get(str)).a(dVar);
        }
        throw new GeneralSecurityException(c.k("No Parameters Parser for requested key type ", str, " available"));
    }

    public final synchronized void c(AbstractC2685g abstractC2685g) {
        H.a aVar = new H.a(this.f26555a.get());
        String str = abstractC2685g.f26529a;
        HashMap map = aVar.f26512b;
        if (map.containsKey(str)) {
            AbstractC2685g abstractC2685g2 = (AbstractC2685g) map.get(str);
            if (!abstractC2685g2.equals(abstractC2685g) || !abstractC2685g.equals(abstractC2685g2)) {
                throw new GeneralSecurityException(l.k("Attempt to register non-equal parser for already existing object of type: ", str));
            }
        } else {
            map.put(str, abstractC2685g);
        }
        this.f26555a.set(new H(aVar, 0));
    }

    public final synchronized <KeyT extends e> void d(AbstractC2687i<KeyT> abstractC2687i) {
        H.a aVar = new H.a(this.f26555a.get());
        aVar.a(abstractC2687i);
        this.f26555a.set(new H(aVar, 0));
    }

    public final synchronized void e(x xVar) {
        H.a aVar = new H.a(this.f26555a.get());
        String str = xVar.f26558a;
        HashMap map = aVar.f26514d;
        if (map.containsKey(str)) {
            x xVar2 = (x) map.get(str);
            if (!xVar2.equals(xVar) || !xVar.equals(xVar2)) {
                throw new GeneralSecurityException(l.k("Attempt to register non-equal parser for already existing object of type: ", str));
            }
        } else {
            map.put(str, xVar);
        }
        this.f26555a.set(new H(aVar, 0));
    }

    public final synchronized <ParametersT extends m> void f(z<ParametersT> zVar) {
        H.a aVar = new H.a(this.f26555a.get());
        aVar.b(zVar);
        this.f26555a.set(new H(aVar, 0));
    }

    public final <KeyT extends e> com.google.crypto.tink.c g(KeyT keyt, p pVar) throws GeneralSecurityException {
        HashMap map = this.f26555a.get().f26507a;
        if (map.containsKey(keyt.getClass())) {
            return ((AbstractC2687i) map.get(keyt.getClass())).a(keyt, pVar);
        }
        throw new GeneralSecurityException(c.k("No Key serializer for ", String.valueOf(keyt.getClass()), " available"));
    }

    public final <ParametersT extends m> d h(ParametersT parameterst) throws GeneralSecurityException {
        HashMap map = this.f26555a.get().f26509c;
        if (map.containsKey(parameterst.getClass())) {
            return ((z) map.get(parameterst.getClass())).b(parameterst);
        }
        throw new GeneralSecurityException(c.k("No Key Format serializer for ", String.valueOf(parameterst.getClass()), " available"));
    }
}
