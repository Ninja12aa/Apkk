package d1;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private boolean f26057a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f26058b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f26059c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f26060d;

    public b(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f26057a = z10;
        this.f26058b = z11;
        this.f26059c = z12;
        this.f26060d = z13;
    }

    public boolean a() {
        return this.f26057a;
    }

    public boolean b() {
        return this.f26059c;
    }

    public boolean c() {
        return this.f26060d;
    }

    public boolean d() {
        return this.f26058b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f26057a == bVar.f26057a && this.f26058b == bVar.f26058b && this.f26059c == bVar.f26059c && this.f26060d == bVar.f26060d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r02 = this.f26057a;
        int i10 = r02;
        if (this.f26058b) {
            i10 = r02 + 16;
        }
        int i11 = i10;
        if (this.f26059c) {
            i11 = i10 + 256;
        }
        return this.f26060d ? i11 + 4096 : i11;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f26057a), Boolean.valueOf(this.f26058b), Boolean.valueOf(this.f26059c), Boolean.valueOf(this.f26060d));
    }
}
