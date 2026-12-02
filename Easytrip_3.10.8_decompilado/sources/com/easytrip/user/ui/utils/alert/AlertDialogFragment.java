package com.easytrip.user.ui.utils.alert;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import com.easytrip.user.R;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.databinding.AlertLayoutBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlertDialogFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J$\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/easytrip/user/ui/utils/alert/AlertDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", "title", "", "message", "labelBtnAccept", "labelBtnCancel", "isOnlyBtnAcceptAction", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/easytrip/user/ui/utils/alert/IListeneAlertDialog;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/easytrip/user/ui/utils/alert/IListeneAlertDialog;)V", "_binding", "Lcom/easytrip/user/databinding/AlertLayoutBinding;", "amountNewRecharge", "", "onClick", "", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AlertDialogFragment extends DialogFragment implements View.OnClickListener {
    private AlertLayoutBinding _binding;
    private int amountNewRecharge;
    private final boolean isOnlyBtnAcceptAction;
    private final String labelBtnAccept;
    private final String labelBtnCancel;
    private final IListeneAlertDialog listener;
    private final String message;
    private final String title;

    public AlertDialogFragment(String title, String message, String labelBtnAccept, String labelBtnCancel, boolean z, IListeneAlertDialog listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(labelBtnAccept, "labelBtnAccept");
        Intrinsics.checkNotNullParameter(labelBtnCancel, "labelBtnCancel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.title = title;
        this.message = message;
        this.labelBtnAccept = labelBtnAccept;
        this.labelBtnCancel = labelBtnCancel;
        this.isOnlyBtnAcceptAction = z;
        this.listener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            Serializable serializable = requireArguments().getSerializable(Constants.AMOUNT_SPEI);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.Int");
            this.amountNewRecharge = ((Integer) serializable).intValue();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.alert_layout, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = (AlertLayoutBinding) inflate;
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog);
            if (dialog.getWindow() != null) {
                Dialog dialog2 = getDialog();
                Intrinsics.checkNotNull(dialog2);
                Window window = dialog2.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                }
                Dialog dialog3 = getDialog();
                Intrinsics.checkNotNull(dialog3);
                Window window2 = dialog3.getWindow();
                if (window2 != null) {
                    window2.requestFeature(1);
                }
            }
        }
        AlertLayoutBinding alertLayoutBinding = this._binding;
        if (alertLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding = null;
        }
        View root = alertLayoutBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ExtensionFunctionsKt.setWidthPercent(this, 90);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        AlertLayoutBinding alertLayoutBinding = this._binding;
        AlertLayoutBinding alertLayoutBinding2 = null;
        if (alertLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding = null;
        }
        AlertDialogFragment alertDialogFragment = this;
        alertLayoutBinding.btnCancel.setOnClickListener(alertDialogFragment);
        AlertLayoutBinding alertLayoutBinding3 = this._binding;
        if (alertLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding3 = null;
        }
        alertLayoutBinding3.btnContinue.setOnClickListener(alertDialogFragment);
        AlertLayoutBinding alertLayoutBinding4 = this._binding;
        if (alertLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding4 = null;
        }
        alertLayoutBinding4.tvTitleAlert.setText(this.title);
        AlertLayoutBinding alertLayoutBinding5 = this._binding;
        if (alertLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding5 = null;
        }
        alertLayoutBinding5.tvMessageAlert.setText(this.message);
        AlertLayoutBinding alertLayoutBinding6 = this._binding;
        if (alertLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding6 = null;
        }
        alertLayoutBinding6.btnContinue.setText(this.labelBtnAccept);
        AlertLayoutBinding alertLayoutBinding7 = this._binding;
        if (alertLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding7 = null;
        }
        alertLayoutBinding7.btnCancel.setText(this.labelBtnCancel);
        if (this.isOnlyBtnAcceptAction) {
            AlertLayoutBinding alertLayoutBinding8 = this._binding;
            if (alertLayoutBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                alertLayoutBinding8 = null;
            }
            alertLayoutBinding8.clContenedorCancelarAlert.setVisibility(8);
            AlertLayoutBinding alertLayoutBinding9 = this._binding;
            if (alertLayoutBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                alertLayoutBinding2 = alertLayoutBinding9;
            }
            alertLayoutBinding2.clContenedorAceptarAlert.setVisibility(0);
            return;
        }
        AlertLayoutBinding alertLayoutBinding10 = this._binding;
        if (alertLayoutBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding10 = null;
        }
        alertLayoutBinding10.clContenedorCancelarAlert.setVisibility(0);
        AlertLayoutBinding alertLayoutBinding11 = this._binding;
        if (alertLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            alertLayoutBinding2 = alertLayoutBinding11;
        }
        alertLayoutBinding2.clContenedorAceptarAlert.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        AlertLayoutBinding alertLayoutBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        AlertLayoutBinding alertLayoutBinding2 = this._binding;
        if (alertLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            alertLayoutBinding2 = null;
        }
        int id = alertLayoutBinding2.btnCancel.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            dismiss();
            this.listener.actionForButtonCancel();
            return;
        }
        AlertLayoutBinding alertLayoutBinding3 = this._binding;
        if (alertLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            alertLayoutBinding = alertLayoutBinding3;
        }
        int id2 = alertLayoutBinding.btnContinue.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            dismiss();
            this.listener.actionForButtonAccept();
        }
    }
}
