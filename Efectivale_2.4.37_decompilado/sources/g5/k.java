package g5;

import java.io.Serializable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    private final Object f11906b;

    /* renamed from: e, reason: collision with root package name */
    private final Object f11907e;

    public k(Object obj, Object obj2) {
        this.f11906b = obj;
        this.f11907e = obj2;
    }

    public final Object a() {
        return this.f11906b;
    }

    public final Object b() {
        return this.f11907e;
    }

    public final Object c() {
        return this.f11906b;
    }

    public final Object d() {
        return this.f11907e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (s5.h.a(this.f11906b, kVar.f11906b) && s5.h.a(this.f11907e, kVar.f11907e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Object obj = this.f11906b;
        int i6 = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        Object obj2 = this.f11907e;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return i7 + i6;
    }

    public String toString() {
        return '(' + this.f11906b + ", " + this.f11907e + ')';
    }
}
