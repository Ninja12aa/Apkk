package s0;

import X2.AbstractC0323t;
import android.os.OutcomeReceiver;
import c5.C0754h;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: s0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1728c extends AtomicBoolean implements OutcomeReceiver {

    /* renamed from: S, reason: collision with root package name */
    public final C0754h f11711S;

    public C1728c(C0754h c0754h) {
        super(false);
        this.f11711S = c0754h;
    }

    public final void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            this.f11711S.resumeWith(AbstractC0323t.a(th));
        }
    }

    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f11711S.resumeWith(obj);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
