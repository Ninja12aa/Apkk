package i4;

import j4.a;
import java.util.List;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private final List f29271a;

    /* renamed from: b, reason: collision with root package name */
    private final r3.b f29272b;

    /* renamed from: c, reason: collision with root package name */
    private final a.EnumC0238a f29273c;

    /* renamed from: d, reason: collision with root package name */
    private final String f29274d;

    /* renamed from: e, reason: collision with root package name */
    private final String f29275e;

    protected v(List list, r3.b bVar, a.EnumC0238a enumC0238a, String str, String str2) {
        this.f29271a = list;
        this.f29272b = bVar;
        this.f29273c = enumC0238a;
        this.f29274d = str;
        this.f29275e = str2 == null ? "" : str2;
    }

    public r3.b a() {
        return this.f29272b;
    }

    public a.EnumC0238a b() {
        return this.f29273c;
    }

    public String c() {
        return this.f29274d;
    }

    public List d() {
        return this.f29271a;
    }

    public String e() {
        return this.f29275e;
    }
}
