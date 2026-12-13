package f4;

import E2.e;
import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class b extends K.b {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f11971h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f11972i;

    public b(d dVar, e eVar) {
        this.f11972i = dVar;
        this.f11971h = eVar;
    }

    @Override // K.b
    public final void h(int i9) {
        this.f11972i.m = true;
        this.f11971h.z(i9);
    }

    @Override // K.b
    public final void i(Typeface typeface) {
        d dVar = this.f11972i;
        dVar.f11988n = Typeface.create(typeface, dVar.f11979c);
        dVar.m = true;
        this.f11971h.A(dVar.f11988n, false);
    }
}
