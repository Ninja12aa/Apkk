package com.genexus.android.location.geolocation.provider.system;

import aa.k;
import android.content.Context;
import androidx.work.WorkerParameters;
import com.genexus.android.location.geolocation.provider.OneTimeLocationWorker;
import x5.a;

/* loaded from: classes.dex */
public final class SystemOneTimeLocationWorker extends OneTimeLocationWorker {

    /* renamed from: f, reason: collision with root package name */
    private final a f7760f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemOneTimeLocationWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k.f(context, "context");
        k.f(workerParameters, "workerParams");
        this.f7760f = new a(context);
    }

    @Override // com.genexus.android.location.geolocation.provider.OneTimeLocationWorker
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a d() {
        return this.f7760f;
    }
}
