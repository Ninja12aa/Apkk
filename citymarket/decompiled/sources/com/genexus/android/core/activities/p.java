package com.genexus.android.core.activities;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import x2.h1;
import x2.n0;

/* loaded from: classes.dex */
public class p implements c0 {

    class a implements n0.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f6642a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h1 f6643b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ r3.b f6644c;

        a(Uri uri, h1 h1Var, r3.b bVar) {
            this.f6642a = uri;
            this.f6643b = h1Var;
            this.f6644c = bVar;
        }

        @Override // x2.n0.a
        public void a(boolean z10, List list) {
            if (list.size() > 1 && (list.get(1) instanceof String) && u3.g0.f34473r.y((String) list.get(1), false)) {
                return;
            }
            p.this.d(this.f6642a, this.f6643b, this.f6644c);
        }
    }

    private boolean c(Uri uri, h1 h1Var, r3.b bVar) {
        x2.j0 R;
        String e10 = e(uri);
        if (e10 == null || (R = x2.j0.R(h1Var, bVar, e10, true)) == null) {
            return false;
        }
        new x2.d(R).C();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Uri uri, h1 h1Var, r3.b bVar) {
        Intent createChooser;
        if (c(uri, h1Var, bVar) || h1Var.e() == null) {
            return;
        }
        Activity e10 = h1Var.e();
        if (n5.f.k(uri.getScheme().toLowerCase())) {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            ArrayList arrayList = new ArrayList();
            Iterator it = new y3.w(e10).d(intent, 0L).iterator();
            while (it.hasNext()) {
                String str = ((ResolveInfo) it.next()).activityInfo.packageName;
                if (!str.equals(e10.getPackageName())) {
                    Intent intent2 = new Intent("android.intent.action.VIEW", uri);
                    intent2.setPackage(str);
                    arrayList.add(intent2);
                }
            }
            if (arrayList.size() == 1) {
                createChooser = (Intent) arrayList.get(0);
            } else {
                if (arrayList.size() <= 1) {
                    return;
                }
                createChooser = Intent.createChooser((Intent) arrayList.remove(0), u3.g0.f34473r.q(i2.w.G));
                createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
            }
            e10.startActivity(createChooser);
        }
    }

    private String e(Uri uri) {
        String i10 = i(f(uri));
        if (i10 == null) {
            return null;
        }
        if (!x3.v.d(uri.getQuery())) {
            return i10;
        }
        return i10 + "?" + uri.getQuery().replace('&', ',');
    }

    private String f(Uri uri) {
        for (String str : u3.g0.f34456a.get().n().k("DeepLinkBaseURL").split(";", -1)) {
            if (uri.toString().startsWith(str)) {
                String replaceFirst = uri.toString().substring(str.length()).replaceFirst("^/+", "");
                int indexOf = replaceFirst.indexOf(63);
                return indexOf >= 0 ? replaceFirst.substring(0, indexOf) : replaceFirst;
            }
        }
        return null;
    }

    private String g(Uri uri) {
        return uri.getQueryParameter("otp");
    }

    private boolean h(Uri uri) {
        String g10;
        return (!uri.toString().contains("/oauth/gam/signin?uotp=auth&state=") || (g10 = g(uri)) == null || g10.isEmpty()) ? false : true;
    }

    private String i(String str) {
        return u3.g0.f34456a.getDefinition().k(str);
    }

    private boolean j(Uri uri) {
        for (String str : u3.g0.f34456a.get().n().k("DeepLinkBaseURL").split(";", -1)) {
            if (uri.toString().startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.genexus.android.core.activities.c0
    public boolean a(h1 h1Var, Intent intent, r3.b bVar) {
        Uri data = intent.getData();
        if (data == null || !j(data)) {
            return false;
        }
        if (h(data)) {
            u3.g0.f34465j.b("GAM OTP Url isn't automatically handled yet.");
        }
        if (!new x2.n0("GeneXus.SD.DeepLink", "Handle").f(Arrays.asList(data.toString(), Boolean.FALSE), new a(data, h1Var, bVar))) {
            d(data, h1Var, bVar);
        }
        return true;
    }
}
