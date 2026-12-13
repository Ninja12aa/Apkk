package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import r2.AbstractC1195i;
import v4.B;

/* loaded from: classes.dex */
final class bn {

    /* renamed from: a, reason: collision with root package name */
    final v4.d f10701a;

    /* renamed from: b, reason: collision with root package name */
    private final v4.y f10702b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10703c;

    /* renamed from: d, reason: collision with root package name */
    private final TaskCompletionSource f10704d;

    /* renamed from: e, reason: collision with root package name */
    private final at f10705e;

    /* renamed from: f, reason: collision with root package name */
    private final k f10706f;

    public bn(Context context, v4.y yVar, at atVar, k kVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f10704d = taskCompletionSource;
        this.f10703c = context.getPackageName();
        this.f10702b = yVar;
        this.f10705e = atVar;
        this.f10706f = kVar;
        v4.d dVar = new v4.d(context, yVar, "ExpressIntegrityService", bo.f10707a, new B() { // from class: com.google.android.play.core.integrity.bd
            @Override // v4.B
            public final Object a(IBinder iBinder) {
                int i9 = v4.n.f17134k;
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
                return queryLocalInterface instanceof v4.o ? (v4.o) queryLocalInterface : new v4.m(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
            }
        });
        this.f10701a = dVar;
        dVar.a().post(new be(this, taskCompletionSource, context));
    }

    public static Bundle a(bn bnVar, String str, long j9, long j10, int i9) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bnVar.f10703c);
        bundle.putLong("cloud.prj", j9);
        bundle.putString("nonce", str);
        bundle.putLong("warm.up.sid", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new v4.l(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(AbstractC1195i.b(arrayList)));
        return bundle;
    }

    public static Bundle b(bn bnVar, long j9, int i9) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bnVar.f10703c);
        bundle.putLong("cloud.prj", j9);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new v4.l(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(AbstractC1195i.b(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ boolean k(bn bnVar) {
        return bnVar.f10704d.getTask().isSuccessful() && ((Integer) bnVar.f10704d.getTask().getResult()).intValue() == 0;
    }

    public final Task c(Activity activity, Bundle bundle) {
        int i9 = bundle.getInt("dialog.intent.type");
        this.f10702b.b("requestAndShowDialog(%s)", Integer.valueOf(i9));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f10701a.c(new bh(this, taskCompletionSource, bundle, activity, taskCompletionSource, i9), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task d(String str, long j9, long j10, int i9) {
        this.f10702b.b("requestExpressIntegrityToken(%s)", Long.valueOf(j10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f10701a.c(new bg(this, taskCompletionSource, 0, str, j9, j10, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task e(long j9, int i9) {
        this.f10702b.b("warmUpIntegrityToken(%s)", Long.valueOf(j9));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f10701a.c(new bf(this, taskCompletionSource, 0, j9, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
