package a1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private Class f47a;

    /* renamed from: b, reason: collision with root package name */
    private Class f48b;

    /* renamed from: c, reason: collision with root package name */
    private Class f49c;

    public i() {
    }

    public void a(Class cls, Class cls2, Class cls3) {
        this.f47a = cls;
        this.f48b = cls2;
        this.f49c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f47a.equals(iVar.f47a) && this.f48b.equals(iVar.f48b) && k.d(this.f49c, iVar.f49c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i6;
        int hashCode = ((this.f47a.hashCode() * 31) + this.f48b.hashCode()) * 31;
        Class cls = this.f49c;
        if (cls != null) {
            i6 = cls.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f47a + ", second=" + this.f48b + '}';
    }

    public i(Class cls, Class cls2, Class cls3) {
        a(cls, cls2, cls3);
    }
}
