package i4;

import B2.x;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public x f12518a = new i();

    /* renamed from: b, reason: collision with root package name */
    public x f12519b = new i();

    /* renamed from: c, reason: collision with root package name */
    public x f12520c = new i();

    /* renamed from: d, reason: collision with root package name */
    public x f12521d = new i();

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC0813c f12522e = new C0811a(0.0f);

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC0813c f12523f = new C0811a(0.0f);

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC0813c f12524g = new C0811a(0.0f);

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC0813c f12525h = new C0811a(0.0f);

    /* renamed from: i, reason: collision with root package name */
    public e f12526i = new e(0);

    /* renamed from: j, reason: collision with root package name */
    public e f12527j = new e(0);

    /* renamed from: k, reason: collision with root package name */
    public e f12528k = new e(0);
    public e l = new e(0);

    public static j a(Context context, int i9, int i10, C0811a c0811a) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i9);
        if (i10 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i10);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(O3.a.f5006v);
        try {
            int i11 = obtainStyledAttributes.getInt(0, 0);
            int i12 = obtainStyledAttributes.getInt(3, i11);
            int i13 = obtainStyledAttributes.getInt(4, i11);
            int i14 = obtainStyledAttributes.getInt(2, i11);
            int i15 = obtainStyledAttributes.getInt(1, i11);
            InterfaceC0813c c3 = c(obtainStyledAttributes, 5, c0811a);
            InterfaceC0813c c9 = c(obtainStyledAttributes, 8, c3);
            InterfaceC0813c c10 = c(obtainStyledAttributes, 9, c3);
            InterfaceC0813c c11 = c(obtainStyledAttributes, 7, c3);
            InterfaceC0813c c12 = c(obtainStyledAttributes, 6, c3);
            j jVar = new j();
            x h9 = D2.e.h(i12);
            jVar.f12507a = h9;
            j.b(h9);
            jVar.f12511e = c9;
            x h10 = D2.e.h(i13);
            jVar.f12508b = h10;
            j.b(h10);
            jVar.f12512f = c10;
            x h11 = D2.e.h(i14);
            jVar.f12509c = h11;
            j.b(h11);
            jVar.f12513g = c11;
            x h12 = D2.e.h(i15);
            jVar.f12510d = h12;
            j.b(h12);
            jVar.f12514h = c12;
            return jVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static j b(Context context, AttributeSet attributeSet, int i9, int i10) {
        C0811a c0811a = new C0811a(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f5000p, i9, i10);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, c0811a);
    }

    public static InterfaceC0813c c(TypedArray typedArray, int i9, InterfaceC0813c interfaceC0813c) {
        TypedValue peekValue = typedArray.peekValue(i9);
        if (peekValue != null) {
            int i10 = peekValue.type;
            if (i10 == 5) {
                return new C0811a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i10 == 6) {
                return new h(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC0813c;
    }

    public final boolean d(RectF rectF) {
        boolean z8 = this.l.getClass().equals(e.class) && this.f12527j.getClass().equals(e.class) && this.f12526i.getClass().equals(e.class) && this.f12528k.getClass().equals(e.class);
        float a2 = this.f12522e.a(rectF);
        return z8 && ((this.f12523f.a(rectF) > a2 ? 1 : (this.f12523f.a(rectF) == a2 ? 0 : -1)) == 0 && (this.f12525h.a(rectF) > a2 ? 1 : (this.f12525h.a(rectF) == a2 ? 0 : -1)) == 0 && (this.f12524g.a(rectF) > a2 ? 1 : (this.f12524g.a(rectF) == a2 ? 0 : -1)) == 0) && ((this.f12519b instanceof i) && (this.f12518a instanceof i) && (this.f12520c instanceof i) && (this.f12521d instanceof i));
    }

    public final j e() {
        j jVar = new j();
        jVar.f12507a = this.f12518a;
        jVar.f12508b = this.f12519b;
        jVar.f12509c = this.f12520c;
        jVar.f12510d = this.f12521d;
        jVar.f12511e = this.f12522e;
        jVar.f12512f = this.f12523f;
        jVar.f12513g = this.f12524g;
        jVar.f12514h = this.f12525h;
        jVar.f12515i = this.f12526i;
        jVar.f12516j = this.f12527j;
        jVar.f12517k = this.f12528k;
        jVar.l = this.l;
        return jVar;
    }
}
