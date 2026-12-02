package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;
import t2.a;
import u2.h;
import u2.j;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i, reason: collision with root package name */
    private Map f10246i;

    public FabTransformationSheetBehavior() {
    }

    private void g0(View view, boolean z6) {
        boolean z7;
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z6) {
                this.f10246i = new HashMap(childCount);
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if ((childAt.getLayoutParams() instanceof CoordinatorLayout.d) && (((CoordinatorLayout.d) childAt.getLayoutParams()).f() instanceof FabTransformationScrimBehavior)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (childAt != view && !z7) {
                    if (!z6) {
                        Map map = this.f10246i;
                        if (map != null && map.containsKey(childAt)) {
                            ViewCompat.z0(childAt, ((Integer) this.f10246i.get(childAt)).intValue());
                        }
                    } else {
                        this.f10246i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        ViewCompat.z0(childAt, 4);
                    }
                }
            }
            if (!z6) {
                this.f10246i = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public boolean H(View view, View view2, boolean z6, boolean z7) {
        g0(view2, z6);
        return super.H(view, view2, z6, z7);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    protected FabTransformationBehavior.e e0(Context context, boolean z6) {
        int i6;
        if (z6) {
            i6 = a.f14708d;
        } else {
            i6 = a.f14707c;
        }
        FabTransformationBehavior.e eVar = new FabTransformationBehavior.e();
        eVar.f10239a = h.c(context, i6);
        eVar.f10240b = new j(17, 0.0f, 0.0f);
        return eVar;
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
