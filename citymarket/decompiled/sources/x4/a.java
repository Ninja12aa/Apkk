package x4;

import java.io.Serializable;

/* loaded from: classes.dex */
public class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f36081a;

    /* renamed from: b, reason: collision with root package name */
    private final int f36082b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f36083c;

    a(e3.h hVar) {
        this(hVar.getName(), hVar.d() ? 8 : hVar.Z0(), hVar.c1());
    }

    public String a() {
        return f.r(this.f36081a);
    }

    public int b() {
        return this.f36082b;
    }

    public boolean c() {
        return this.f36083c;
    }

    public String getName() {
        return this.f36081a;
    }

    public String toString() {
        return this.f36081a;
    }

    public a(String str, int i10, boolean z10) {
        this.f36081a = str;
        this.f36082b = i10;
        this.f36083c = z10;
    }
}
