package com.google.android.gms.internal.p002firebaseauthapi;

import Q4.i;
import Q4.j;
import U4.a;
import U4.c;
import U4.e;
import W4.b;
import android.content.Context;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import java.net.URLConnection;
import java.util.concurrent.ExecutionException;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;
import z5.C1562c;
import z5.CallableC1561b;
import z5.InterfaceC1564e;

/* loaded from: classes.dex */
public final class zzaew {
    private Context zza;
    private zzafp zzb;
    private String zzc;
    private final i zzd;
    private boolean zze;
    private String zzf;

    public zzaew(Context context, i iVar, String str) {
        this.zze = false;
        D.g(context);
        this.zza = context;
        D.g(iVar);
        this.zzd = iVar;
        this.zzc = e.h("Android/Fallback/", str);
    }

    private static String zza(i iVar) {
        b bVar = (b) FirebaseAuth.getInstance(iVar).f10941v.get();
        if (bVar == null) {
            return null;
        }
        try {
            a aVar = (a) Tasks.await(((c) bVar).b(false));
            j jVar = aVar.f6788b;
            if (jVar != null) {
                Log.w("LocalRequestInterceptor", "Error getting App Check token; using placeholder token instead. Error: ".concat(String.valueOf(jVar)));
            }
            return aVar.f6787a;
        } catch (InterruptedException e9) {
            e = e9;
            e.o("Unexpected error getting App Check token: ", e.getMessage(), "LocalRequestInterceptor");
            return null;
        } catch (ExecutionException e10) {
            e = e10;
            e.o("Unexpected error getting App Check token: ", e.getMessage(), "LocalRequestInterceptor");
            return null;
        }
    }

    private static String zzb(i iVar) {
        Task call;
        InterfaceC1564e interfaceC1564e = (InterfaceC1564e) FirebaseAuth.getInstance(iVar).f10942w.get();
        if (interfaceC1564e != null) {
            try {
                C1562c c1562c = (C1562c) interfaceC1564e;
                if (((UserManager) c1562c.f18055b.getSystemService(UserManager.class)).isUserUnlocked()) {
                    call = Tasks.call(c1562c.f18058e, new CallableC1561b(c1562c, 0));
                } else {
                    call = Tasks.forResult(StringUtils.EMPTY);
                }
                return (String) Tasks.await(call);
            } catch (InterruptedException | ExecutionException e9) {
                Log.w("LocalRequestInterceptor", "Unable to get heartbeats: " + e9.getMessage());
            }
        }
        return null;
    }

    public final void zzb(String str) {
        this.zzf = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zzaew(i iVar, String str) {
        this(iVar.f5448a, iVar, str);
        iVar.b();
    }

    public final void zza(URLConnection uRLConnection) {
        String c3;
        if (this.zze) {
            c3 = AbstractC1330t.c(this.zzc, "/FirebaseUI-Android");
        } else {
            c3 = AbstractC1330t.c(this.zzc, "/FirebaseCore-Android");
        }
        if (this.zzb == null) {
            this.zzb = new zzafp(this.zza);
        }
        uRLConnection.setRequestProperty("X-Android-Package", this.zzb.zzb());
        uRLConnection.setRequestProperty("X-Android-Cert", this.zzb.zza());
        uRLConnection.setRequestProperty("Accept-Language", zzaev.zza());
        uRLConnection.setRequestProperty("X-Client-Version", c3);
        uRLConnection.setRequestProperty("X-Firebase-Locale", this.zzf);
        i iVar = this.zzd;
        iVar.b();
        uRLConnection.setRequestProperty("X-Firebase-GMPID", iVar.f5450c.f5459b);
        uRLConnection.setRequestProperty("X-Firebase-Client", zzb(this.zzd));
        String zza = zza(this.zzd);
        if (!TextUtils.isEmpty(zza)) {
            uRLConnection.setRequestProperty("X-Firebase-AppCheck", zza);
        }
        this.zzf = null;
    }

    public final void zza(String str) {
        this.zze = !TextUtils.isEmpty(str);
    }
}
