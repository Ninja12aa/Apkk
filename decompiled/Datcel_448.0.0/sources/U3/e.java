package U3;

import U.C0277b;
import V.g;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.k;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public final class e extends C0277b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6781e;

    public /* synthetic */ e(Object obj, int i9) {
        this.f6780d = i9;
        this.f6781e = obj;
    }

    @Override // U.C0277b
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f6780d) {
            case 1:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f6781e).f10452d);
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    @Override // U.C0277b
    public final void d(View view, g gVar) {
        int i9;
        Object obj = this.f6781e;
        View.AccessibilityDelegate accessibilityDelegate = this.f6665a;
        switch (this.f6780d) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, gVar.f6901a);
                int i10 = MaterialButtonToggleGroup.f10327x;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                if (view instanceof MaterialButton) {
                    i9 = 0;
                    for (int i11 = 0; i11 < materialButtonToggleGroup.getChildCount(); i11++) {
                        if (materialButtonToggleGroup.getChildAt(i11) == view) {
                            gVar.i(L5.c.O(((MaterialButton) view).f10314B, 0, 1, i9, 1));
                            break;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i11) instanceof MaterialButton) && materialButtonToggleGroup.c(i11)) {
                                i9++;
                            }
                        }
                    }
                }
                i9 = -1;
                gVar.i(L5.c.O(((MaterialButton) view).f10314B, 0, 1, i9, 1));
                break;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6901a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo.setCheckable(checkableImageButton.f10453e);
                accessibilityNodeInfo.setChecked(checkableImageButton.f10452d);
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo2 = gVar.f6901a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                accessibilityNodeInfo2.setCheckable(((NavigationMenuItemView) obj).f10458K);
                break;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, gVar.f6901a);
                k kVar = (k) obj;
                gVar.j(kVar.f10399v0.getVisibility() == 0 ? kVar.u(R.string.mtrl_picker_toggle_to_year_selection) : kVar.u(R.string.mtrl_picker_toggle_to_day_selection));
                break;
        }
    }
}
