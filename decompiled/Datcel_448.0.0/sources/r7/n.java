package r7;

import java.util.List;
import r2.AbstractC1198l;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final List f15793a;

    public n(List list) {
        this.f15793a = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(AbstractC1198l.m(this.f15793a), AbstractC1198l.m(((n) obj).f15793a));
    }

    public final int hashCode() {
        return AbstractC1198l.m(this.f15793a).hashCode();
    }

    public final String toString() {
        return "NativeAudioTrackData(exoPlayerTracks=" + this.f15793a + ")";
    }
}
