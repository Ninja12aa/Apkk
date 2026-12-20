package p107gc;

import java.security.Provider;
import java.security.Security;

/* JADX INFO: loaded from: classes3.dex */
public class U0 extends T0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C2701a0 f27999b;

    /* JADX WARN: Illegal instructions before constructor call */
    public U0() {
        Provider provider;
        if (Security.getProvider("SC") != null) {
            provider = Security.getProvider("SC");
        } else {
            if (f27999b == null) {
                f27999b = new C2701a0();
            }
            provider = f27999b;
        }
        super(provider);
    }
}
