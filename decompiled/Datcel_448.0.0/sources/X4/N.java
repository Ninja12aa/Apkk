package X4;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class N extends s8.k {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f7519t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7520u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f7521v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f7522w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N(FirebaseAuth firebaseAuth, Object obj, Object obj2, int i9) {
        super(6);
        this.f7519t = i9;
        this.f7521v = obj;
        this.f7522w = obj2;
        this.f7520u = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X4.g, Y4.H] */
    @Override // s8.k
    public final Task A(String str) {
        switch (this.f7519t) {
            case 0:
                if (TextUtils.isEmpty(str)) {
                    Log.i("FirebaseAuth", "Linking email account with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for linking email account");
                }
                FirebaseAuth firebaseAuth = this.f7520u;
                return firebaseAuth.f10926e.zza(firebaseAuth.f10922a, (AbstractC0315o) this.f7521v, (AbstractC0304d) this.f7522w, str, (Y4.H) new C0307g(firebaseAuth, 0));
            default:
                boolean isEmpty = TextUtils.isEmpty(str);
                String str2 = (String) this.f7521v;
                if (isEmpty) {
                    Log.i("FirebaseAuth", "Creating user with " + str2 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for sign up with email " + str2);
                }
                FirebaseAuth firebaseAuth2 = this.f7520u;
                return firebaseAuth2.f10926e.zza(firebaseAuth2.f10922a, (String) this.f7521v, (String) this.f7522w, firebaseAuth2.f10932k, str, new C0308h(firebaseAuth2));
        }
    }
}
