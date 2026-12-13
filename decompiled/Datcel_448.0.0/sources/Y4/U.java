package Y4;

import X4.AbstractC0301a;
import com.google.android.gms.internal.p002firebaseauthapi.zzahx;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final int f7934a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0301a f7935b;

    public U(zzahx zzahxVar) {
        int i9 = 5;
        if (zzahxVar.zzg()) {
            zzahxVar.zzc();
        } else {
            zzahxVar.zzb();
        }
        zzahxVar.zzb();
        AbstractC0301a abstractC0301a = null;
        if (!zzahxVar.zzh()) {
            this.f7934a = 3;
            this.f7935b = null;
            return;
        }
        String zzd = zzahxVar.zzd();
        zzd.getClass();
        switch (zzd) {
            case "REVERT_SECOND_FACTOR_ADDITION":
                i9 = 6;
                break;
            case "PASSWORD_RESET":
                i9 = 0;
                break;
            case "VERIFY_EMAIL":
                i9 = 1;
                break;
            case "VERIFY_AND_CHANGE_EMAIL":
                break;
            case "EMAIL_SIGNIN":
                i9 = 4;
                break;
            case "RECOVER_EMAIL":
                i9 = 2;
                break;
            default:
                i9 = 3;
                break;
        }
        this.f7934a = i9;
        if (i9 == 4 || i9 == 3) {
            this.f7935b = null;
            return;
        }
        if (zzahxVar.zzf()) {
            String zzb = zzahxVar.zzb();
            X4.t F5 = AbstractC1198l.F(zzahxVar.zza());
            abstractC0301a = new S();
            com.google.android.gms.common.internal.D.d(zzb);
            abstractC0301a.f7533a = zzb;
            com.google.android.gms.common.internal.D.g(F5);
        } else if (zzahxVar.zzg()) {
            abstractC0301a = new T(zzahxVar.zzc(), zzahxVar.zzb());
        } else if (zzahxVar.zze()) {
            String zzb2 = zzahxVar.zzb();
            abstractC0301a = new S();
            com.google.android.gms.common.internal.D.d(zzb2);
            abstractC0301a.f7533a = zzb2;
        }
        this.f7935b = abstractC0301a;
    }
}
