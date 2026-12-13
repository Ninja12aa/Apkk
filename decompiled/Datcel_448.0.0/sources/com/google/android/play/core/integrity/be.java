package com.google.android.play.core.integrity;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class be extends v4.z {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f10677a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ bn f10678b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(bn bnVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.f10678b = bnVar;
        this.f10677a = context;
    }

    @Override // v4.z
    public final void b() {
        TaskCompletionSource taskCompletionSource;
        int i9;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        Context context = this.f10677a;
        taskCompletionSource = this.f10678b.f10704d;
        v4.y yVar = v4.f.f17127a;
        try {
            packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            applicationInfo = packageInfo.applicationInfo;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (applicationInfo != null && applicationInfo.enabled && v4.f.a(packageInfo.signatures)) {
            i9 = packageInfo.versionCode;
            taskCompletionSource.trySetResult(Integer.valueOf(i9));
        }
        i9 = 0;
        taskCompletionSource.trySetResult(Integer.valueOf(i9));
    }
}
