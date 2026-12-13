package C0;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import v0.AbstractC1352O;
import v0.C1381x;
import v0.InterfaceC1346I;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements InterfaceC1514i, V.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f621a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f622b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f623c;

    public /* synthetic */ C(Object obj, int i9, int i10) {
        this.f621a = i10;
        this.f623c = obj;
        this.f622b = i9;
    }

    @Override // V.q
    public boolean b(View view) {
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f623c;
        sideSheetBehavior.getClass();
        int i9 = this.f622b;
        if (i9 == 1 || i9 == 2) {
            throw new IllegalArgumentException(B2.v.n(new StringBuilder("STATE_"), i9 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = sideSheetBehavior.f10480p;
        if (weakReference == null || weakReference.get() == null) {
            sideSheetBehavior.r(i9);
            return true;
        }
        View view2 = (View) sideSheetBehavior.f10480p.get();
        M m = new M(sideSheetBehavior, i9, 4);
        ViewParent parent = view2.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = U.L.f6624a;
            if (view2.isAttachedToWindow()) {
                view2.post(m);
                return true;
            }
        }
        m.run();
        return true;
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj;
        switch (this.f621a) {
            case 0:
                AbstractC1352O abstractC1352O = ((n0) this.f623c).f961a;
                interfaceC1346I.c(this.f622b);
                break;
            default:
                interfaceC1346I.E((C1381x) this.f623c, this.f622b);
                break;
        }
    }
}
