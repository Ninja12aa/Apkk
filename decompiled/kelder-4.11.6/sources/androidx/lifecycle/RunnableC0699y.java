package androidx.lifecycle;

/* renamed from: androidx.lifecycle.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0699y implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C f6204S;

    public RunnableC0699y(C c6) {
        this.f6204S = c6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        synchronized (this.f6204S.mDataLock) {
            obj = this.f6204S.mPendingData;
            this.f6204S.mPendingData = C.NOT_SET;
        }
        this.f6204S.setValue(obj);
    }
}
