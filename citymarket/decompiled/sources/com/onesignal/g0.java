package com.onesignal;

import android.app.Activity;
import com.google.android.gms.stats.CodePackage;
import com.onesignal.PermissionsActivity;
import com.onesignal.c;
import com.onesignal.w3;

/* loaded from: classes3.dex */
public final class g0 implements PermissionsActivity.c {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f25133a;

    public static final class a implements c.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f25134a;

        a(Activity activity) {
            this.f25134a = activity;
        }

        @Override // com.onesignal.c.a
        public void a() {
            h0.f25151a.a(this.f25134a);
            f0.n(true, w3.c0.PERMISSION_DENIED);
        }

        @Override // com.onesignal.c.a
        public void b() {
            f0.n(true, w3.c0.PERMISSION_DENIED);
        }
    }

    static {
        g0 g0Var = new g0();
        f25133a = g0Var;
        PermissionsActivity.e(CodePackage.LOCATION, g0Var);
    }

    private g0() {
    }

    private final void c(w3.c0 c0Var) {
        f0.n(true, c0Var);
    }

    private final void e() {
        Activity R = w3.R();
        if (R != null) {
            aa.k.e(R, "OneSignal.getCurrentActivity() ?: return");
            c cVar = c.f25021a;
            String string = R.getString(v4.f25626c);
            aa.k.e(string, "activity.getString(R.str…ermission_name_for_title)");
            String string2 = R.getString(v4.f25627d);
            aa.k.e(string2, "activity.getString(R.str…mission_settings_message)");
            cVar.a(R, string, string2, new a(R));
        }
    }

    @Override // com.onesignal.PermissionsActivity.c
    public void a() {
        c(w3.c0.PERMISSION_GRANTED);
        f0.p();
    }

    @Override // com.onesignal.PermissionsActivity.c
    public void b(boolean z10) {
        c(w3.c0.PERMISSION_DENIED);
        if (z10) {
            e();
        }
        f0.e();
    }

    public final void d(boolean z10, String str) {
        aa.k.f(str, "androidPermissionString");
        PermissionsActivity.i(z10, CodePackage.LOCATION, str, g0.class);
    }
}
