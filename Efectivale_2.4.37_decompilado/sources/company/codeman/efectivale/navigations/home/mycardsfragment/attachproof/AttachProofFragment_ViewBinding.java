package company.codeman.efectivale.navigations.home.mycardsfragment.attachproof;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.ui.EfectivaleViewPager;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AttachProofFragment_ViewBinding implements Unbinder {
    private AttachProofFragment target;

    @UiThread
    public AttachProofFragment_ViewBinding(AttachProofFragment attachProofFragment, View view) {
        this.target = attachProofFragment;
        attachProofFragment.tilNameVoucher = (TextInputLayout) a.c(view, R.id.til_name_proof, "field 'tilNameVoucher'", TextInputLayout.class);
        attachProofFragment.etNameVoucher = (EfectivaleEditText) a.c(view, R.id.et_name_proof, "field 'etNameVoucher'", EfectivaleEditText.class);
        attachProofFragment.llErrorEmptyNameVoucher = (LinearLayout) a.c(view, R.id.ll_error_empty_name_proof, "field 'llErrorEmptyNameVoucher'", LinearLayout.class);
        attachProofFragment.tilAmount = (TextInputLayout) a.c(view, R.id.til_amount, "field 'tilAmount'", TextInputLayout.class);
        attachProofFragment.etAmount = (EfectivaleEditText) a.c(view, R.id.et_amount, "field 'etAmount'", EfectivaleEditText.class);
        attachProofFragment.llErrorEmptyAmount = (LinearLayout) a.c(view, R.id.ll_error_empty_amount, "field 'llErrorEmptyAmount'", LinearLayout.class);
        attachProofFragment.vpVoucher = (EfectivaleViewPager) a.c(view, R.id.vp_voucher, "field 'vpVoucher'", EfectivaleViewPager.class);
        attachProofFragment.llIndicators = (LinearLayout) a.c(view, R.id.ll_indicator_voucher, "field 'llIndicators'", LinearLayout.class);
        attachProofFragment.tvAddImage = (EfectivaleTextView) a.c(view, R.id.tv_add_image, "field 'tvAddImage'", EfectivaleTextView.class);
        attachProofFragment.tvDeleteImage = (EfectivaleTextView) a.c(view, R.id.tv_delete_image, "field 'tvDeleteImage'", EfectivaleTextView.class);
        attachProofFragment.btnCancel = (Button) a.c(view, R.id.btn_cancel_attach_proof, "field 'btnCancel'", Button.class);
        attachProofFragment.btnSalve = (Button) a.c(view, R.id.btn_salve_attach_proof, "field 'btnSalve'", Button.class);
    }

    @CallSuper
    public void unbind() {
        AttachProofFragment attachProofFragment = this.target;
        if (attachProofFragment != null) {
            this.target = null;
            attachProofFragment.tilNameVoucher = null;
            attachProofFragment.etNameVoucher = null;
            attachProofFragment.llErrorEmptyNameVoucher = null;
            attachProofFragment.tilAmount = null;
            attachProofFragment.etAmount = null;
            attachProofFragment.llErrorEmptyAmount = null;
            attachProofFragment.vpVoucher = null;
            attachProofFragment.llIndicators = null;
            attachProofFragment.tvAddImage = null;
            attachProofFragment.tvDeleteImage = null;
            attachProofFragment.btnCancel = null;
            attachProofFragment.btnSalve = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
