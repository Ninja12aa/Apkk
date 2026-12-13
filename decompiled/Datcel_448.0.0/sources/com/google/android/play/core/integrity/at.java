package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class at {

    /* renamed from: a, reason: collision with root package name */
    private final v4.i f10662a;

    /* renamed from: b, reason: collision with root package name */
    private final v4.i f10663b;

    public at(v4.i iVar, v4.i iVar2) {
        this.f10662a = iVar;
        this.f10663b = iVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, v4.d dVar) {
        Object a2 = this.f10662a.a();
        a2.getClass();
        k kVar = (k) this.f10663b.a();
        kVar.getClass();
        activity.getClass();
        dVar.getClass();
        return new as((Context) a2, kVar, activity, taskCompletionSource, dVar);
    }
}
