package X4;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class O extends x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f7523a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y4.N f7524b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f7525c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7526d;

    public O(FirebaseAuth firebaseAuth, v vVar, Y4.N n2, x xVar) {
        this.f7523a = vVar;
        this.f7524b = n2;
        this.f7525c = xVar;
        this.f7526d = firebaseAuth;
    }

    @Override // X4.x
    public final void onCodeAutoRetrievalTimeOut(String str) {
        this.f7525c.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // X4.x
    public final void onCodeSent(String str, w wVar) {
        this.f7525c.onCodeSent(str, wVar);
    }

    @Override // X4.x
    public final void onVerificationCompleted(u uVar) {
        this.f7525c.onVerificationCompleted(uVar);
    }

    @Override // X4.x
    public final void onVerificationFailed(Q4.j jVar) {
        boolean zza = zzaei.zza(jVar);
        v vVar = this.f7523a;
        if (zza) {
            vVar.f7582j = true;
            Log.d("FirebaseAuth", "Re-triggering phone verification with Recaptcha flow forced for phone number " + vVar.f7577e);
            FirebaseAuth.k(vVar);
            return;
        }
        Y4.N n2 = this.f7524b;
        boolean isEmpty = TextUtils.isEmpty(n2.f7923c);
        x xVar = this.f7525c;
        if (isEmpty) {
            Log.d("FirebaseAuth", "Invoking original failure callbacks after phone verification failure for " + vVar.f7577e + ", error - " + jVar.getMessage());
            xVar.onVerificationFailed(jVar);
            return;
        }
        if (zzaei.zzb(jVar) && this.f7526d.n().r() && TextUtils.isEmpty(n2.f7922b)) {
            vVar.f7583k = true;
            Log.d("FirebaseAuth", "Re-triggering phone verification with non-reCAPTCHA Enterprise flow for phone number " + vVar.f7577e);
            FirebaseAuth.k(vVar);
            return;
        }
        Log.d("FirebaseAuth", "Invoking original failure callbacks after reCAPTCHA Enterprise + phone verification failure for " + vVar.f7577e + ", error - " + jVar.getMessage());
        xVar.onVerificationFailed(jVar);
    }
}
