package com.google.android.recaptcha.internal;

import Q7.H;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class zzas {
    public static final Task zza(H h9) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(new CancellationTokenSource().getToken());
        h9.invokeOnCompletion(new zzar(taskCompletionSource, h9));
        return taskCompletionSource.getTask();
    }
}
