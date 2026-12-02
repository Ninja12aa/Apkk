package O2;

import io.sentry.SentryEvent;
import s5.C1679g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class J7 {
    public static final C1679g a(Throwable th) {
        G5.i.f(SentryEvent.JsonKeys.EXCEPTION, th);
        return new C1679g(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof C1679g)) {
        } else {
            throw ((C1679g) obj).f12841H;
        }
    }
}
