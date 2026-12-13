package O4;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class l extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t3.o f5037a;

    public l(t3.o oVar) {
        this.f5037a = oVar;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        t3.o oVar = this.f5037a;
        try {
            i iVar = i.f5035c;
            Mac mac = (Mac) iVar.f5036a.o((String) oVar.f16300d);
            mac.init((SecretKeySpec) oVar.f16301e);
            return mac;
        } catch (GeneralSecurityException e9) {
            throw new IllegalStateException(e9);
        }
    }
}
