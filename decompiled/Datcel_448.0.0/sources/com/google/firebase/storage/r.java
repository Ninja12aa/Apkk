package com.google.firebase.storage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SuccessContinuation f11055a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f11056b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CancellationTokenSource f11057c;

    public /* synthetic */ r(SuccessContinuation successContinuation, TaskCompletionSource taskCompletionSource, CancellationTokenSource cancellationTokenSource) {
        this.f11055a = successContinuation;
        this.f11056b = taskCompletionSource;
        this.f11057c = cancellationTokenSource;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SuccessContinuation successContinuation = this.f11055a;
        TaskCompletionSource taskCompletionSource = this.f11056b;
        try {
            Task then = successContinuation.then((s) obj);
            then.addOnSuccessListener(new F6.d(taskCompletionSource, 6));
            then.addOnFailureListener(new F6.g(taskCompletionSource, 1));
            then.addOnCanceledListener(new p(this.f11057c));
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
