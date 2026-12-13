package j4;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import o4.AbstractC1032b;

/* renamed from: j4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0861a extends AbstractC1032b {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f13383g;

    /* renamed from: h, reason: collision with root package name */
    public final SideSheetBehavior f13384h;

    public /* synthetic */ C0861a(SideSheetBehavior sideSheetBehavior, int i9) {
        this.f13383g = i9;
        this.f13384h = sideSheetBehavior;
    }

    @Override // o4.AbstractC1032b
    public final boolean A(float f9) {
        switch (this.f13383g) {
            case 0:
                if (f9 > 0.0f) {
                }
                break;
            default:
                if (f9 < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // o4.AbstractC1032b
    public final boolean B(View view) {
        switch (this.f13383g) {
            case 0:
                if (view.getRight() < (t() - u()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (t() + this.f13384h.m) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // o4.AbstractC1032b
    public final boolean C(float f9, float f10) {
        switch (this.f13383g) {
            case 0:
                if (Math.abs(f9) > Math.abs(f10)) {
                    float abs = Math.abs(f9);
                    this.f13384h.getClass();
                    if (abs > 500) {
                    }
                }
                break;
            default:
                if (Math.abs(f9) > Math.abs(f10)) {
                    float abs2 = Math.abs(f9);
                    this.f13384h.getClass();
                    if (abs2 > 500) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // o4.AbstractC1032b
    public final boolean U(View view, float f9) {
        switch (this.f13383g) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.f13384h;
                float abs = Math.abs((f9 * sideSheetBehavior.f10477k) + left);
                sideSheetBehavior.getClass();
                if (abs > 0.5f) {
                }
                break;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.f13384h;
                float abs2 = Math.abs((f9 * sideSheetBehavior2.f10477k) + right);
                sideSheetBehavior2.getClass();
                if (abs2 > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // o4.AbstractC1032b
    public final void X(ViewGroup.MarginLayoutParams marginLayoutParams, int i9, int i10) {
        switch (this.f13383g) {
            case 0:
                if (i9 <= this.f13384h.m) {
                    marginLayoutParams.leftMargin = i10;
                    break;
                }
                break;
            default:
                int i11 = this.f13384h.m;
                if (i9 <= i11) {
                    marginLayoutParams.rightMargin = i11 - i9;
                    break;
                }
                break;
        }
    }

    @Override // o4.AbstractC1032b
    public final int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f13383g) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // o4.AbstractC1032b
    public final float b(int i9) {
        switch (this.f13383g) {
            case 0:
                float u6 = u();
                return (i9 - u6) / (t() - u6);
            default:
                float f9 = this.f13384h.m;
                return (f9 - i9) / (f9 - t());
        }
    }

    @Override // o4.AbstractC1032b
    public final int t() {
        switch (this.f13383g) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f13384h;
                return Math.max(0, sideSheetBehavior.f10478n + sideSheetBehavior.f10479o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f13384h;
                return Math.max(0, (sideSheetBehavior2.m - sideSheetBehavior2.l) - sideSheetBehavior2.f10479o);
        }
    }

    @Override // o4.AbstractC1032b
    public final int u() {
        switch (this.f13383g) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f13384h;
                return (-sideSheetBehavior.l) - sideSheetBehavior.f10479o;
            default:
                return this.f13384h.m;
        }
    }

    @Override // o4.AbstractC1032b
    public final int v() {
        switch (this.f13383g) {
            case 0:
                return this.f13384h.f10479o;
            default:
                return this.f13384h.m;
        }
    }

    @Override // o4.AbstractC1032b
    public final int w() {
        switch (this.f13383g) {
            case 0:
                return -this.f13384h.l;
            default:
                return t();
        }
    }

    @Override // o4.AbstractC1032b
    public final int x(View view) {
        switch (this.f13383g) {
            case 0:
                return view.getRight() + this.f13384h.f10479o;
            default:
                return view.getLeft() - this.f13384h.f10479o;
        }
    }

    @Override // o4.AbstractC1032b
    public final int y(CoordinatorLayout coordinatorLayout) {
        switch (this.f13383g) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // o4.AbstractC1032b
    public final int z() {
        switch (this.f13383g) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }
}
