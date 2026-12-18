package androidx.work.impl.utils;

import androidx.work.WorkerParameters;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class i implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private k0.g f5280b;

    /* renamed from: e, reason: collision with root package name */
    private String f5281e;

    /* renamed from: f, reason: collision with root package name */
    private WorkerParameters.a f5282f;

    public i(k0.g gVar, String str, WorkerParameters.a aVar) {
        this.f5280b = gVar;
        this.f5281e = str;
        this.f5282f = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5280b.o().k(this.f5281e, this.f5282f);
    }
}
