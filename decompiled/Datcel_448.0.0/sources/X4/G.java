package X4;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzach;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class G extends s8.k {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7492t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315o f7493u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ C0305e f7494v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7495w;

    public G(FirebaseAuth firebaseAuth, boolean z8, AbstractC0315o abstractC0315o, C0305e c0305e) {
        super(6);
        this.f7492t = z8;
        this.f7493u = abstractC0315o;
        this.f7494v = c0305e;
        this.f7495w = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X4.g, Y4.H] */
    @Override // s8.k
    public final Task A(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Email link login/reauth with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login/reauth with email link");
        }
        C0305e c0305e = this.f7494v;
        boolean z8 = this.f7492t;
        FirebaseAuth firebaseAuth = this.f7495w;
        if (!z8) {
            return firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0305e, str, (Y4.M) new C0308h(firebaseAuth));
        }
        zzach zzachVar = firebaseAuth.f10926e;
        AbstractC0315o abstractC0315o = this.f7493u;
        com.google.android.gms.common.internal.D.g(abstractC0315o);
        return zzachVar.zzb(firebaseAuth.f10922a, abstractC0315o, c0305e, str, (Y4.H) new C0307g(firebaseAuth, 0));
    }
}
