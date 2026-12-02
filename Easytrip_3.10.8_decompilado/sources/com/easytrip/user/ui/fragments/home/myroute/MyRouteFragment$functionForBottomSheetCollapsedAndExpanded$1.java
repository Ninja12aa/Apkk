package com.easytrip.user.ui.fragments.home.myroute;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.easytrip.user.R;
import com.easytrip.user.databinding.FragmentMyRouteBinding;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyRouteFragment.kt */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/easytrip/user/ui/fragments/home/myroute/MyRouteFragment$functionForBottomSheetCollapsedAndExpanded$1", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "onSlide", "", "bottomSheet", "Landroid/view/View;", "slideOffset", "", "onStateChanged", "newState", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyRouteFragment$functionForBottomSheetCollapsedAndExpanded$1 extends BottomSheetBehavior.BottomSheetCallback {
    final /* synthetic */ MyRouteFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MyRouteFragment$functionForBottomSheetCollapsedAndExpanded$1(MyRouteFragment myRouteFragment) {
        this.this$0 = myRouteFragment;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public void onStateChanged(View bottomSheet, int newState) {
        FragmentMyRouteBinding fragmentMyRouteBinding;
        FragmentMyRouteBinding fragmentMyRouteBinding2;
        FragmentMyRouteBinding fragmentMyRouteBinding3;
        FragmentMyRouteBinding fragmentMyRouteBinding4;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        FragmentMyRouteBinding fragmentMyRouteBinding5 = null;
        if (newState == 3) {
            fragmentMyRouteBinding = this.this$0._binding;
            if (fragmentMyRouteBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding = null;
            }
            fragmentMyRouteBinding.bottomSheet.bottomSheet.setBackgroundResource(R.drawable.background_custom_sheet_white_rectangle);
            fragmentMyRouteBinding2 = this.this$0._binding;
            if (fragmentMyRouteBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyRouteBinding5 = fragmentMyRouteBinding2;
            }
            fragmentMyRouteBinding5.bottomSheet.viewTop.setVisibility(4);
            return;
        }
        if (newState != 4) {
            return;
        }
        fragmentMyRouteBinding3 = this.this$0._binding;
        if (fragmentMyRouteBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding3 = null;
        }
        fragmentMyRouteBinding3.bottomSheet.bottomSheet.setBackgroundResource(R.drawable.background_custom_sheet_white);
        fragmentMyRouteBinding4 = this.this$0._binding;
        if (fragmentMyRouteBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyRouteBinding5 = fragmentMyRouteBinding4;
        }
        fragmentMyRouteBinding5.bottomSheet.viewTop.setVisibility(0);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public void onSlide(View bottomSheet, float slideOffset) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        bottomSheet.setOnTouchListener(new View.OnTouchListener() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$functionForBottomSheetCollapsedAndExpanded$1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean onSlide$lambda$0;
                onSlide$lambda$0 = MyRouteFragment$functionForBottomSheetCollapsedAndExpanded$1.onSlide$lambda$0(view, motionEvent);
                return onSlide$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onSlide$lambda$0(View view, MotionEvent motionEvent) {
        return MotionEventCompat.getActionMasked(motionEvent) != 0;
    }
}
