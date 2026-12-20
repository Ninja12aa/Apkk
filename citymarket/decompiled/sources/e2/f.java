package e2;

import e2.b;
import e2.g;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    b.r f26664a;

    /* renamed from: b, reason: collision with root package name */
    e f26665b;

    /* renamed from: c, reason: collision with root package name */
    String f26666c;

    /* renamed from: d, reason: collision with root package name */
    g.b f26667d;

    /* renamed from: e, reason: collision with root package name */
    String f26668e;

    /* renamed from: f, reason: collision with root package name */
    g.b f26669f;

    public f() {
        this.f26664a = null;
        this.f26665b = null;
        this.f26666c = null;
        this.f26667d = null;
        this.f26668e = null;
        this.f26669f = null;
    }

    public boolean a() {
        b.r rVar = this.f26664a;
        return rVar != null && rVar.f() > 0;
    }

    public boolean b() {
        return this.f26665b != null;
    }

    public boolean c() {
        return this.f26666c != null;
    }

    public boolean d() {
        return this.f26668e != null;
    }

    public boolean e() {
        return this.f26667d != null;
    }

    public boolean f() {
        return this.f26669f != null;
    }

    public f g(float f10, float f11, float f12, float f13) {
        this.f26669f = new g.b(f10, f11, f12, f13);
        return this;
    }

    public f(f fVar) {
        this.f26664a = null;
        this.f26665b = null;
        this.f26666c = null;
        this.f26667d = null;
        this.f26668e = null;
        this.f26669f = null;
        if (fVar == null) {
            return;
        }
        this.f26664a = fVar.f26664a;
        this.f26665b = fVar.f26665b;
        this.f26667d = fVar.f26667d;
        this.f26668e = fVar.f26668e;
        this.f26669f = fVar.f26669f;
    }
}
