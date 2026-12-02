package W5;

import P5.L;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i extends L {

    /* renamed from: M, reason: collision with root package name */
    public d f5011M;

    @Override // P5.r
    public final void N(v5.j jVar, Runnable runnable) {
        d dVar = this.f5011M;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d.f4996a0;
        dVar.b(runnable, false);
    }
}
