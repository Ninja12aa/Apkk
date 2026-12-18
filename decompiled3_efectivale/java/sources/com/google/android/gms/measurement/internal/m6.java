package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class m6 implements zzlg {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ z6 f8443a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m6(z6 z6Var) {
        this.f8443a = z6Var;
    }

    @Override // com.google.android.gms.measurement.internal.zzlg
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f8443a.t("auto", "_err", bundle, str);
        } else {
            this.f8443a.r("auto", "_err", bundle);
        }
    }
}
