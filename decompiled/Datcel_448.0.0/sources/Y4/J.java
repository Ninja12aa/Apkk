package Y4;

import android.app.Activity;
import android.text.TextUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.firebase.auth.FirebaseAuth;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final /* synthetic */ class J implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ C0340s f7912a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ TaskCompletionSource f7913b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ FirebaseAuth f7914c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Activity f7915d;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean isSuccessful = task.isSuccessful();
        TaskCompletionSource taskCompletionSource = this.f7913b;
        if (isSuccessful && task.getResult() != null && !TextUtils.isEmpty(((IntegrityTokenResponse) task.getResult()).token())) {
            taskCompletionSource.setResult(new N(null, ((IntegrityTokenResponse) task.getResult()).token(), null));
            return;
        }
        U4.e.o("Play Integrity Token fetch failed, falling back to Recaptcha", task.getException() == null ? StringUtils.EMPTY : task.getException().getMessage(), "s");
        C0340s c0340s = this.f7912a;
        FirebaseAuth firebaseAuth = this.f7914c;
        Activity activity = this.f7915d;
        c0340s.getClass();
        C0340s.b(firebaseAuth, activity, taskCompletionSource);
    }
}
