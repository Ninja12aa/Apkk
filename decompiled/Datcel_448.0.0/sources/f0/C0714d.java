package f0;

import kotlin.jvm.internal.k;

/* renamed from: f0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0714d {

    /* renamed from: a, reason: collision with root package name */
    public final String f11921a;

    public C0714d(String name) {
        k.f(name, "name");
        this.f11921a = name;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0714d)) {
            return false;
        }
        return k.a(this.f11921a, ((C0714d) obj).f11921a);
    }

    public final int hashCode() {
        return this.f11921a.hashCode();
    }

    public final String toString() {
        return this.f11921a;
    }
}
