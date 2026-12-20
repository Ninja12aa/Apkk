package U4;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: AutoValue_Event.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> extends d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f8310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f8311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Priority f8312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f8313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f8314e;

    public a(Integer num, T t10, Priority priority, f fVar, e eVar) {
        this.f8310a = num;
        if (t10 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f8311b = t10;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f8312c = priority;
        this.f8313d = fVar;
        this.f8314e = eVar;
    }

    @Override // U4.d
    public final Integer a() {
        return this.f8310a;
    }

    @Override // U4.d
    public final e b() {
        return this.f8314e;
    }

    @Override // U4.d
    public final T c() {
        return this.f8311b;
    }

    @Override // U4.d
    public final Priority d() {
        return this.f8312c;
    }

    @Override // U4.d
    public final f e() {
        return this.f8313d;
    }

    public final boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        Integer num = this.f8310a;
        if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
            if (this.f8311b.equals(dVar.c()) && this.f8312c.equals(dVar.d()) && ((fVar = this.f8313d) != null ? fVar.equals(dVar.e()) : dVar.e() == null)) {
                e eVar = this.f8314e;
                if (eVar == null) {
                    if (dVar.b() == null) {
                        return true;
                    }
                } else if (eVar.equals(dVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f8310a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f8311b.hashCode()) * 1000003) ^ this.f8312c.hashCode()) * 1000003;
        f fVar = this.f8313d;
        int iHashCode2 = (iHashCode ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        e eVar = this.f8314e;
        return (eVar != null ? eVar.hashCode() : 0) ^ iHashCode2;
    }

    public final String toString() {
        return "Event{code=" + this.f8310a + ", payload=" + this.f8311b + ", priority=" + this.f8312c + ", productData=" + this.f8313d + ", eventContext=" + this.f8314e + "}";
    }
}
