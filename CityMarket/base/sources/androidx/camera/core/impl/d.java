package androidx.camera.core.impl;

/* JADX INFO: compiled from: AutoValue_Config_Option.java */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> extends Config.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<T> f13697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13698c;

    public d(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f13696a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f13697b = cls;
        this.f13698c = obj;
    }

    @Override // androidx.camera.core.impl.Config.a
    public final String b() {
        return this.f13696a;
    }

    @Override // androidx.camera.core.impl.Config.a
    public final Object c() {
        return this.f13698c;
    }

    @Override // androidx.camera.core.impl.Config.a
    public final Class<T> d() {
        return this.f13697b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Config.a)) {
            return false;
        }
        Config.a aVar = (Config.a) obj;
        if (this.f13696a.equals(aVar.b()) && this.f13697b.equals(aVar.d())) {
            Object obj2 = this.f13698c;
            if (obj2 == null) {
                if (aVar.c() == null) {
                    return true;
                }
            } else if (obj2.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f13696a.hashCode() ^ 1000003) * 1000003) ^ this.f13697b.hashCode()) * 1000003;
        Object obj = this.f13698c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "Option{id=" + this.f13696a + ", valueClass=" + this.f13697b + ", token=" + this.f13698c + "}";
    }
}
