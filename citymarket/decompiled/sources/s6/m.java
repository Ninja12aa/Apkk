package s6;

/* loaded from: classes.dex */
public class m implements h {

    /* renamed from: a, reason: collision with root package name */
    m9.c f33958a = new m9.c();

    /* renamed from: b, reason: collision with root package name */
    v6.j f33959b = new v6.j();

    @Override // s6.h
    public void FromJSONObject(m9.b bVar) {
    }

    @Override // s6.h, s6.i
    public Object GetJSONObject() {
        f();
        return this.f33958a;
    }

    public void a(Object obj) {
        m9.c cVar;
        Object obj2;
        if (obj instanceof h) {
            cVar = this.f33958a;
            obj2 = ((h) obj).GetJSONObject();
        } else {
            cVar = this.f33958a;
            obj2 = obj.toString();
        }
        cVar.n(obj2);
    }

    public void b(String str) {
        this.f33959b.a(str);
    }

    public int c() {
        return this.f33959b.f();
    }

    public String d(int i10) {
        return (String) this.f33959b.b(i10 - 1);
    }

    public void e() {
        this.f33959b.e();
    }

    public void f() {
        this.f33958a = new m9.c();
        for (int i10 = 0; i10 < c(); i10++) {
            a(this.f33959b.b(i10));
        }
    }

    public String toString() {
        String str = "";
        for (int i10 = 1; i10 <= c(); i10++) {
            str = str + d(i10);
        }
        return str;
    }

    @Override // s6.h
    public Object GetJSONObject(boolean z10) {
        return GetJSONObject();
    }
}
