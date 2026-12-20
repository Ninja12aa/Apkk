package Jc;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SequentialDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends AtomicReference<Gc.b> implements Gc.b {
    public d() {
    }

    public d(Gc.b bVar) {
        lazySet(bVar);
    }

    @Override // Gc.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }
}
