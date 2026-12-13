package G1;

/* loaded from: classes.dex */
public final class f implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final int f2409a;

    /* renamed from: b, reason: collision with root package name */
    public final b f2410b;

    public f(int i9, b bVar) {
        this.f2409a = i9;
        this.f2410b = bVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f2409a, ((f) obj).f2409a);
    }
}
