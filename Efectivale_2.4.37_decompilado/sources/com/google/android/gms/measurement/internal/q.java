package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    final String f8560a;

    /* renamed from: b, reason: collision with root package name */
    final String f8561b;

    /* renamed from: c, reason: collision with root package name */
    final String f8562c;

    /* renamed from: d, reason: collision with root package name */
    final long f8563d;

    /* renamed from: e, reason: collision with root package name */
    final long f8564e;

    /* renamed from: f, reason: collision with root package name */
    final zzau f8565f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(v4 v4Var, String str, String str2, String str3, long j6, long j7, Bundle bundle) {
        zzau zzauVar;
        t1.e.g(str2);
        t1.e.g(str3);
        this.f8560a = str2;
        this.f8561b = str3;
        this.f8562c = true == TextUtils.isEmpty(str) ? null : str;
        this.f8563d = j6;
        this.f8564e = j7;
        if (j7 != 0 && j7 > j6) {
            v4Var.b().w().b("Event created with reverse previous/current timestamps. appId", m3.z(str2));
        }
        if (bundle != null && !bundle.isEmpty()) {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    v4Var.b().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object o6 = v4Var.N().o(next, bundle2.get(next));
                    if (o6 == null) {
                        v4Var.b().w().b("Param value can't be null", v4Var.D().e(next));
                        it.remove();
                    } else {
                        v4Var.N().C(bundle2, next, o6);
                    }
                }
            }
            zzauVar = new zzau(bundle2);
        } else {
            zzauVar = new zzau(new Bundle());
        }
        this.f8565f = zzauVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final q a(v4 v4Var, long j6) {
        return new q(v4Var, this.f8562c, this.f8560a, this.f8561b, this.f8563d, j6, this.f8565f);
    }

    public final String toString() {
        return "Event{appId='" + this.f8560a + "', name='" + this.f8561b + "', params=" + this.f8565f.toString() + "}";
    }

    private q(v4 v4Var, String str, String str2, String str3, long j6, long j7, zzau zzauVar) {
        t1.e.g(str2);
        t1.e.g(str3);
        t1.e.m(zzauVar);
        this.f8560a = str2;
        this.f8561b = str3;
        this.f8562c = true == TextUtils.isEmpty(str) ? null : str;
        this.f8563d = j6;
        this.f8564e = j7;
        if (j7 != 0 && j7 > j6) {
            v4Var.b().w().c("Event created with reverse previous/current timestamps. appId, name", m3.z(str2), m3.z(str3));
        }
        this.f8565f = zzauVar;
    }
}
