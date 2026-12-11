package V;

import android.net.Uri;

/* renamed from: V.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0190f {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f3341a;

    public C0190f(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null outputUri");
        }
        this.f3341a = uri;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0190f)) {
            return false;
        }
        return this.f3341a.equals(((C0190f) obj).f3341a);
    }

    public final int hashCode() {
        return this.f3341a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "OutputResults{outputUri=" + this.f3341a + "}";
    }
}
