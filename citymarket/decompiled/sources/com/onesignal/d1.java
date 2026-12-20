package com.onesignal;

import android.app.Activity;
import android.os.Build;
import com.onesignal.PermissionsActivity;
import com.onesignal.c;
import com.onesignal.w3;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public final class d1 implements PermissionsActivity.c {

    /* renamed from: a, reason: collision with root package name */
    private static final Set f25029a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f25030b;

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f25031c;

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f25032d;

    public static final class a implements c.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f25033a;

        a(Activity activity) {
            this.f25033a = activity;
        }

        @Override // com.onesignal.c.a
        public void a() {
            i0.f25175a.a(this.f25033a);
            d1 d1Var = d1.f25032d;
            d1.f25030b = true;
        }

        @Override // com.onesignal.c.a
        public void b() {
            d1.f25032d.e(false);
        }
    }

    static {
        d1 d1Var = new d1();
        f25032d = d1Var;
        f25029a = new HashSet();
        PermissionsActivity.e("NOTIFICATION", d1Var);
        f25031c = Build.VERSION.SDK_INT > 32 && OSUtils.o(w3.f25638b) > 32;
    }

    private d1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(boolean z10) {
        Iterator it = f25029a.iterator();
        while (it.hasNext()) {
            ((w3.d0) it.next()).a(z10);
        }
        f25029a.clear();
    }

    private final boolean f() {
        return OSUtils.a(w3.f25638b);
    }

    private final boolean i() {
        Activity R = w3.R();
        if (R == null) {
            return false;
        }
        aa.k.e(R, "OneSignal.getCurrentActivity() ?: return false");
        c cVar = c.f25021a;
        String string = R.getString(v4.f25628e);
        aa.k.e(string, "activity.getString(R.str…ermission_name_for_title)");
        String string2 = R.getString(v4.f25629f);
        aa.k.e(string2, "activity.getString(R.str…mission_settings_message)");
        cVar.a(R, string, string2, new a(R));
        return true;
    }

    @Override // com.onesignal.PermissionsActivity.c
    public void a() {
        w3.m1();
        e(true);
    }

    @Override // com.onesignal.PermissionsActivity.c
    public void b(boolean z10) {
        if (z10 && i()) {
            return;
        }
        e(false);
    }

    public final void g() {
        if (f25030b) {
            f25030b = false;
            e(f());
        }
    }

    public final void h(boolean z10, w3.d0 d0Var) {
        if (d0Var != null) {
            f25029a.add(d0Var);
        }
        if (f()) {
            e(true);
            return;
        }
        if (f25031c) {
            PermissionsActivity.i(z10, "NOTIFICATION", "android.permission.POST_NOTIFICATIONS", d1.class);
        } else if (z10) {
            i();
        } else {
            e(false);
        }
    }
}
