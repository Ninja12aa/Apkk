package androidx.work.impl.utils;

import androidx.work.WorkerParameters;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
