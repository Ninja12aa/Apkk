package G5;

import b5.m;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f2444a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return D.j(this.f2444a, ((b) obj).f2444a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2444a});
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.s(this.f2444a, "token");
        return mVar.toString();
    }
}
