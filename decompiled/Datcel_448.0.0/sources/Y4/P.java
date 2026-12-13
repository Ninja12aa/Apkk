package Y4;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzbg;
import com.google.android.gms.internal.p002firebaseauthapi.zzbh;
import com.google.android.gms.internal.p002firebaseauthapi.zzbx;
import com.google.android.gms.internal.p002firebaseauthapi.zzks;
import com.google.android.gms.internal.p002firebaseauthapi.zzkv;
import com.google.android.gms.internal.p002firebaseauthapi.zzlg;
import com.google.android.gms.internal.p002firebaseauthapi.zzmy;
import com.google.android.gms.internal.p002firebaseauthapi.zzp;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: c, reason: collision with root package name */
    public static P f7925c;

    /* renamed from: a, reason: collision with root package name */
    public final String f7926a;

    /* renamed from: b, reason: collision with root package name */
    public final zzmy f7927b;

    public P(Context context, String str) {
        zzmy zzmyVar;
        this.f7926a = str;
        try {
            zzks.zza();
            zzmy.zza zza = new zzmy.zza().zza(context, "GenericIdpKeyset", "com.google.firebase.auth.api.crypto." + str).zza(zzlg.zza);
            zza.zza("android-keystore://firebear_master_key_id." + str);
            zzmyVar = zza.zza();
        } catch (IOException | GeneralSecurityException e9) {
            U4.e.o("Exception encountered during crypto setup:\n", e9.getMessage(), "FirebearCryptoHelper");
            zzmyVar = null;
        }
        this.f7927b = zzmyVar;
    }

    public static P a(Context context, String str) {
        P p9 = f7925c;
        if (p9 == null || !zzp.zza(p9.f7926a, str)) {
            f7925c = new P(context, str);
        }
        return f7925c;
    }

    public final String b() {
        if (this.f7927b == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to get Public key");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        zzbx zza = zzbg.zza(byteArrayOutputStream);
        try {
            synchronized (this.f7927b) {
                this.f7927b.zza().zzb().zza(zza);
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 8);
        } catch (IOException | GeneralSecurityException e9) {
            U4.e.o("Exception encountered when attempting to get Public Key:\n", e9.getMessage(), "FirebearCryptoHelper");
            return null;
        }
    }

    public final String c(String str) {
        String str2;
        zzmy zzmyVar = this.f7927b;
        if (zzmyVar == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to decrypt payload");
            return null;
        }
        try {
            synchronized (zzmyVar) {
                str2 = new String(((zzbh) this.f7927b.zza().zza(zzkv.zza(), zzbh.class)).zza(Base64.decode(str, 8), null), "UTF-8");
            }
            return str2;
        } catch (UnsupportedEncodingException | GeneralSecurityException e9) {
            U4.e.o("Exception encountered while decrypting bytes:\n", e9.getMessage(), "FirebearCryptoHelper");
            return null;
        }
    }
}
