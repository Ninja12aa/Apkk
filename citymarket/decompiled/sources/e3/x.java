package e3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class x implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f27232a;

    /* renamed from: b, reason: collision with root package name */
    private String f27233b;

    /* renamed from: c, reason: collision with root package name */
    private String f27234c;

    public String a() {
        return u3.g0.f34463h.d(this.f27233b);
    }

    public String b() {
        return this.f27232a;
    }

    public void c(String str) {
        this.f27233b = str;
    }

    public void d(String str) {
        this.f27232a = str;
    }

    public String getName() {
        return this.f27234c;
    }

    public void setName(String str) {
        this.f27234c = str;
    }

    public String toString() {
        return getName();
    }
}
