package androidx.work.impl.model;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
