package x1;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final U f12474a;

    /* renamed from: b, reason: collision with root package name */
    public final V f12475b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12476c;

    public T(U u3, V v3, String str) {
        this.f12474a = u3;
        this.f12475b = v3;
        this.f12476c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t3 = (T) obj;
        return this.f12474a == t3.f12474a && this.f12475b == t3.f12475b && kotlin.jvm.internal.l.a(this.f12476c, t3.f12476c);
    }

    public final int hashCode() {
        int hashCode = (this.f12475b.hashCode() + (this.f12474a.hashCode() * 31)) * 31;
        String str = this.f12476c;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PigeonSensor(position=" + this.f12474a + ", type=" + this.f12475b + ", deviceId=" + this.f12476c + ')';
    }
}
