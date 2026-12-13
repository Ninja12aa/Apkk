package y6;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import o4.C1035e;

/* renamed from: y6.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1544d extends C1035e {
    @Override // o4.C1035e
    public final String r() {
        return "VGhpcyBpcyB0aGUga2V5IGZvcihBIHNlY3XyZZBzdG9yYWdlIEFFUyBLZXkK";
    }

    @Override // o4.C1035e
    public final Cipher s() {
        return Cipher.getInstance("AES/GCM/NoPadding");
    }

    @Override // o4.C1035e
    public final int x() {
        return 12;
    }

    @Override // o4.C1035e
    public final AlgorithmParameterSpec y(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }
}
