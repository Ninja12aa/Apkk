package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzbr;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c4 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzbr f8160b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ ServiceConnection f8161e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ d4 f8162f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c4(d4 d4Var, zzbr zzbrVar, ServiceConnection serviceConnection) {
        this.f8162f = d4Var;
        this.f8160b = zzbrVar;
        this.f8161e = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        d4 d4Var = this.f8162f;
        e4 e4Var = d4Var.f8182b;
        str = d4Var.f8181a;
        zzbr zzbrVar = this.f8160b;
        ServiceConnection serviceConnection = this.f8161e;
        e4Var.f8219a.a().h();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        Bundle bundle2 = null;
        try {
            Bundle zzd = zzbrVar.zzd(bundle);
            if (zzd == null) {
                e4Var.f8219a.b().r().a("Install Referrer Service returned a null response");
            } else {
                bundle2 = zzd;
            }
        } catch (Exception e6) {
            e4Var.f8219a.b().r().b("Exception occurred while retrieving the Install Referrer", e6.getMessage());
        }
        e4Var.f8219a.a().h();
        v4.t();
        if (bundle2 != null) {
            long j6 = bundle2.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j6 == 0) {
                e4Var.f8219a.b().w().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundle2.getString("install_referrer");
                if (string != null && !string.isEmpty()) {
                    e4Var.f8219a.b().v().b("InstallReferrer API result", string);
                    Bundle t02 = e4Var.f8219a.N().t0(Uri.parse("?".concat(string)));
                    if (t02 == null) {
                        e4Var.f8219a.b().r().a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = t02.getString("medium");
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j7 = bundle2.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j7 == 0) {
                                e4Var.f8219a.b().r().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                t02.putLong("click_timestamp", j7);
                            }
                        }
                        if (j6 == e4Var.f8219a.F().f8118f.a()) {
                            e4Var.f8219a.b().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (e4Var.f8219a.o()) {
                            e4Var.f8219a.F().f8118f.b(j6);
                            e4Var.f8219a.b().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            t02.putString("_cis", "referrer API v2");
                            e4Var.f8219a.I().t("auto", "_cmp", t02, str);
                        }
                    }
                } else {
                    e4Var.f8219a.b().r().a("No referrer defined in Install Referrer response");
                }
            }
        }
        z1.a.b().c(e4Var.f8219a.f(), serviceConnection);
    }
}
