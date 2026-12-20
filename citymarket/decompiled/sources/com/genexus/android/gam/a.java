package com.genexus.android.gam;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.genexus.android.core.activities.d0;
import n5.p;
import u3.g0;
import x3.r;
import x3.v;
import y3.w;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: com.genexus.android.gam.a$a, reason: collision with other inner class name */
    class C0123a extends p.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Uri f7650b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f7651c;

        C0123a(Uri uri, Activity activity) {
            this.f7650b = uri;
            this.f7651c = activity;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public r d() {
            return g0.f34456a.get().A().a(this.f7650b.toString());
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(r rVar) {
            Intent intent = new Intent();
            intent.putExtra("com.artech.android.gam.AuthBrowserHelper.EXTERNAL_LOGIN_RESULT", rVar);
            AuthManagementActivity.f7646d = intent;
            AuthManagementActivity.f7647e = -1;
            this.f7651c.setResult(-1, intent);
            this.f7651c.finish();
        }
    }

    public static void a(Activity activity, Uri uri) {
        p.f(new C0123a(uri, activity));
    }

    public static String b() {
        if (!d() || !v.d(g0.f34456a.get().g())) {
            return null;
        }
        return "gxgam" + g0.f34456a.get().g();
    }

    public static void c(Activity activity, Uri uri) {
        Intent i10;
        Intent t10 = d0.t(activity, uri);
        if (!d() || new w(activity).e(t10, 65536L) == null) {
            i10 = d0.i(activity, uri.toString());
            i10.putExtra("com.artech.android.gam.AuthBrowserHelper.IS_EXTERNAL_LOGIN", true);
        } else {
            i10 = AuthManagementActivity.b(activity, t10);
        }
        activity.startActivityForResult(i10, 31);
    }

    private static boolean d() {
        Context i10 = g0.f34456a.i();
        return new w(i10).d(d0.t(i10, Uri.parse("https://www.genexus.com/")), 0L).size() != 0;
    }
}
