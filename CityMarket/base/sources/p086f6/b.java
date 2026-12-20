package p086f6;

import E0.a0;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p308t6.v;

/* JADX INFO: compiled from: BottomSheetBehavior.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements v.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f27270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f27271b;

    public b(BottomSheetBehavior bottomSheetBehavior, boolean z10) {
        this.f27271b = bottomSheetBehavior;
        this.f27270a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    @Override // t6.v.b
    public final a0 e(View view, a0 a0Var, v.c cVar) {
        boolean z10;
        a0.l lVar = a0Var.f1528a;
        p318u0.b bVarG = lVar.g(7);
        p318u0.b bVarG2 = lVar.g(32);
        int i10 = bVarG.f36477b;
        BottomSheetBehavior bottomSheetBehavior = this.f27271b;
        bottomSheetBehavior.f19680w = i10;
        boolean zC = v.c(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.f19672o) {
            int iA = a0Var.a();
            bottomSheetBehavior.f19679v = iA;
            paddingBottom = iA + cVar.f36181d;
        }
        boolean z11 = bottomSheetBehavior.f19673p;
        int i11 = bVarG.f36476a;
        if (z11) {
            paddingLeft = (zC ? cVar.f36180c : cVar.f36178a) + i11;
        }
        boolean z12 = bottomSheetBehavior.f19674q;
        int i12 = bVarG.f36478c;
        if (z12) {
            paddingRight = (zC ? cVar.f36178a : cVar.f36180c) + i12;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z13 = true;
        if (!bottomSheetBehavior.f19676s || marginLayoutParams.leftMargin == i11) {
            z10 = false;
        } else {
            marginLayoutParams.leftMargin = i11;
            z10 = true;
        }
        if (bottomSheetBehavior.f19677t && marginLayoutParams.rightMargin != i12) {
            marginLayoutParams.rightMargin = i12;
            z10 = true;
        }
        if (bottomSheetBehavior.f19678u) {
            int i13 = marginLayoutParams.topMargin;
            int i14 = bVarG.f36477b;
            if (i13 != i14) {
                marginLayoutParams.topMargin = i14;
            } else {
                z13 = z10;
            }
        } else {
            z13 = z10;
        }
        if (z13) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z14 = this.f27270a;
        if (z14) {
            bottomSheetBehavior.f19670m = bVarG2.f36479d;
        }
        if (bottomSheetBehavior.f19672o || z14) {
            bottomSheetBehavior.N();
        }
        return a0Var;
    }
}
