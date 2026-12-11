package x1;

/* loaded from: classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public final V f12485a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12486b;

    /* renamed from: c, reason: collision with root package name */
    public final double f12487c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12488d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12489e;

    public X(V v3, String str, double d4, boolean z2, String str2) {
        this.f12485a = v3;
        this.f12486b = str;
        this.f12487c = d4;
        this.f12488d = z2;
        this.f12489e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x6 = (X) obj;
        return this.f12485a == x6.f12485a && kotlin.jvm.internal.l.a(this.f12486b, x6.f12486b) && Double.compare(this.f12487c, x6.f12487c) == 0 && this.f12488d == x6.f12488d && kotlin.jvm.internal.l.a(this.f12489e, x6.f12489e);
    }

    public final int hashCode() {
        return this.f12489e.hashCode() + ((Boolean.hashCode(this.f12488d) + ((Double.hashCode(this.f12487c) + W.a(this.f12485a.hashCode() * 31, this.f12486b, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PigeonSensorTypeDevice(sensorType=" + this.f12485a + ", name=" + this.f12486b + ", iso=" + this.f12487c + ", flashAvailable=" + this.f12488d + ", uid=" + this.f12489e + ')';
    }
}
