package g3;

import G2.j;
import android.os.Build;
import com.google.android.libraries.barhopper.RecognitionOptions;
import i3.EnumC1053c;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Objects;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l3.w;
import r3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1053c f7605c = EnumC1053c.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* renamed from: d, reason: collision with root package name */
    public static final j f7606d = new j(3);

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f7607a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7608b;

    public b(byte[] bArr) {
        if (f7605c.a()) {
            r.a(bArr.length);
            this.f7607a = new SecretKeySpec(bArr, "AES");
            this.f7608b = true;
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static AlgorithmParameterSpec a(byte[] bArr) {
        Integer valueOf;
        int length = bArr.length;
        int i6 = w.f11539a;
        if (!Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(Build.VERSION.SDK_INT);
        }
        if (valueOf != null && valueOf.intValue() <= 19) {
            return new IvParameterSpec(bArr, 0, length);
        }
        return new GCMParameterSpec(RecognitionOptions.ITF, bArr, 0, length);
    }
}
