package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class ai extends v4.u {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ aj f10635a;

    /* renamed from: b, reason: collision with root package name */
    private final v4.y f10636b;

    /* renamed from: c, reason: collision with root package name */
    private final TaskCompletionSource f10637c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(aj ajVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.f10635a = ajVar;
        this.f10636b = new v4.y("OnRequestIntegrityTokenCallback");
        this.f10637c = taskCompletionSource;
    }

    @Override // v4.v
    public final void b(Bundle bundle) {
        k kVar;
        String str;
        this.f10635a.f10638a.d(this.f10637c);
        this.f10636b.b("onRequestIntegrityToken", new Object[0]);
        kVar = this.f10635a.f10642e;
        com.google.android.gms.common.api.j a2 = kVar.a(bundle);
        if (a2 != null) {
            this.f10637c.trySetException(a2);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f10637c.trySetException(new IntegrityServiceException(-100, null));
            return;
        }
        long j9 = bundle.getLong("request.token.sid");
        str = this.f10635a.f10640c;
        ah ahVar = new ah(this, str, j9);
        TaskCompletionSource taskCompletionSource = this.f10637c;
        a aVar = new a();
        aVar.b(string);
        aVar.a(ahVar);
        taskCompletionSource.trySetResult(aVar.c());
    }
}
