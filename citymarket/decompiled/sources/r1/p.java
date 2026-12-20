package r1;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class p implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33279a;

    /* renamed from: b, reason: collision with root package name */
    private final List f33280b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f33281c;

    public p(String str, List list, boolean z10) {
        this.f33279a = str;
        this.f33280b = list;
        this.f33281c = z10;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.d(oVar, bVar, this, iVar);
    }

    public List b() {
        return this.f33280b;
    }

    public String c() {
        return this.f33279a;
    }

    public boolean d() {
        return this.f33281c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f33279a + "' Shapes: " + Arrays.toString(this.f33280b.toArray()) + '}';
    }
}
