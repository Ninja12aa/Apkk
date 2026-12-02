package i2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: i2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1047b {

    /* renamed from: a, reason: collision with root package name */
    public final long f7720a;

    /* renamed from: b, reason: collision with root package name */
    public final b2.i f7721b;

    /* renamed from: c, reason: collision with root package name */
    public final b2.h f7722c;

    public C1047b(long j, b2.i iVar, b2.h hVar) {
        this.f7720a = j;
        this.f7721b = iVar;
        this.f7722c = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1047b) {
            C1047b c1047b = (C1047b) obj;
            if (this.f7720a == c1047b.f7720a && this.f7721b.equals(c1047b.f7721b) && this.f7722c.equals(c1047b.f7722c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f7720a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f7721b.hashCode()) * 1000003) ^ this.f7722c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f7720a + ", transportContext=" + this.f7721b + ", event=" + this.f7722c + "}";
    }
}
