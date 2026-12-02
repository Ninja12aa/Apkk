package androidx.work.impl.constraints;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5064a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5065b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5066c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5067d;

    public a(boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f5064a = z6;
        this.f5065b = z7;
        this.f5066c = z8;
        this.f5067d = z9;
    }

    public boolean a() {
        return this.f5064a;
    }

    public boolean b() {
        return this.f5066c;
    }

    public boolean c() {
        return this.f5067d;
    }

    public boolean d() {
        return this.f5065b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f5064a == aVar.f5064a && this.f5065b == aVar.f5065b && this.f5066c == aVar.f5066c && this.f5067d == aVar.f5067d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int, boolean] */
    public int hashCode() {
        ?? r02 = this.f5064a;
        int i6 = r02;
        if (this.f5065b) {
            i6 = r02 + 16;
        }
        int i7 = i6;
        if (this.f5066c) {
            i7 = i6 + 256;
        }
        if (this.f5067d) {
            return i7 + 4096;
        }
        return i7;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f5064a), Boolean.valueOf(this.f5065b), Boolean.valueOf(this.f5066c), Boolean.valueOf(this.f5067d));
    }
}
