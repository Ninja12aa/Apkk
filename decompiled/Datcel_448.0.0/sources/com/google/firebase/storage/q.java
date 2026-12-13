package com.google.firebase.storage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f11051a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f11052b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f11053c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationTokenSource f11054d;

    public /* synthetic */ q(t tVar, Continuation continuation, TaskCompletionSource taskCompletionSource, CancellationTokenSource cancellationTokenSource) {
        this.f11051a = tVar;
        this.f11052b = continuation;
        this.f11053c = taskCompletionSource;
        this.f11054d = cancellationTokenSource;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        Continuation continuation = this.f11052b;
        TaskCompletionSource taskCompletionSource = this.f11053c;
        t tVar = this.f11051a;
        tVar.getClass();
        try {
            Task task2 = (Task) continuation.then(tVar);
            if (taskCompletionSource.getTask().isComplete()) {
                return;
            }
            if (task2 == null) {
                taskCompletionSource.setException(new NullPointerException("Continuation returned null"));
                return;
            }
            task2.addOnSuccessListener(new F6.d(taskCompletionSource, 6));
            task2.addOnFailureListener(new F6.g(taskCompletionSource, 1));
            task2.addOnCanceledListener(new p(this.f11054d));
        } catch (RuntimeExecutionException e9) {
            if (e9.getCause() instanceof Exception) {
                taskCompletionSource.setException((Exception) e9.getCause());
            } else {
                taskCompletionSource.setException(e9);
            }
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }
}
