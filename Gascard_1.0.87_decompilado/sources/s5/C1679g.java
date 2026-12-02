package s5;

import io.sentry.SentryEvent;
import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1679g implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Throwable f12841H;

    public C1679g(Throwable th) {
        G5.i.f(SentryEvent.JsonKeys.EXCEPTION, th);
        this.f12841H = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1679g) {
            if (G5.i.a(this.f12841H, ((C1679g) obj).f12841H)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12841H.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f12841H + ')';
    }
}
