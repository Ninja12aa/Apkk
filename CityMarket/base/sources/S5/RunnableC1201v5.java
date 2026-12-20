package S5;

import android.content.ComponentName;
import java.util.Objects;

/* JADX INFO: renamed from: S5.v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1201v5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentName f7787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5 f7788b;

    public RunnableC1201v5(B5 b10, ComponentName componentName) {
        this.f7787a = componentName;
        Objects.requireNonNull(b10);
        this.f7788b = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7788b.f6768c.s(this.f7787a);
    }
}
