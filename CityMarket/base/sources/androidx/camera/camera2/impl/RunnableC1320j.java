package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import com.google.firebase.crashlytics.internal.common.C2449q;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1320j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12216a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12219d;

    public /* synthetic */ RunnableC1320j(com.google.firebase.crashlytics.internal.common.B b10, long j10, String str) {
        this.f12218c = b10;
        this.f12217b = j10;
        this.f12219d = str;
    }

    public /* synthetic */ RunnableC1320j(x.n.a aVar, CameraCaptureSession cameraCaptureSession, long j10) {
        this.f12218c = aVar;
        this.f12219d = cameraCaptureSession;
        this.f12217b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f12219d;
        long j10 = this.f12217b;
        Object obj2 = this.f12218c;
        switch (this.f12216a) {
            case 0:
                C1322k.a aVar = C1322k.f12233d;
                ((x.n.a) obj2).f37259a.onCaptureSequenceCompleted((CameraCaptureSession) obj, -1, j10);
                break;
            default:
                C2449q c2449q = ((com.google.firebase.crashlytics.internal.common.B) obj2).f21483h;
                com.google.firebase.crashlytics.internal.common.F f10 = c2449q.f21611n;
                if (f10 == null || !f10.f21508e.get()) {
                    c2449q.f21606i.f36827b.e(j10, (String) obj);
                }
                break;
        }
    }
}
