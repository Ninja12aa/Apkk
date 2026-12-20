package Jc;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: ArrayCompositeDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends AtomicReferenceArray<Gc.b> implements Gc.b {
    public a(int i10) {
        super(i10);
    }

    public final boolean a(int i10, Gc.b bVar) {
        Gc.b bVar2;
        do {
            bVar2 = get(i10);
            if (bVar2 == DisposableHelper.DISPOSED) {
                bVar.dispose();
                return false;
            }
        } while (!compareAndSet(i10, bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }

    @Override // Gc.b
    public final void dispose() {
        Gc.b andSet;
        if (get(0) != DisposableHelper.DISPOSED) {
            int length = length();
            for (int i10 = 0; i10 < length; i10++) {
                Gc.b bVar = get(i10);
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                if (bVar != disposableHelper && (andSet = getAndSet(i10, disposableHelper)) != disposableHelper && andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }
}
