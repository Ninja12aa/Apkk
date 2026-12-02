package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ha {

    /* renamed from: a, reason: collision with root package name */
    private final v4 f8318a;

    public ha(v4 v4Var) {
        this.f8318a = v4Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(String str, Bundle bundle) {
        String uri;
        this.f8318a.a().h();
        if (!this.f8318a.o()) {
            if (bundle.isEmpty()) {
                uri = null;
            } else {
                if (true == str.isEmpty()) {
                    str = "auto";
                }
                Uri.Builder builder = new Uri.Builder();
                builder.path(str);
                for (String str2 : bundle.keySet()) {
                    builder.appendQueryParameter(str2, bundle.getString(str2));
                }
                uri = builder.build().toString();
            }
            if (!TextUtils.isEmpty(uri)) {
                this.f8318a.F().f8133u.b(uri);
                this.f8318a.F().f8134v.b(this.f8318a.c().a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        String str;
        this.f8318a.a().h();
        if (!d()) {
            return;
        }
        if (e()) {
            this.f8318a.F().f8133u.b(null);
            Bundle bundle = new Bundle();
            bundle.putString("source", "(not set)");
            bundle.putString("medium", "(not set)");
            bundle.putString("_cis", "intent");
            bundle.putLong("_cc", 1L);
            this.f8318a.I().u("auto", "_cmpx", bundle);
        } else {
            String a7 = this.f8318a.F().f8133u.a();
            if (TextUtils.isEmpty(a7)) {
                this.f8318a.b().t().a("Cache still valid but referrer not found");
            } else {
                long a8 = ((this.f8318a.F().f8134v.a() / 3600000) - 1) * 3600000;
                Uri parse = Uri.parse(a7);
                Bundle bundle2 = new Bundle();
                Pair pair = new Pair(parse.getPath(), bundle2);
                for (String str2 : parse.getQueryParameterNames()) {
                    bundle2.putString(str2, parse.getQueryParameter(str2));
                }
                ((Bundle) pair.second).putLong("_cc", a8);
                Object obj = pair.first;
                if (obj == null) {
                    str = "app";
                } else {
                    str = (String) obj;
                }
                this.f8318a.I().u(str, "_cmp", (Bundle) pair.second);
            }
            this.f8318a.F().f8133u.b(null);
        }
        this.f8318a.F().f8134v.b(0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        if (d() && e()) {
            this.f8318a.F().f8133u.b(null);
        }
    }

    final boolean d() {
        if (this.f8318a.F().f8134v.a() > 0) {
            return true;
        }
        return false;
    }

    final boolean e() {
        if (!d() || this.f8318a.c().a() - this.f8318a.F().f8134v.a() <= this.f8318a.z().r(null, b3.S)) {
            return false;
        }
        return true;
    }
}
