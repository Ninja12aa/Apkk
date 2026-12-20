package aa;

/* loaded from: classes3.dex */
public abstract class j extends c implements i, fa.d {

    /* renamed from: h, reason: collision with root package name */
    private final int f540h;

    /* renamed from: i, reason: collision with root package name */
    private final int f541i;

    public j(int i10) {
        this(i10, c.f523g, null, null, null, 0);
    }

    @Override // aa.i
    public int c() {
        return this.f540h;
    }

    @Override // aa.c
    protected fa.a d() {
        return v.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return getName().equals(jVar.getName()) && i().equals(jVar.i()) && this.f541i == jVar.f541i && this.f540h == jVar.f540h && k.a(e(), jVar.e()) && k.a(f(), jVar.f());
        }
        if (obj instanceof fa.d) {
            return obj.equals(a());
        }
        return false;
    }

    public int hashCode() {
        return (((f() == null ? 0 : f().hashCode() * 31) + getName().hashCode()) * 31) + i().hashCode();
    }

    public String toString() {
        fa.a a10 = a();
        if (a10 != this) {
            return a10.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public j(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.f540h = i10;
        this.f541i = i11 >> 1;
    }
}
