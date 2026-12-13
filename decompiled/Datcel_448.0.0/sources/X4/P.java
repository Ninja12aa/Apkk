package X4;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class P extends s8.k {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f7527t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f7528u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ C0302b f7529v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7530w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P(FirebaseAuth firebaseAuth, String str, C0302b c0302b, int i9) {
        super(6);
        this.f7527t = i9;
        this.f7528u = str;
        this.f7529v = c0302b;
        this.f7530w = firebaseAuth;
    }

    @Override // s8.k
    public final Task A(String str) {
        switch (this.f7527t) {
            case 0:
                boolean isEmpty = TextUtils.isEmpty(str);
                String str2 = this.f7528u;
                if (isEmpty) {
                    Log.i("FirebaseAuth", "Password reset request " + str2 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for password reset of email " + str2);
                }
                FirebaseAuth firebaseAuth = this.f7530w;
                return firebaseAuth.f10926e.zza(firebaseAuth.f10922a, this.f7528u, this.f7529v, firebaseAuth.f10932k, str);
            default:
                boolean isEmpty2 = TextUtils.isEmpty(str);
                String str3 = this.f7528u;
                if (isEmpty2) {
                    Log.i("FirebaseAuth", "Email link sign in for " + str3 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for email link sign in for " + str3);
                }
                FirebaseAuth firebaseAuth2 = this.f7530w;
                return firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, this.f7528u, this.f7529v, firebaseAuth2.f10932k, str);
        }
    }
}
