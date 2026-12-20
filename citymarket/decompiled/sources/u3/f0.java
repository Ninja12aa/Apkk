package u3;

import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;

/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    public int f34449a;

    /* renamed from: b, reason: collision with root package name */
    public String f34450b;

    /* renamed from: c, reason: collision with root package name */
    public InputStream f34451c;

    /* renamed from: d, reason: collision with root package name */
    public t3.b f34452d;

    /* renamed from: e, reason: collision with root package name */
    public int f34453e;

    /* renamed from: f, reason: collision with root package name */
    public String f34454f;

    /* renamed from: g, reason: collision with root package name */
    public String f34455g;

    public f0() {
        this.f34449a = 0;
        this.f34450b = null;
        this.f34451c = null;
        this.f34452d = null;
        this.f34453e = 0;
        this.f34454f = null;
        this.f34455g = null;
    }

    private boolean d() {
        return this.f34449a == 202 && this.f34453e == 9;
    }

    private boolean e() {
        int i10;
        return this.f34449a == 202 && ((i10 = this.f34453e) == 7 || i10 == 8);
    }

    public String a(String str) {
        t3.b bVar = this.f34452d;
        if (bVar != null) {
            return bVar.l(str);
        }
        return null;
    }

    public boolean b() {
        int i10 = this.f34449a;
        return i10 >= 200 && i10 < 300 && !e() && !d();
    }

    public boolean c(String str) {
        t3.b bVar = this.f34452d;
        return bVar != null && bVar.j(str);
    }

    public f0(IOException iOException) {
        this.f34450b = null;
        this.f34451c = null;
        this.f34452d = null;
        this.f34453e = 0;
        this.f34454f = null;
        this.f34455g = null;
        this.f34449a = -1;
        this.f34454f = g0.f34461f.j(iOException);
    }

    public f0(JSONException jSONException) {
        this.f34450b = null;
        this.f34451c = null;
        this.f34452d = null;
        this.f34453e = 0;
        this.f34454f = null;
        this.f34455g = null;
        this.f34449a = -1;
        this.f34454f = g0.f34473r.n(i2.w.f29160a, JSONException.class.getName());
    }
}
