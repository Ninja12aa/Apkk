package androidx.camera.camera2.impl;

import O.AbstractC0961l;
import androidx.camera.core.UseCase;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1314g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12177c;

    public /* synthetic */ RunnableC1314g(Object obj, int i10, int i11) {
        this.f12175a = i11;
        this.f12177c = obj;
        this.f12176b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f12176b;
        Object obj = this.f12177c;
        switch (this.f12175a) {
            case 0:
                C1322k.a aVar = C1322k.f12233d;
                ((AbstractC0961l) obj).a(i10);
                break;
            default:
                androidx.camera.core.p0.d dVar = (androidx.camera.core.p0.d) obj;
                if (dVar.f13915c.get()) {
                    ((UseCase) ((I9.a) dVar.f13913a).f3101b).y(i10);
                }
                break;
        }
    }
}
