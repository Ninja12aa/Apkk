package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class w6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f8804b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Uri f8805e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8806f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f8807g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ y6 f8808h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w6(y6 y6Var, boolean z6, Uri uri, String str, String str2) {
        this.f8808h = y6Var;
        this.f8804b = z6;
        this.f8805e = uri;
        this.f8806f = str;
        this.f8807g = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d3 A[Catch: RuntimeException -> 0x006c, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x006c, blocks: (B:3:0x0011, B:9:0x0089, B:11:0x0097, B:14:0x00a4, B:16:0x00aa, B:17:0x00bf, B:18:0x00cb, B:23:0x00d3, B:27:0x00fa, B:28:0x0118, B:30:0x0107, B:31:0x011f, B:33:0x0125, B:35:0x012b, B:37:0x0131, B:39:0x0137, B:41:0x013f, B:43:0x0147, B:45:0x014d, B:48:0x0154, B:50:0x002e, B:52:0x0034, B:54:0x003a, B:56:0x0040, B:58:0x0046, B:60:0x004e, B:62:0x0056, B:64:0x005e, B:65:0x006f, B:67:0x007f), top: B:2:0x0011 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bundle t02;
        Bundle t03;
        y6 y6Var = this.f8808h;
        boolean z6 = this.f8804b;
        Uri uri = this.f8805e;
        String str = this.f8806f;
        String str2 = this.f8807g;
        y6Var.f8844b.h();
        try {
            ba N = y6Var.f8844b.f8546a.N();
            if (!TextUtils.isEmpty(str2)) {
                if (!str2.contains("gclid") && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_id") && !str2.contains("dclid") && !str2.contains("srsltid")) {
                    N.f8546a.b().q().a("Activity created with data 'referrer' without required params");
                } else {
                    t02 = N.t0(Uri.parse("https://google.com/search?".concat(str2)));
                    if (t02 != null) {
                        t02.putString("_cis", "referrer");
                    }
                    if (z6 && (t03 = y6Var.f8844b.f8546a.N().t0(uri)) != null) {
                        t03.putString("_cis", "intent");
                        if (!t03.containsKey("gclid") && t02 != null && t02.containsKey("gclid")) {
                            t03.putString("_cer", String.format("gclid=%s", t02.getString("gclid")));
                        }
                        y6Var.f8844b.u(str, "_cmp", t03);
                        y6Var.f8844b.f8877n.a(str, t03);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        y6Var.f8844b.f8546a.b().q().b("Activity created with referrer", str2);
                        if (y6Var.f8844b.f8546a.z().B(null, b3.f8063a0)) {
                            if (t02 != null) {
                                y6Var.f8844b.u(str, "_cmp", t02);
                                y6Var.f8844b.f8877n.a(str, t02);
                            } else {
                                y6Var.f8844b.f8546a.b().q().b("Referrer does not contain valid parameters", str2);
                            }
                            y6Var.f8844b.K("auto", "_ldl", null, true);
                            return;
                        }
                        if (str2.contains("gclid") && (str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_term") || str2.contains("utm_content"))) {
                            if (!TextUtils.isEmpty(str2)) {
                                y6Var.f8844b.K("auto", "_ldl", str2, true);
                                return;
                            }
                            return;
                        }
                        y6Var.f8844b.f8546a.b().q().a("Activity created with data 'referrer' without required params");
                        return;
                    }
                    return;
                }
            }
            t02 = null;
            if (z6) {
                t03.putString("_cis", "intent");
                if (!t03.containsKey("gclid")) {
                    t03.putString("_cer", String.format("gclid=%s", t02.getString("gclid")));
                }
                y6Var.f8844b.u(str, "_cmp", t03);
                y6Var.f8844b.f8877n.a(str, t03);
            }
            if (TextUtils.isEmpty(str2)) {
            }
        } catch (RuntimeException e6) {
            y6Var.f8844b.f8546a.b().r().b("Throwable caught in handleReferrerForOnActivityCreated", e6);
        }
    }
}
