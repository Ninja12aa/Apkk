package n6;

import java.util.Date;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    String f31716a;

    /* renamed from: b, reason: collision with root package name */
    boolean f31717b;

    /* renamed from: c, reason: collision with root package name */
    boolean f31718c;

    /* renamed from: d, reason: collision with root package name */
    int f31719d;

    /* renamed from: e, reason: collision with root package name */
    boolean f31720e;

    /* renamed from: f, reason: collision with root package name */
    String f31721f;

    /* renamed from: g, reason: collision with root package name */
    int f31722g;

    /* renamed from: h, reason: collision with root package name */
    private String f31723h = "";

    /* renamed from: i, reason: collision with root package name */
    private String f31724i = "";

    /* renamed from: j, reason: collision with root package name */
    private String f31725j = "";

    public j(String str, boolean z10, boolean z11, int i10, boolean z12, String str2, int i11) {
        this.f31716a = str;
        this.f31717b = z10;
        this.f31718c = z11;
        this.f31719d = i10;
        this.f31720e = z12;
        this.f31721f = str2;
        this.f31722g = i11;
    }

    public String a() {
        if (!this.f31718c) {
            return this.f31716a;
        }
        String str = "gx_" + h2.g.G0(new Date());
        if (this.f31722g >= 0) {
            str = str + "_" + this.f31723h;
        }
        if (this.f31722g >= 1) {
            str = str + "_" + this.f31724i;
        }
        if (this.f31722g >= 2 && this.f31725j.length() > 0) {
            str = str + "_" + this.f31725j;
        }
        if (this.f31721f.trim().length() > 0) {
            str = h2.g.l(this.f31721f) + str;
        }
        return str + ".log";
    }

    public int b() {
        return this.f31722g;
    }

    public void c(String str) {
        this.f31725j = str;
    }

    public void d(String str) {
        this.f31724i = str;
    }

    public void e(String str) {
        this.f31723h = str;
    }
}
