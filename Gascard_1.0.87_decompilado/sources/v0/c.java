package v0;

import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f13689a;

    public c(String str) {
        i.f("name", str);
        this.f13689a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return i.a(this.f13689a, ((c) obj).f13689a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13689a.hashCode();
    }

    public final String toString() {
        return this.f13689a;
    }
}
