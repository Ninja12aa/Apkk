package com.huawei.hms.base.log;

import android.content.Context;

/* JADX INFO: compiled from: ExtLogNode.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f22668a;

    public a(O8.a aVar) {
    }

    @Override // com.huawei.hms.base.log.d
    public void a(Context context, String str) {
        d dVar = this.f22668a;
        if (dVar != null) {
            dVar.a(context, str);
        }
    }

    @Override // com.huawei.hms.base.log.d
    public void a(d dVar) {
        this.f22668a = dVar;
    }

    @Override // com.huawei.hms.base.log.d
    public void a(String str, int i10, String str2, String str3) {
        d dVar = this.f22668a;
        if (dVar != null) {
            dVar.a(str, i10, str2, str3);
        }
    }
}
