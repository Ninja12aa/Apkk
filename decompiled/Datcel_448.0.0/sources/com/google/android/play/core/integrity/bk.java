package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bk extends bi {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f10695c;

    /* renamed from: d, reason: collision with root package name */
    private final v4.y f10696d;

    /* renamed from: e, reason: collision with root package name */
    private final long f10697e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(bn bnVar, TaskCompletionSource taskCompletionSource, long j9) {
        super(bnVar, taskCompletionSource);
        this.f10695c = bnVar;
        this.f10696d = new v4.y("OnRequestIntegrityTokenCallback");
        this.f10697e = j9;
    }

    @Override // com.google.android.play.core.integrity.bi, v4.q
    public final void c(Bundle bundle) {
        k kVar;
        String str;
        super.c(bundle);
        this.f10696d.b("onRequestExpressIntegrityToken", new Object[0]);
        kVar = this.f10695c.f10706f;
        com.google.android.gms.common.api.j a2 = kVar.a(bundle);
        if (a2 != null) {
            this.f10692a.trySetException(a2);
            return;
        }
        long j9 = bundle.getLong("request.token.sid");
        str = this.f10695c.f10703c;
        bj bjVar = new bj(this, str, j9);
        TaskCompletionSource taskCompletionSource = this.f10692a;
        b bVar = new b();
        bVar.b(bundle.getString("token"));
        bVar.a(bjVar);
        taskCompletionSource.trySetResult(bVar.c());
    }
}
