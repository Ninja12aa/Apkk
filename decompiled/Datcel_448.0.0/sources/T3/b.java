package T3;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class b extends AbstractC1198l {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G.a f6513c;

    public /* synthetic */ b(G.a aVar, int i9) {
        this.f6512b = i9;
        this.f6513c = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        if (r6.canScrollVertically(-1) != false) goto L36;
     */
    @Override // r2.AbstractC1198l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(View view, int i9) {
        WeakReference weakReference;
        switch (this.f6512b) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f6513c;
                int i10 = bottomSheetBehavior.f10270L;
                if (i10 != 1 && !bottomSheetBehavior.f10285a0) {
                    if (i10 == 3 && bottomSheetBehavior.f10282Y == i9) {
                        WeakReference weakReference2 = bottomSheetBehavior.f10279V;
                        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
                        if (view2 != null) {
                            break;
                        }
                    }
                    System.currentTimeMillis();
                    WeakReference weakReference3 = bottomSheetBehavior.f10278U;
                    if (weakReference3 != null && weakReference3.get() == view) {
                        return true;
                    }
                }
                return false;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f6513c;
                return (sideSheetBehavior.f10474h == 1 || (weakReference = sideSheetBehavior.f10480p) == null || weakReference.get() != view) ? false : true;
        }
    }

    @Override // r2.AbstractC1198l
    public final int b(View view, int i9) {
        switch (this.f6512b) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f6513c;
                return D3.c.m(i9, sideSheetBehavior.f10467a.w(), sideSheetBehavior.f10467a.v());
        }
    }

    @Override // r2.AbstractC1198l
    public final int c(View view, int i9) {
        switch (this.f6512b) {
            case 0:
                return D3.c.m(i9, ((BottomSheetBehavior) this.f6513c).x(), j());
            default:
                return view.getTop();
        }
    }

    @Override // r2.AbstractC1198l
    public int i(View view) {
        switch (this.f6512b) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f6513c;
                return sideSheetBehavior.l + sideSheetBehavior.f10479o;
            default:
                return super.i(view);
        }
    }

    @Override // r2.AbstractC1198l
    public int j() {
        switch (this.f6512b) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f6513c;
                return bottomSheetBehavior.f10267I ? bottomSheetBehavior.f10277T : bottomSheetBehavior.f10265G;
            default:
                return super.j();
        }
    }

    @Override // r2.AbstractC1198l
    public final void r(int i9) {
        switch (this.f6512b) {
            case 0:
                if (i9 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f6513c;
                    if (bottomSheetBehavior.f10269K) {
                        bottomSheetBehavior.C(1);
                        break;
                    }
                }
                break;
            default:
                if (i9 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f6513c;
                    if (sideSheetBehavior.f10473g) {
                        sideSheetBehavior.r(1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // r2.AbstractC1198l
    public final void s(View view, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f6512b) {
            case 0:
                ((BottomSheetBehavior) this.f6513c).u(i10);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f6513c;
                WeakReference weakReference = sideSheetBehavior.f10481q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.f10467a.X(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f10485u;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f10467a.b(i9);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.f10467a.B(r6) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (java.lang.Math.abs(r7 - r0.f10467a.t()) < java.lang.Math.abs(r7 - r0.f10467a.u())) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        if (r7 > r4.f10263E) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d0, code lost:
    
        if (java.lang.Math.abs(r6.getTop() - r4.x()) < java.lang.Math.abs(r6.getTop() - r4.f10263E)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011b, code lost:
    
        if (java.lang.Math.abs(r7 - r4.f10262D) < java.lang.Math.abs(r7 - r4.f10265G)) goto L29;
     */
    @Override // r2.AbstractC1198l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(View view, float f9, float f10) {
        int i9;
        switch (this.f6512b) {
            case 0:
                int i10 = 6;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f6513c;
                if (f10 < 0.0f) {
                    if (!bottomSheetBehavior.f10286b) {
                        int top = view.getTop();
                        System.currentTimeMillis();
                        bottomSheetBehavior.getClass();
                        break;
                    }
                    i10 = 3;
                    bottomSheetBehavior.getClass();
                    bottomSheetBehavior.E(view, i10, true);
                    break;
                } else if (bottomSheetBehavior.f10267I && bottomSheetBehavior.D(view, f10)) {
                    if (Math.abs(f9) >= Math.abs(f10) || f10 <= bottomSheetBehavior.f10290d) {
                        if (view.getTop() <= (bottomSheetBehavior.x() + bottomSheetBehavior.f10277T) / 2) {
                            if (!bottomSheetBehavior.f10286b) {
                                break;
                            }
                            i10 = 3;
                            bottomSheetBehavior.getClass();
                            bottomSheetBehavior.E(view, i10, true);
                        }
                    }
                    i10 = 5;
                    bottomSheetBehavior.getClass();
                    bottomSheetBehavior.E(view, i10, true);
                } else {
                    if (f10 == 0.0f || Math.abs(f9) > Math.abs(f10)) {
                        int top2 = view.getTop();
                        if (bottomSheetBehavior.f10286b) {
                            break;
                        } else {
                            int i11 = bottomSheetBehavior.f10263E;
                            if (top2 < i11) {
                                if (top2 >= Math.abs(top2 - bottomSheetBehavior.f10265G)) {
                                    bottomSheetBehavior.getClass();
                                }
                                i10 = 3;
                            } else {
                                if (Math.abs(top2 - i11) < Math.abs(top2 - bottomSheetBehavior.f10265G)) {
                                    bottomSheetBehavior.getClass();
                                }
                                i10 = 4;
                            }
                        }
                    } else {
                        if (!bottomSheetBehavior.f10286b) {
                            int top3 = view.getTop();
                            if (Math.abs(top3 - bottomSheetBehavior.f10263E) < Math.abs(top3 - bottomSheetBehavior.f10265G)) {
                                bottomSheetBehavior.getClass();
                            }
                        }
                        i10 = 4;
                    }
                    bottomSheetBehavior.getClass();
                    bottomSheetBehavior.E(view, i10, true);
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f6513c;
                if (!sideSheetBehavior.f10467a.A(f9)) {
                    if (sideSheetBehavior.f10467a.U(view, f9)) {
                        if (!sideSheetBehavior.f10467a.C(f9, f10)) {
                            break;
                        }
                        i9 = 5;
                    } else {
                        if (f9 == 0.0f || Math.abs(f9) <= Math.abs(f10)) {
                            int left = view.getLeft();
                            break;
                        }
                        i9 = 5;
                    }
                    sideSheetBehavior.t(view, i9, true);
                    break;
                }
                i9 = 3;
                sideSheetBehavior.t(view, i9, true);
                break;
        }
    }
}
