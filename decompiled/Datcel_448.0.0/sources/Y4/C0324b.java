package Y4;

import android.app.Activity;
import com.google.android.gms.internal.p002firebaseauthapi.zzahk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;

/* renamed from: Y4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0324b implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ C0340s f7943a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ TaskCompletionSource f7944b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ FirebaseAuth f7945c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ RecaptchaAction f7946d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ String f7947e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Activity f7948f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ boolean f7949g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ I f7950h;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z8;
        if (!task.isSuccessful()) {
            U4.e.o("Failed to initialize reCAPTCHA config: ", task.getException().getMessage(), "s");
        }
        FirebaseAuth firebaseAuth = this.f7945c;
        com.google.crypto.tink.internal.r n2 = firebaseAuth.n();
        C0340s c0340s = this.f7943a;
        TaskCompletionSource taskCompletionSource = this.f7944b;
        String str = this.f7947e;
        Activity activity = this.f7948f;
        boolean z9 = this.f7949g;
        I i9 = this.f7950h;
        if (n2 != null) {
            com.google.crypto.tink.internal.r n5 = firebaseAuth.n();
            synchronized (n5.f10776a) {
                try {
                    zzahk zzahkVar = (zzahk) n5.f10778c;
                    z8 = zzahkVar != null && zzahkVar.zzc("PHONE_PROVIDER");
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z8) {
                firebaseAuth.n().q(firebaseAuth.b(), Boolean.FALSE, this.f7946d).addOnSuccessListener(new L(0, taskCompletionSource)).addOnFailureListener(new C(c0340s, firebaseAuth, str, activity, z9, i9, taskCompletionSource));
                return;
            }
        }
        c0340s.c(firebaseAuth, str, activity, z9, false, i9, taskCompletionSource);
    }
}
