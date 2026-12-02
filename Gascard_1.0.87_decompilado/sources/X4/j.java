package X4;

import B.RunnableC0035x;
import android.os.Handler;
import android.os.Looper;
import c0.AbstractC0747F;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f5206a = AbstractC0747F.d(Looper.getMainLooper());

    @Override // X4.d
    public final void a(RunnableC0035x runnableC0035x) {
        this.f5206a.post(runnableC0035x);
    }
}
