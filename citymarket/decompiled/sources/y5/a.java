package y5;

import java.util.Date;
import u3.c;
import u3.g0;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final c f36432a = g0.f34470o.c("TrackingData");

    /* renamed from: b, reason: collision with root package name */
    private String f36433b = null;

    /* renamed from: c, reason: collision with root package name */
    private Integer f36434c = null;

    /* renamed from: d, reason: collision with root package name */
    private Date f36435d = null;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f36436e = null;

    public void a() {
        this.f36432a.clear();
    }

    public String b() {
        if (this.f36433b == null) {
            this.f36433b = this.f36432a.getString("action");
        }
        return this.f36433b;
    }

    public int c() {
        if (this.f36434c == null) {
            this.f36434c = Integer.valueOf(this.f36432a.e("actionInterval", 0));
        }
        return this.f36434c.intValue();
    }

    public Date d() {
        if (this.f36435d == null) {
            this.f36435d = new Date(this.f36432a.c("lastLocationActionTime", 0L));
        }
        return this.f36435d;
    }

    public boolean e() {
        if (this.f36436e == null) {
            this.f36436e = Boolean.valueOf(this.f36432a.b("isTracking", false));
        }
        return this.f36436e.booleanValue();
    }

    public void f(String str) {
        this.f36433b = str;
        this.f36432a.setString("action", str);
    }

    public void g(int i10) {
        this.f36434c = Integer.valueOf(i10);
        this.f36432a.setInt("actionInterval", i10);
    }

    public void h(Date date) {
        this.f36435d = date;
        this.f36432a.setLong("lastLocationActionTime", date.getTime());
    }

    public void i(boolean z10) {
        this.f36436e = Boolean.valueOf(z10);
        this.f36432a.setBoolean("isTracking", z10);
    }
}
