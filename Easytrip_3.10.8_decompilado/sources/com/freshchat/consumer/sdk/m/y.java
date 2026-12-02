package com.freshchat.consumer.sdk.m;

import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* loaded from: classes3.dex */
public abstract class y extends BottomSheetDialogFragment {
    private int orientation;
    private FrameLayout pq;
    private int ps;
    private int pt;
    private DisplayMetrics pr = new DisplayMetrics();
    private int pu = 1;

    private int S(int i) {
        int i2;
        int T = T(i) - (getContext() != null ? com.freshchat.consumer.sdk.b.i.ca(getContext()) + com.freshchat.consumer.sdk.b.i.cb(getContext()) : 0);
        return (this.pu != 2 && (i2 = this.ps) < T) ? i2 : T;
    }

    private int T(int i) {
        return (i != 1 ? this.pr.heightPixels >= this.pr.widthPixels : this.pr.heightPixels <= this.pr.widthPixels) ? this.pr.widthPixels : this.pr.heightPixels;
    }

    private void hT() {
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.pq.getLayoutParams();
        layoutParams.height = S(this.orientation);
        this.pq.setLayoutParams(layoutParams);
    }

    public void R(int i) {
        this.pu = 1;
        this.ps = i + this.pt;
        hT();
    }

    public int getOrientation() {
        return this.orientation;
    }

    public void hS() {
        if (this.pu != 2) {
            this.pu = 2;
            hT();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.orientation = configuration.orientation;
        hT();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() == null || getActivity().getWindowManager() == null) {
            return;
        }
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(this.pr);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        bottomSheetDialog.setOnShowListener(new z(this, bottomSheetDialog));
        return bottomSheetDialog;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setOrientation(int i) {
        this.orientation = i;
    }
}
