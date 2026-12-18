package androidx.work.impl.model;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f5147a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5148b;

    public e(String str, int i6) {
        this.f5147a = str;
        this.f5148b = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f5148b != eVar.f5148b) {
            return false;
        }
        return this.f5147a.equals(eVar.f5147a);
    }

    public int hashCode() {
        return (this.f5147a.hashCode() * 31) + this.f5148b;
    }
}
