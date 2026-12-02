package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import com.easytrip.user.R;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.models.speiRecharges.PaymentIntentObject;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.databinding.FragmentSpeiDialogBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeiDialogFragment.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/SpeiDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentSpeiDialogBinding;", "objectSpei", "Lcom/easytrip/user/core/models/speiRecharges/PaymentIntentObject;", "onClick", "", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SpeiDialogFragment extends DialogFragment implements View.OnClickListener {
    private FragmentSpeiDialogBinding _binding;
    private PaymentIntentObject objectSpei;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            Serializable serializable = requireArguments().getSerializable(Constants.OBJECT_SPEI);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.easytrip.user.core.models.speiRecharges.PaymentIntentObject");
            this.objectSpei = (PaymentIntentObject) serializable;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_spei_dialog, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = (FragmentSpeiDialogBinding) inflate;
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
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding = this._binding;
        if (fragmentSpeiDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding = null;
        }
        View root = fragmentSpeiDialogBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String str;
        String bankName;
        String reference;
        String clabe;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ExtensionFunctionsKt.setWidthPercent(this, 90);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding = this._binding;
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding2 = null;
        if (fragmentSpeiDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding = null;
        }
        SpeiDialogFragment speiDialogFragment = this;
        fragmentSpeiDialogBinding.btnClose.setOnClickListener(speiDialogFragment);
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding3 = this._binding;
        if (fragmentSpeiDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding3 = null;
        }
        fragmentSpeiDialogBinding3.cardInstructions.setOnClickListener(speiDialogFragment);
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding4 = this._binding;
        if (fragmentSpeiDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding4 = null;
        }
        fragmentSpeiDialogBinding4.ivCLABECopy.setOnClickListener(speiDialogFragment);
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding5 = this._binding;
        if (fragmentSpeiDialogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding5 = null;
        }
        fragmentSpeiDialogBinding5.ivBeneficiarioCopy.setOnClickListener(speiDialogFragment);
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding6 = this._binding;
        if (fragmentSpeiDialogBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding6 = null;
        }
        fragmentSpeiDialogBinding6.ivReferenceCopy.setOnClickListener(speiDialogFragment);
        if (this.objectSpei != null) {
            FragmentSpeiDialogBinding fragmentSpeiDialogBinding7 = this._binding;
            if (fragmentSpeiDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSpeiDialogBinding7 = null;
            }
            TextView textView = fragmentSpeiDialogBinding7.txtTotalCostContent;
            Context context = getContext();
            if (context != null) {
                PaymentIntentObject paymentIntentObject = this.objectSpei;
                str = context.getString(R.string.total_cost_spei, String.valueOf((paymentIntentObject != null ? paymentIntentObject.getAmount() : 0) / 100));
            } else {
                str = null;
            }
            textView.setText(str);
            FragmentSpeiDialogBinding fragmentSpeiDialogBinding8 = this._binding;
            if (fragmentSpeiDialogBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSpeiDialogBinding8 = null;
            }
            TextView textView2 = fragmentSpeiDialogBinding8.txtCLABEContent;
            PaymentIntentObject paymentIntentObject2 = this.objectSpei;
            textView2.setText((paymentIntentObject2 == null || (clabe = paymentIntentObject2.getClabe()) == null) ? "" : clabe);
            FragmentSpeiDialogBinding fragmentSpeiDialogBinding9 = this._binding;
            if (fragmentSpeiDialogBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSpeiDialogBinding9 = null;
            }
            TextView textView3 = fragmentSpeiDialogBinding9.txtReferenciaContent;
            PaymentIntentObject paymentIntentObject3 = this.objectSpei;
            textView3.setText((paymentIntentObject3 == null || (reference = paymentIntentObject3.getReference()) == null) ? "" : reference);
            FragmentSpeiDialogBinding fragmentSpeiDialogBinding10 = this._binding;
            if (fragmentSpeiDialogBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSpeiDialogBinding2 = fragmentSpeiDialogBinding10;
            }
            TextView textView4 = fragmentSpeiDialogBinding2.txtNameBankContent;
            PaymentIntentObject paymentIntentObject4 = this.objectSpei;
            textView4.setText((paymentIntentObject4 == null || (bankName = paymentIntentObject4.getBankName()) == null) ? "" : bankName);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding2 = this._binding;
        if (fragmentSpeiDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding2 = null;
        }
        int id = fragmentSpeiDialogBinding2.btnClose.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            dismiss();
            return;
        }
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding3 = this._binding;
        if (fragmentSpeiDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding3 = null;
        }
        int id2 = fragmentSpeiDialogBinding3.cardInstructions.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            PaymentIntentObject paymentIntentObject = this.objectSpei;
            if (paymentIntentObject != null) {
                EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
                String hostedInstructionsUrl = paymentIntentObject.getHostedInstructionsUrl();
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                companion.openNavegador(hostedInstructionsUrl, requireContext);
                return;
            }
            return;
        }
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding4 = this._binding;
        if (fragmentSpeiDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding4 = null;
        }
        int id3 = fragmentSpeiDialogBinding4.ivCLABECopy.getId();
        if (valueOf != null && valueOf.intValue() == id3) {
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("clipboard") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            FragmentSpeiDialogBinding fragmentSpeiDialogBinding5 = this._binding;
            if (fragmentSpeiDialogBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSpeiDialogBinding = fragmentSpeiDialogBinding5;
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText(r5, fragmentSpeiDialogBinding.txtCLABEContent.getText()));
            Toast.makeText(requireContext(), "Texto copiado", 0).show();
            return;
        }
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding6 = this._binding;
        if (fragmentSpeiDialogBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding6 = null;
        }
        int id4 = fragmentSpeiDialogBinding6.ivBeneficiarioCopy.getId();
        if (valueOf != null && valueOf.intValue() == id4) {
            Context context2 = getContext();
            Object systemService2 = context2 != null ? context2.getSystemService("clipboard") : null;
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager2 = (ClipboardManager) systemService2;
            FragmentSpeiDialogBinding fragmentSpeiDialogBinding7 = this._binding;
            if (fragmentSpeiDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSpeiDialogBinding = fragmentSpeiDialogBinding7;
            }
            clipboardManager2.setPrimaryClip(ClipData.newPlainText(r5, fragmentSpeiDialogBinding.txtBeneficiarioContent.getText()));
            Toast.makeText(requireContext(), "Texto copiado", 0).show();
            return;
        }
        FragmentSpeiDialogBinding fragmentSpeiDialogBinding8 = this._binding;
        if (fragmentSpeiDialogBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiDialogBinding8 = null;
        }
        int id5 = fragmentSpeiDialogBinding8.ivReferenceCopy.getId();
        if (valueOf != null && valueOf.intValue() == id5) {
            Context context3 = getContext();
            Object systemService3 = context3 != null ? context3.getSystemService("clipboard") : null;
            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager3 = (ClipboardManager) systemService3;
            FragmentSpeiDialogBinding fragmentSpeiDialogBinding9 = this._binding;
            if (fragmentSpeiDialogBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSpeiDialogBinding = fragmentSpeiDialogBinding9;
            }
            clipboardManager3.setPrimaryClip(ClipData.newPlainText(r5, fragmentSpeiDialogBinding.txtReferenciaContent.getText()));
            Toast.makeText(requireContext(), "Texto copiado", 0).show();
        }
    }
}
