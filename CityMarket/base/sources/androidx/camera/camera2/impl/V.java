package androidx.camera.camera2.impl;

import androidx.camera.camera2.pipe.compat.C1386n;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.camera2.pipe.t.a f11916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E.L f11917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f11918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1386n f11919e;

    public /* synthetic */ V(androidx.camera.camera2.pipe.t.a aVar, E.L l9, long j10, C1386n c1386n, int i10) {
        this.f11915a = i10;
        this.f11916b = aVar;
        this.f11917c = l9;
        this.f11918d = j10;
        this.f11919e = c1386n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11915a) {
            case 0:
                this.f11916b.D(this.f11917c, this.f11918d, this.f11919e);
                break;
            default:
                this.f11916b.u(this.f11917c, this.f11918d, this.f11919e);
                break;
        }
    }
}
