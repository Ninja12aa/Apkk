package Y4;

import android.app.Activity;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class C implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7890a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7891b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f7892c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f7893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f7894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f7895f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0340s f7896g;

    public C(C0340s c0340s, FirebaseAuth firebaseAuth, String str, Activity activity, boolean z8, I i9, TaskCompletionSource taskCompletionSource) {
        this.f7890a = firebaseAuth;
        this.f7891b = str;
        this.f7892c = activity;
        this.f7893d = z8;
        this.f7894e = i9;
        this.f7895f = taskCompletionSource;
        this.f7896g = c0340s;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("s", "Failed to get reCAPTCHA enterprise token: " + exc.getMessage() + "\n\n Using fallback methods.");
        boolean r9 = this.f7890a.n().r();
        TaskCompletionSource taskCompletionSource = this.f7895f;
        if (!r9) {
            taskCompletionSource.setResult(new N(null, null, null));
        } else {
            this.f7896g.c(this.f7890a, this.f7891b, this.f7892c, this.f7893d, false, this.f7894e, taskCompletionSource);
        }
    }
}
