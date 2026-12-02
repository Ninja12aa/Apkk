package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatButton;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import com.easytrip.user.R;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.databinding.FragmentSpeiCancelRechargeDialogBinding;
import com.easytrip.user.ui.fragments.home.interfaces.IListenerCancelRechargeSpei;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeiCancelRechargeDialogFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J$\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/SpeiCancelRechargeDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerCancelRechargeSpei;", "(Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerCancelRechargeSpei;)V", "_binding", "Lcom/easytrip/user/databinding/FragmentSpeiCancelRechargeDialogBinding;", "amountNewRecharge", "", "onClick", "", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SpeiCancelRechargeDialogFragment extends DialogFragment implements View.OnClickListener {
    private FragmentSpeiCancelRechargeDialogBinding _binding;
    private int amountNewRecharge;
    private final IListenerCancelRechargeSpei listener;

    public SpeiCancelRechargeDialogFragment(IListenerCancelRechargeSpei listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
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
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_spei_cancel_recharge_dialog, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = (FragmentSpeiCancelRechargeDialogBinding) inflate;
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
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding = this._binding;
        if (fragmentSpeiCancelRechargeDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiCancelRechargeDialogBinding = null;
        }
        View root = fragmentSpeiCancelRechargeDialogBinding.getRoot();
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
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding = this._binding;
        if (fragmentSpeiCancelRechargeDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiCancelRechargeDialogBinding = null;
        }
        SpeiCancelRechargeDialogFragment speiCancelRechargeDialogFragment = this;
        fragmentSpeiCancelRechargeDialogBinding.btnClose.setOnClickListener(speiCancelRechargeDialogFragment);
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding2 = this._binding;
        if (fragmentSpeiCancelRechargeDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiCancelRechargeDialogBinding2 = null;
        }
        fragmentSpeiCancelRechargeDialogBinding2.btnKeepRecharge.setOnClickListener(speiCancelRechargeDialogFragment);
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding3 = this._binding;
        if (fragmentSpeiCancelRechargeDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiCancelRechargeDialogBinding3 = null;
        }
        fragmentSpeiCancelRechargeDialogBinding3.btnCancelRechargeStartNew.setOnClickListener(speiCancelRechargeDialogFragment);
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding4 = this._binding;
        if (fragmentSpeiCancelRechargeDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiCancelRechargeDialogBinding4 = null;
        }
        AppCompatButton appCompatButton = fragmentSpeiCancelRechargeDialogBinding4.btnCancelRechargeStartNew;
        Context context = getContext();
        appCompatButton.setText(context != null ? context.getString(R.string.cancelar_recarga_anterior, String.valueOf(this.amountNewRecharge)) : null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding2 = this._binding;
        if (fragmentSpeiCancelRechargeDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiCancelRechargeDialogBinding2 = null;
        }
        int id = fragmentSpeiCancelRechargeDialogBinding2.btnClose.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            dismiss();
            this.listener.keepRecharge();
            return;
        }
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding3 = this._binding;
        if (fragmentSpeiCancelRechargeDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiCancelRechargeDialogBinding3 = null;
        }
        int id2 = fragmentSpeiCancelRechargeDialogBinding3.btnKeepRecharge.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            dismiss();
            this.listener.keepRecharge();
            return;
        }
        FragmentSpeiCancelRechargeDialogBinding fragmentSpeiCancelRechargeDialogBinding4 = this._binding;
        if (fragmentSpeiCancelRechargeDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSpeiCancelRechargeDialogBinding = fragmentSpeiCancelRechargeDialogBinding4;
        }
        int id3 = fragmentSpeiCancelRechargeDialogBinding.btnCancelRechargeStartNew.getId();
        if (valueOf != null && valueOf.intValue() == id3) {
            dismiss();
            this.listener.cancelPreviousRechargeAndStartNew();
        }
    }
}
