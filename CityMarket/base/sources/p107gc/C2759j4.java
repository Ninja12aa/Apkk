package p107gc;

import javax.crypto.SecretKey;

/* JADX INFO: renamed from: gc.j4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2759j4 implements SecretKey {
    @Override // java.security.Key
    public final String getAlgorithm() {
        return "PBKDF1";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        throw null;
    }

    @Override // java.security.Key
    public final String getFormat() {
        throw null;
    }

    public final char[] getPassword() {
        return null;
    }
}
