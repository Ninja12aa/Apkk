package V6;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: KmsClients.java */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList<i> f8543a = new CopyOnWriteArrayList<>();

    private j() {
    }

    public static i a(String str) throws GeneralSecurityException {
        for (i iVar : f8543a) {
            if (iVar.a(str)) {
                return iVar;
            }
        }
        throw new GeneralSecurityException(B.l.k("No KMS client does support: ", str));
    }
}
