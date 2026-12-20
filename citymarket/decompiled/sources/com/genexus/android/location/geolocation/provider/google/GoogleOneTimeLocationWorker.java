package com.genexus.android.location.geolocation.provider.google;

import aa.k;
import android.content.Context;
import androidx.work.WorkerParameters;
import com.genexus.android.location.geolocation.provider.OneTimeLocationWorker;
import w5.b;

/* loaded from: classes.dex */
public final class GoogleOneTimeLocationWorker extends OneTimeLocationWorker {

    /* renamed from: f, reason: collision with root package name */
    private final b f7758f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleOneTimeLocationWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k.f(context, "context");
        k.f(workerParameters, "workerParams");
        this.f7758f = new b(context);
    }

    @Override // com.genexus.android.location.geolocation.provider.OneTimeLocationWorker
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public b d() {
        return this.f7758f;
    }
}
