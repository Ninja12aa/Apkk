package j6;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13409a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13410b;

    public b(int i9, ArrayList arrayList) {
        this.f13409a = new ArrayList(arrayList);
        this.f13410b = i9;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && this.f13409a.equals(((b) obj).f13409a);
    }

    public final int hashCode() {
        return this.f13409a.hashCode() ^ Boolean.FALSE.hashCode();
    }

    public final String toString() {
        return "{ " + this.f13409a + " }";
    }
}
