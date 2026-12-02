package w;

import android.os.Build;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final e f13857a;

    public g(e eVar) {
        this.f13857a = eVar;
    }

    public static g a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return new g(new e(obj));
        }
        return new g(new e(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        return this.f13857a.equals(((g) obj).f13857a);
    }

    public final int hashCode() {
        return this.f13857a.hashCode();
    }

    public final String toString() {
        return this.f13857a.toString();
    }
}
