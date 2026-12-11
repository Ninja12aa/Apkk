package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import m3.C1581a;

/* renamed from: com.google.android.gms.internal.measurement.r5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0943r5 implements m3.j {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7532S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ u.o0 f7533T;

    public /* synthetic */ C0943r5(u.o0 o0Var, int i5) {
        this.f7532S = i5;
        this.f7533T = o0Var;
    }

    @Override // m3.j
    public final Object get() {
        u.o0 o0Var = this.f7533T;
        switch (this.f7532S) {
            case 0:
                Context context = (Context) o0Var.f12061a;
                Object obj = C0952s5.j;
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                    applicationInfo.getClass();
                    return new m3.g(applicationInfo);
                } catch (PackageManager.NameNotFoundException unused) {
                    return C1581a.f10922S;
                }
            default:
                return new m3.g(new G6((m3.j) o0Var.f12062b));
        }
    }
}
