package o5;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f14659f;

    public b(String str, int i9) {
        super(str);
        this.f14659f = i9;
    }

    @Override // o5.c
    public final int c() {
        return this.f14659f;
    }

    @Override // o5.c, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((c) obj);
    }

    @Override // o5.c
    public final String toString() {
        return B2.v.n(new StringBuilder("IntegerChildName(\""), this.f14664a, "\")");
    }
}
