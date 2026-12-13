package Y4;

import android.content.Context;
import com.google.android.gms.internal.p002firebaseauthapi.zzco;
import com.google.android.gms.internal.p002firebaseauthapi.zzcy;
import com.google.android.gms.internal.p002firebaseauthapi.zzmy;
import com.google.android.gms.internal.p002firebaseauthapi.zzp;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: c, reason: collision with root package name */
    public static B f7887c;

    /* renamed from: a, reason: collision with root package name */
    public final String f7888a;

    /* renamed from: b, reason: collision with root package name */
    public final zzmy f7889b;

    public B(String str, zzmy zzmyVar) {
        this.f7888a = str;
        this.f7889b = zzmyVar;
    }

    public static B a(Context context, String str) {
        zzmy zzmyVar;
        B b9 = f7887c;
        if (b9 == null || !zzp.zza(b9.f7888a, str)) {
            try {
                zzco.zza();
                zzmyVar = new zzmy.zza().zza(context, "StorageCryptoKeyset", "com.google.firebase.auth.api.crypto." + str).zza(zzcy.zzb).zza("android-keystore://firebear_main_key_id_for_storage_crypto." + str).zza();
            } catch (IOException | GeneralSecurityException e9) {
                U4.e.o("Exception encountered during crypto setup:\n", e9.getMessage(), "FirebearStorageCryptoHelper");
                zzmyVar = null;
            }
            f7887c = new B(str, zzmyVar);
        }
        return f7887c;
    }
}
