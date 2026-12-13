package i4;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public float f12548a;

    /* renamed from: b, reason: collision with root package name */
    public float f12549b;

    /* renamed from: c, reason: collision with root package name */
    public float f12550c;

    /* renamed from: d, reason: collision with root package name */
    public float f12551d;

    /* renamed from: e, reason: collision with root package name */
    public float f12552e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f12553f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f12554g = new ArrayList();

    public t() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f9) {
        float f10 = this.f12551d;
        if (f10 == f9) {
            return;
        }
        float f11 = ((f9 - f10) + 360.0f) % 360.0f;
        if (f11 > 180.0f) {
            return;
        }
        float f12 = this.f12549b;
        float f13 = this.f12550c;
        p pVar = new p(f12, f13, f12, f13);
        pVar.f12541f = this.f12551d;
        pVar.f12542g = f11;
        this.f12554g.add(new n(pVar));
        this.f12551d = f9;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f12553f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((r) arrayList.get(i9)).a(matrix, path);
        }
    }

    public final void c(float f9, float f10) {
        q qVar = new q();
        qVar.f12543b = f9;
        qVar.f12544c = f10;
        this.f12553f.add(qVar);
        o oVar = new o(qVar, this.f12549b, this.f12550c);
        float b9 = oVar.b() + 270.0f;
        float b10 = oVar.b() + 270.0f;
        a(b9);
        this.f12554g.add(oVar);
        this.f12551d = b10;
        this.f12549b = f9;
        this.f12550c = f10;
    }

    public final void d(float f9, float f10, float f11) {
        this.f12548a = f9;
        this.f12549b = 0.0f;
        this.f12550c = f9;
        this.f12551d = f10;
        this.f12552e = (f10 + f11) % 360.0f;
        this.f12553f.clear();
        this.f12554g.clear();
    }
}
