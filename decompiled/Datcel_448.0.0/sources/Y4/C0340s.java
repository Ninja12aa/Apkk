package Y4;

import X4.C0311k;
import X4.C0313m;
import X4.C0316p;
import android.app.Activity;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.android.gms.internal.p002firebaseauthapi.zzafr;
import com.google.android.gms.internal.p002firebaseauthapi.zzagd;
import com.google.android.gms.internal.p002firebaseauthapi.zzahj;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.FirebaseAuth;
import org.apache.tika.utils.StringUtils;
import s0.C1227b;

/* renamed from: Y4.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0340s implements Continuation {

    /* renamed from: c, reason: collision with root package name */
    public static final C0340s f8007c = new C0340s(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8008a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8009b;

    public /* synthetic */ C0340s(int i9) {
        this.f8008a = i9;
    }

    public static void b(FirebaseAuth firebaseAuth, Activity activity, TaskCompletionSource taskCompletionSource) {
        Task forException;
        if (activity == null) {
            taskCompletionSource.setException(new C0311k("ERROR_MISSING_ACTIVITY", "App verification failed - a valid Activity is required to complete the Recaptcha flow"));
            return;
        }
        Q4.i iVar = firebaseAuth.f10922a;
        iVar.b();
        z.b(iVar.f5448a, firebaseAuth);
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (D2.p.f1422d == null) {
            D2.p pVar = new D2.p(7);
            pVar.f1424b = false;
            D2.p.f1422d = pVar;
        }
        D2.p pVar2 = D2.p.f1422d;
        if (pVar2.f1424b) {
            forException = Tasks.forException(zzaei.zza(new Status(17057, "reCAPTCHA flow already in progress", null, null)));
        } else {
            J5.E e9 = new J5.E(pVar2, activity, taskCompletionSource2);
            pVar2.f1425c = e9;
            C1227b.a(activity).b(e9, new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT"));
            pVar2.f1424b = true;
            new zzafr(firebaseAuth, activity).zza();
            forException = taskCompletionSource2.getTask();
        }
        forException.addOnSuccessListener(new L(1, taskCompletionSource)).addOnFailureListener(new C0336n(taskCompletionSource, 1));
    }

    public Task a(FirebaseAuth firebaseAuth, String str, Activity activity, boolean z8, boolean z9, boolean z10, RecaptchaAction recaptchaAction) {
        C0327e c0327e = firebaseAuth.f10928g;
        I i9 = I.f7909c;
        if (zzagd.zza(firebaseAuth.f10922a) || c0327e.f7961a) {
            return Tasks.forResult(new N(null, null, null));
        }
        Log.i("s", "ForceRecaptchaV2Flow from phoneAuthOptions = " + z9 + ", ForceRecaptchav2Flow from firebaseSettings = " + c0327e.f7962b);
        boolean z11 = z9 || c0327e.f7962b;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        z zVar = i9.f7910a;
        zVar.getClass();
        Task task = System.currentTimeMillis() - zVar.f8026b < 3600000 ? zVar.f8025a : null;
        if (task != null) {
            if (task.isSuccessful()) {
                return Tasks.forResult(new N((String) task.getResult(), null, null));
            }
            Log.e("s", "Error in previous reCAPTCHAV2 flow: " + task.getException().getMessage());
            Log.e("s", "Continuing with application verification as normal");
        }
        if (z11 || z10) {
            c(firebaseAuth, str, activity, z8, z11, i9, taskCompletionSource);
        } else {
            Task c3 = firebaseAuth.c();
            C0324b c0324b = new C0324b();
            c0324b.f7943a = this;
            c0324b.f7944b = taskCompletionSource;
            c0324b.f7945c = firebaseAuth;
            c0324b.f7946d = recaptchaAction;
            c0324b.f7947e = str;
            c0324b.f7948f = activity;
            c0324b.f7949g = z8;
            c0324b.f7950h = i9;
            c3.addOnCompleteListener(c0324b);
        }
        return taskCompletionSource.getTask();
    }

    public void c(FirebaseAuth firebaseAuth, String str, Activity activity, boolean z8, boolean z9, I i9, TaskCompletionSource taskCompletionSource) {
        if (!z8 || z9) {
            b(firebaseAuth, activity, taskCompletionSource);
            return;
        }
        Q4.i iVar = firebaseAuth.f10922a;
        iVar.b();
        IntegrityManager create = IntegrityManagerFactory.create(iVar.f5448a);
        Task<TContinuationResult> continueWithTask = (!TextUtils.isEmpty((String) this.f8009b) ? Tasks.forResult(new zzahj((String) this.f8009b)) : firebaseAuth.f10926e.zza()).continueWithTask(firebaseAuth.f10945z, new K(this, str, create));
        J j9 = new J();
        j9.f7912a = this;
        j9.f7913b = taskCompletionSource;
        j9.f7914c = firebaseAuth;
        j9.f7915d = activity;
        continueWithTask.addOnCompleteListener(j9);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f8008a) {
            case 1:
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    com.google.android.gms.common.internal.D.g(exception);
                    return Tasks.forException(exception);
                }
                String str = ((C0316p) task.getResult()).f7563a;
                C0331i c0331i = (C0331i) this.f8009b;
                com.google.android.gms.common.internal.D.d(str);
                C0333k c0333k = new C0333k();
                c0333k.f7987a = str;
                c0333k.f7991e = c0331i.f7980a;
                return Tasks.forResult(c0333k);
            case 2:
                X4.K k2 = ((C0332j) this.f8009b).f7984d;
                if (k2 == null) {
                    return task;
                }
                if (task.isSuccessful()) {
                    W w9 = (W) task.getResult();
                    return Tasks.forResult(new W(w9.f7940a, w9.f7941b, k2));
                }
                Exception exception2 = task.getException();
                if (exception2 instanceof C0313m) {
                    ((C0313m) exception2).f7560b = k2;
                }
                return Tasks.forException(exception2);
            case 3:
                boolean isSuccessful = task.isSuccessful();
                s8.k kVar = (s8.k) this.f8009b;
                if (isSuccessful) {
                    return kVar.A((String) task.getResult());
                }
                Exception exception3 = task.getException();
                com.google.android.gms.common.internal.D.g(exception3);
                Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + exception3.getMessage() + "\n\n Failing open with a fake token.");
                return kVar.A("NO_RECAPTCHA");
            default:
                if (task.isSuccessful()) {
                    return ((RecaptchaTasksClient) task.getResult()).executeTask((RecaptchaAction) this.f8009b);
                }
                Exception exception4 = task.getException();
                com.google.android.gms.common.internal.D.g(exception4);
                if (!(exception4 instanceof A)) {
                    return Tasks.forException(exception4);
                }
                if (Log.isLoggable("RecaptchaHandler", 4)) {
                    Log.i("RecaptchaHandler", "Ignoring error related to fetching recaptcha config - " + exception4.getMessage());
                }
                return Tasks.forResult(StringUtils.EMPTY);
        }
    }

    public /* synthetic */ C0340s(Object obj, int i9) {
        this.f8008a = i9;
        this.f8009b = obj;
    }
}
