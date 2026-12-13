package H6;

import Y6.i;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.google.firebase.storage.t;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import l5.g;
import s4.AbstractC1237a;
import s4.C1238b;
import s4.ResultReceiverC1239c;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2858a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2859b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2860c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2861d;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i9) {
        this.f2858a = i9;
        this.f2859b = obj;
        this.f2860c = obj2;
        this.f2861d = obj3;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        Task task2;
        switch (this.f2858a) {
            case 0:
                k.f(task, "task");
                i iVar = (i) this.f2860c;
                c cVar = (c) this.f2859b;
                if (!cVar.a(iVar)) {
                    if (!task.isSuccessful()) {
                        Log.w("InAppReviewPlugin", "onComplete: Unsuccessfully requested review flow");
                        iVar.a(null, "error", "In-App Review API unavailable");
                        break;
                    } else {
                        Log.i("InAppReviewPlugin", "onComplete: Successfully requested review flow");
                        AbstractC1237a abstractC1237a = (AbstractC1237a) task.getResult();
                        AbstractActivityC0918A abstractActivityC0918A = cVar.f2866c;
                        k.c(abstractActivityC0918A);
                        g gVar = (g) this.f2861d;
                        C1238b c1238b = (C1238b) abstractC1237a;
                        if (c1238b.f16026b) {
                            task2 = Tasks.forResult(null);
                        } else {
                            Intent intent = new Intent(abstractActivityC0918A, (Class<?>) PlayCoreDialogWrapperActivity.class);
                            intent.putExtra("confirmation_intent", c1238b.f16025a);
                            intent.putExtra("window_flags", abstractActivityC0918A.getWindow().getDecorView().getWindowSystemUiVisibility());
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            intent.putExtra("result_receiver", new ResultReceiverC1239c((Handler) gVar.f14179c, taskCompletionSource));
                            abstractActivityC0918A.startActivity(intent);
                            task2 = taskCompletionSource.getTask();
                        }
                        k.e(task2, "launchReviewFlow(...)");
                        task2.addOnCompleteListener(new b(iVar, 1));
                        break;
                    }
                }
                break;
            default:
                Continuation continuation = (Continuation) this.f2860c;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f2861d;
                t tVar = (t) this.f2859b;
                tVar.getClass();
                try {
                    Object then = continuation.then(tVar);
                    if (!taskCompletionSource2.getTask().isComplete()) {
                        taskCompletionSource2.setResult(then);
                        break;
                    }
                } catch (RuntimeExecutionException e9) {
                    if (e9.getCause() instanceof Exception) {
                        taskCompletionSource2.setException((Exception) e9.getCause());
                        return;
                    } else {
                        taskCompletionSource2.setException(e9);
                    }
                } catch (Exception e10) {
                    taskCompletionSource2.setException(e10);
                    return;
                }
                break;
        }
    }
}
