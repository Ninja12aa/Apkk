package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class W implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f10037a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0564x f10038b;

    public W(C0564x c0564x, TaskCompletionSource taskCompletionSource) {
        this.f10037a = taskCompletionSource;
        Objects.requireNonNull(c0564x);
        this.f10038b = c0564x;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        ((Map) this.f10038b.f10079b).remove(this.f10037a);
    }
}
