package j4;

import i4.v;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0238a f29515a;

    /* renamed from: b, reason: collision with root package name */
    public String f29516b;

    /* renamed from: c, reason: collision with root package name */
    public String f29517c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f29518d;

    /* renamed from: e, reason: collision with root package name */
    public Object f29519e;

    /* renamed from: f, reason: collision with root package name */
    private v f29520f;

    /* renamed from: j4.a$a, reason: collision with other inner class name */
    public enum EnumC0238a {
        Point,
        Polyline,
        Polygon
    }

    protected a(EnumC0238a enumC0238a) {
        this(enumC0238a, "");
    }

    public v a() {
        return this.f29520f;
    }

    public abstract List b();

    protected void c(v vVar) {
        this.f29520f = vVar;
        d(vVar.d());
    }

    public abstract void d(List list);

    protected a(EnumC0238a enumC0238a, String str) {
        this.f29516b = (str == null || str.trim().isEmpty()) ? UUID.randomUUID().toString() : str;
        this.f29515a = enumC0238a;
        this.f29518d = false;
        this.f29517c = "";
    }
}
