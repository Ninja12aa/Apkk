package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* loaded from: classes.dex */
abstract class y {

    /* renamed from: b, reason: collision with root package name */
    private final String f10746b;

    /* renamed from: c, reason: collision with root package name */
    private final long f10747c;

    /* renamed from: e, reason: collision with root package name */
    private boolean f10749e;

    /* renamed from: a, reason: collision with root package name */
    private final v4.y f10745a = new v4.y("IntegrityDialogWrapper");

    /* renamed from: d, reason: collision with root package name */
    private final Object f10748d = new Object();

    public y(String str, long j9) {
        this.f10746b = str;
        this.f10747c = j9;
    }

    public final Task a(Activity activity, int i9) {
        synchronized (this.f10748d) {
            try {
                if (this.f10749e) {
                    return Tasks.forResult(0);
                }
                this.f10749e = true;
                v4.y yVar = this.f10745a;
                Object[] objArr = {Integer.valueOf(i9)};
                yVar.getClass();
                if (Log.isLoggable("PlayCore", 3)) {
                    Log.d("PlayCore", v4.y.c(yVar.f17136a, "checkAndShowDialog(%s)", objArr));
                }
                Bundle bundle = new Bundle();
                bundle.putInt("dialog.intent.type", i9);
                bundle.putString("package.name", this.f10746b);
                bundle.putInt("playcore.integrity.version.major", 1);
                bundle.putInt("playcore.integrity.version.minor", 3);
                bundle.putInt("playcore.integrity.version.patch", 0);
                bundle.putLong("request.token.sid", this.f10747c);
                return b(activity, bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
