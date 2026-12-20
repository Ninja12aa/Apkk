package S5;

import android.content.ComponentName;
import java.util.Objects;

/* JADX INFO: renamed from: S5.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1215x5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B5 f7827a;

    public RunnableC1215x5(B5 b10) {
        Objects.requireNonNull(b10);
        this.f7827a = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h10 = this.f7827a.f6768c;
        h10.s(new ComponentName(h10.f7124a.f7575a, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
