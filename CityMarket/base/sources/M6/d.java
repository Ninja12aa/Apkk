package M6;

import android.app.PendingIntent;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f4672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4673b;

    public d(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f4672a = pendingIntent;
        this.f4673b = z10;
    }

    @Override // M6.b
    public final PendingIntent a() {
        return this.f4672a;
    }

    @Override // M6.b
    public final boolean b() {
        return this.f4673b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f4672a.equals(bVar.a()) && this.f4673b == bVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f4672a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f4673b ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f4672a.toString() + ", isNoOp=" + this.f4673b + "}";
    }
}
