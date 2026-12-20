package C6;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: LeftSheetDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SideSheetBehavior<? extends View> f982a;

    public a(@NonNull SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f982a = sideSheetBehavior;
    }

    @Override // C6.d
    public final int a(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // C6.d
    public final float b(int i10) {
        float fE = e();
        return (i10 - fE) / (d() - fE);
    }

    @Override // C6.d
    public final int c(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // C6.d
    public final int d() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f982a;
        return Math.max(0, sideSheetBehavior.f20235n + sideSheetBehavior.f20236o);
    }

    @Override // C6.d
    public final int e() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f982a;
        return (-sideSheetBehavior.f20233l) - sideSheetBehavior.f20236o;
    }

    @Override // C6.d
    public final int f() {
        return this.f982a.f20236o;
    }

    @Override // C6.d
    public final int g() {
        return -this.f982a.f20233l;
    }

    @Override // C6.d
    public final <V extends View> int h(@NonNull V v10) {
        return v10.getRight() + this.f982a.f20236o;
    }

    @Override // C6.d
    public final int i(@NonNull CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // C6.d
    public final int j() {
        return 1;
    }

    @Override // C6.d
    public final boolean k(float f10) {
        return f10 > 0.0f;
    }

    @Override // C6.d
    public final boolean l(@NonNull View view) {
        return view.getRight() < (d() - e()) / 2;
    }

    @Override // C6.d
    public final boolean m(float f10, float f11) {
        if (Math.abs(f10) > Math.abs(f11)) {
            float fAbs = Math.abs(f10);
            this.f982a.getClass();
            if (fAbs > 500) {
                return true;
            }
        }
        return false;
    }

    @Override // C6.d
    public final boolean n(@NonNull View view, float f10) {
        float left = view.getLeft();
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f982a;
        float fAbs = Math.abs((f10 * sideSheetBehavior.f20232k) + left);
        sideSheetBehavior.getClass();
        return fAbs > 0.5f;
    }

    @Override // C6.d
    public final void o(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.leftMargin = i10;
    }

    @Override // C6.d
    public final void p(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.f982a.f20234m) {
            marginLayoutParams.leftMargin = i11;
        }
    }
}
