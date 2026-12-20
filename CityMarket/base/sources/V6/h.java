package V6;

import com.google.crypto.tink.KeyTemplate;
import java.security.GeneralSecurityException;
import p055d7.s;

/* JADX INFO: compiled from: KeyTemplates.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    private h() {
    }

    public static KeyTemplate a(String str) {
        m mVar;
        s sVar = s.f26550b;
        synchronized (sVar) {
            if (!sVar.f26551a.containsKey(str)) {
                throw new GeneralSecurityException("Name " + str + " does not exist");
            }
            mVar = (m) sVar.f26551a.get(str);
        }
        return KeyTemplate.a(mVar);
    }
}
