package V6;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: SecretKeyAccess.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f8546a = new p();

    private p() {
    }

    public static void a(p pVar) throws GeneralSecurityException {
        if (pVar == null) {
            throw new GeneralSecurityException("SecretKeyAccess is required");
        }
    }
}
