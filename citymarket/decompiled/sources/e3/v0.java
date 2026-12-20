package e3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class v0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f27224a;

    /* renamed from: b, reason: collision with root package name */
    private String f27225b;

    /* renamed from: c, reason: collision with root package name */
    private String f27226c;

    /* renamed from: d, reason: collision with root package name */
    private final x0 f27227d;

    /* renamed from: e, reason: collision with root package name */
    private w0 f27228e;

    /* renamed from: f, reason: collision with root package name */
    private t f27229f;

    public v0(x0 x0Var, String str) {
        this.f27227d = x0Var;
        this.f27224a = str;
    }

    public t a() {
        return this.f27229f;
    }

    public w0 b() {
        return this.f27228e;
    }

    public x0 c() {
        return this.f27227d;
    }

    public void d(String str) {
        this.f27226c = str;
    }

    public void e(t tVar) {
        this.f27229f = tVar;
    }

    public void f(w0 w0Var) {
        this.f27228e = w0Var;
    }

    public String getName() {
        return this.f27225b;
    }

    public void setName(String str) {
        this.f27225b = str;
    }
}
