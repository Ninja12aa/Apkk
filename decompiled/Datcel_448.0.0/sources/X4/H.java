package X4;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzach;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class H extends s8.k {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f7496t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f7497u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315o f7498v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ String f7499w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f7500x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7501y;

    public H(FirebaseAuth firebaseAuth, String str, boolean z8, AbstractC0315o abstractC0315o, String str2, String str3) {
        super(6);
        this.f7496t = str;
        this.f7497u = z8;
        this.f7498v = abstractC0315o;
        this.f7499w = str2;
        this.f7500x = str3;
        this.f7501y = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X4.g, Y4.H] */
    @Override // s8.k
    public final Task A(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String str2 = this.f7496t;
        if (isEmpty) {
            Log.i("FirebaseAuth", "Logging in as " + str2 + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login with email " + str2);
        }
        boolean z8 = this.f7497u;
        FirebaseAuth firebaseAuth = this.f7501y;
        if (!z8) {
            return firebaseAuth.f10926e.zzb(firebaseAuth.f10922a, this.f7496t, this.f7499w, this.f7500x, str, new C0308h(firebaseAuth));
        }
        zzach zzachVar = firebaseAuth.f10926e;
        AbstractC0315o abstractC0315o = this.f7498v;
        com.google.android.gms.common.internal.D.g(abstractC0315o);
        return zzachVar.zzb(firebaseAuth.f10922a, abstractC0315o, this.f7496t, this.f7499w, this.f7500x, str, new C0307g(firebaseAuth, 0));
    }
}
