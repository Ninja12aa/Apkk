package pb;

/* loaded from: classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public short f32753a;

    /* renamed from: b, reason: collision with root package name */
    public Object f32754b;

    /* renamed from: c, reason: collision with root package name */
    public Object f32755c;

    public h() {
        a();
    }

    public void a() {
        this.f32753a = (short) -1;
        this.f32754b = null;
        this.f32755c = null;
    }

    public void b(short s10, Object obj, Object obj2) {
        this.f32753a = s10;
        this.f32754b = obj;
        this.f32755c = obj2;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f32753a == hVar.f32753a && this.f32754b == hVar.f32754b && this.f32755c == hVar.f32755c;
    }

    public int hashCode() {
        return (this.f32753a << 16) | (this.f32754b.hashCode() << 8) | this.f32755c.hashCode();
    }
}
