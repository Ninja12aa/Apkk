package S0;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f3003a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3004b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3005c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3006d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3007e;

    public b(float f6, float f7, float f8, int i5, long j) {
        this.f3003a = i5;
        this.f3004b = f6;
        this.f3005c = f7;
        this.f3006d = f8;
        this.f3007e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            return this.f3005c == bVar.f3005c && this.f3006d == bVar.f3006d && this.f3004b == bVar.f3004b && this.f3003a == bVar.f3003a && this.f3007e == bVar.f3007e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3007e) + ((Integer.hashCode(this.f3003a) + ((Float.hashCode(this.f3004b) + ((Float.hashCode(this.f3006d) + (Float.hashCode(this.f3005c) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.f3005c + ", touchY=" + this.f3006d + ", progress=" + this.f3004b + ", swipeEdge=" + this.f3003a + ", frameTimeMillis=" + this.f3007e + ')';
    }
}
