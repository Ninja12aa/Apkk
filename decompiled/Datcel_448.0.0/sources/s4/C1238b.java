package s4;

import android.app.PendingIntent;

/* renamed from: s4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1238b extends AbstractC1237a {

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f16025a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f16026b;

    public C1238b(PendingIntent pendingIntent, boolean z8) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f16025a = pendingIntent;
        this.f16026b = z8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1237a) {
            AbstractC1237a abstractC1237a = (AbstractC1237a) obj;
            if (this.f16025a.equals(((C1238b) abstractC1237a).f16025a) && this.f16026b == ((C1238b) abstractC1237a).f16026b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f16025a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f16026b ? 1237 : 1231);
    }

    public final String toString() {
        StringBuilder l = h.e.l("ReviewInfo{pendingIntent=", this.f16025a.toString(), ", isNoOp=");
        l.append(this.f16026b);
        l.append("}");
        return l.toString();
    }
}
