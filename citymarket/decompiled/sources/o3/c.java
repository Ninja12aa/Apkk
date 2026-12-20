package o3;

import e3.i0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import r3.k;
import u3.g0;

/* loaded from: classes.dex */
public class c implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final List f32115a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f32116b;

    /* renamed from: c, reason: collision with root package name */
    private String f32117c;

    /* renamed from: d, reason: collision with root package name */
    private final i0 f32118d;

    /* renamed from: e, reason: collision with root package name */
    private final k f32119e;

    private c() {
        this.f32116b = true;
        this.f32117c = "";
        this.f32118d = new i0();
        this.f32119e = new k();
        this.f32115a = new ArrayList();
    }

    public static c a() {
        return new c();
    }

    private void f(t3.b bVar) {
        this.f32115a.add(new a(bVar));
    }

    private void g(t3.b bVar) {
        t3.b c10 = bVar.c("Platforms");
        if (c10 == null) {
            return;
        }
        t3.a e10 = c10.e("Platform");
        int length = e10.length();
        for (int i10 = 0; i10 < length; i10++) {
            f(e10.M(i10));
        }
    }

    public i0 b() {
        return this.f32118d;
    }

    public a c(String str) {
        int i10 = 0;
        if (g0.f34473r.i(str)) {
            while (i10 < this.f32115a.size()) {
                if (((a) this.f32115a.get(i10)).getName().equalsIgnoreCase(str)) {
                    return (a) this.f32115a.get(i10);
                }
                i10++;
            }
            return a.i();
        }
        while (i10 < this.f32115a.size()) {
            a aVar = (a) this.f32115a.get(i10);
            if (aVar.d() == 0 && aVar.f().c()) {
                return aVar;
            }
            i10++;
        }
        return a.i();
    }

    public List d() {
        return this.f32115a;
    }

    public b e(int i10) {
        return i10 == 3 ? new b(i10, this.f32119e.k("@MediumImageUploadSize")) : i10 == 4 ? new b(i10, this.f32119e.k("@SmallImageUploadSize")) : new b(i10, this.f32119e.k("@LargeImageUploadSize"));
    }

    public boolean h() {
        return this.f32116b;
    }

    c(t3.b bVar) {
        this();
        t3.b c10 = bVar.c("Config");
        if (c10 == null) {
            return;
        }
        this.f32116b = c10.h("@ConvertTimeFromUTC", true);
        this.f32117c = c10.i("@IDE_ConnectionString", "");
        t3.b c11 = c10.c("instanceProperties");
        if (c11 != null) {
            this.f32118d.g0(c11);
        }
        t3.b c12 = c10.c("ModelProperties");
        if (c12 != null) {
            this.f32119e.g0(c12);
        }
        g(c10);
    }
}
