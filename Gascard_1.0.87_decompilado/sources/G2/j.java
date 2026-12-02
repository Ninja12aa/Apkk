package G2;

import O2.O0;
import android.os.Handler;
import android.os.Looper;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1108a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f1108a) {
            case 0:
                return 0L;
            case 1:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return O0.d();
                }
                if (Looper.myLooper() != null) {
                    return new J.c(new Handler(Looper.myLooper()));
                }
                return null;
            case 2:
                return new Random();
            case 3:
                try {
                    return (Cipher) r3.j.f12563b.f12565a.B("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e5) {
                    throw new IllegalStateException(e5);
                }
            case 4:
                try {
                    return (Cipher) r3.j.f12563b.f12565a.B("AES/GCM-SIV/NoPadding");
                } catch (GeneralSecurityException e6) {
                    throw new IllegalStateException(e6);
                }
            case 5:
                return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT));
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new io.sentry.util.k();
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                try {
                    return (Cipher) r3.j.f12563b.f12565a.B("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e7) {
                    throw new IllegalStateException(e7);
                }
            case 8:
                try {
                    return (Cipher) r3.j.f12563b.f12565a.B("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e8) {
                    throw new IllegalStateException(e8);
                }
            case 9:
                try {
                    return (Cipher) r3.j.f12563b.f12565a.B("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e9) {
                    throw new IllegalStateException(e9);
                }
            case 10:
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.nextLong();
                return secureRandom;
            default:
                return Boolean.FALSE;
        }
    }
}
