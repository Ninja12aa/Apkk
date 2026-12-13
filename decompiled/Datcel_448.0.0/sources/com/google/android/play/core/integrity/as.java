package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* loaded from: classes.dex */
final class as extends v4.w {

    /* renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f10656a;

    /* renamed from: b, reason: collision with root package name */
    final v4.d f10657b;

    /* renamed from: c, reason: collision with root package name */
    private final v4.y f10658c;

    /* renamed from: d, reason: collision with root package name */
    private final String f10659d;

    /* renamed from: e, reason: collision with root package name */
    private final k f10660e;

    /* renamed from: f, reason: collision with root package name */
    private final Activity f10661f;

    public as(Context context, k kVar, Activity activity, TaskCompletionSource taskCompletionSource, v4.d dVar) {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
        this.f10658c = new v4.y("RequestDialogCallbackImpl");
        this.f10659d = context.getPackageName();
        this.f10660e = kVar;
        this.f10656a = taskCompletionSource;
        this.f10661f = activity;
        this.f10657b = dVar;
    }

    @Override // v4.x
    public final void b(Bundle bundle) {
        this.f10657b.d(this.f10656a);
        this.f10658c.b("onRequestDialog(%s)", this.f10659d);
        com.google.android.gms.common.api.j a2 = this.f10660e.a(bundle);
        if (a2 != null) {
            this.f10656a.trySetException(a2);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            v4.y yVar = this.f10658c;
            Object[] objArr = {this.f10659d};
            yVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", v4.y.c(yVar.f17136a, "onRequestDialog(%s): got null dialog intent", objArr));
            }
            this.f10656a.trySetResult(0);
            return;
        }
        Intent intent = new Intent(this.f10661f, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(536870912);
        intent.putExtra("result_receiver", new ar(this, this.f10657b.a()));
        v4.y yVar2 = this.f10658c;
        Object[] objArr2 = new Object[0];
        yVar2.getClass();
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", v4.y.c(yVar2.f17136a, "Starting dialog intent...", objArr2));
        }
        this.f10661f.startActivityForResult(intent, 0);
    }
}
