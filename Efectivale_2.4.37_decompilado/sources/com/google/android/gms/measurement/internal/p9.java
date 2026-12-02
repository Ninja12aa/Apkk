package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p9 implements zzlg {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ u9 f8559a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p9(u9 u9Var) {
        this.f8559a = u9Var;
    }

    @Override // com.google.android.gms.measurement.internal.zzlg
    public final void a(String str, String str2, Bundle bundle) {
        v4 v4Var;
        v4 v4Var2;
        if (TextUtils.isEmpty(str)) {
            u9 u9Var = this.f8559a;
            v4Var = u9Var.f8708l;
            if (v4Var != null) {
                v4Var2 = u9Var.f8708l;
                v4Var2.b().r().b("AppId not known when logging event", "_err");
                return;
            }
            return;
        }
        this.f8559a.a().z(new o9(this, str, "_err", bundle));
    }
}
