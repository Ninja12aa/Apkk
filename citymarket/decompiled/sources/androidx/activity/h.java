package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class h {
    private CopyOnWriteArrayList<a> mCancellables = new CopyOnWriteArrayList<>();
    private boolean mEnabled;
    private androidx.core.util.a mEnabledConsumer;

    public h(boolean z10) {
        this.mEnabled = z10;
    }

    void addCancellable(a aVar) {
        this.mCancellables.add(aVar);
    }

    public abstract void handleOnBackPressed();

    public final boolean isEnabled() {
        return this.mEnabled;
    }

    public final void remove() {
        Iterator<a> it = this.mCancellables.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    void removeCancellable(a aVar) {
        this.mCancellables.remove(aVar);
    }

    public final void setEnabled(boolean z10) {
        this.mEnabled = z10;
        androidx.core.util.a aVar = this.mEnabledConsumer;
        if (aVar != null) {
            aVar.accept(Boolean.valueOf(z10));
        }
    }

    void setIsEnabledConsumer(androidx.core.util.a aVar) {
        this.mEnabledConsumer = aVar;
    }
}
