package y6;

import U4.e;
import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.security.auth.x500.X500Principal;
import l5.g;

/* renamed from: y6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1542b extends g {
    @Override // l5.g
    public final String c() {
        return ((Context) this.f14179c).getPackageName() + ".FlutterSecureStoragePluginKeyOAEP";
    }

    @Override // l5.g
    public final AlgorithmParameterSpec g() {
        return new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
    }

    @Override // l5.g
    public final Cipher m() {
        return Cipher.getInstance("RSA/ECB/OAEPPadding", "AndroidKeyStoreBCWorkaround");
    }

    @Override // l5.g
    public final KeyGenParameterSpec p(Calendar calendar, Calendar calendar2) {
        String str = (String) this.f14178b;
        return new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal(e.h("CN=", str))).setDigests("SHA-256").setBlockModes("ECB").setEncryptionPaddings("OAEPPadding").setCertificateSerialNumber(BigInteger.valueOf(1L)).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
    }
}
