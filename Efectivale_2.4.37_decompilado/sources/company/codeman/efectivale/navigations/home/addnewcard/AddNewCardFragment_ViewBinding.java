package company.codeman.efectivale.navigations.home.addnewcard;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AddNewCardFragment_ViewBinding implements Unbinder {
    private AddNewCardFragment target;

    @UiThread
    public AddNewCardFragment_ViewBinding(AddNewCardFragment addNewCardFragment, View view) {
        this.target = addNewCardFragment;
        addNewCardFragment.ivTypeCard = (ImageView) n0.a.c(view, R.id.iv_type_card, "field 'ivTypeCard'", ImageView.class);
        addNewCardFragment.spinnerTypeCard = (Spinner) n0.a.c(view, R.id.spiner_type_card, "field 'spinnerTypeCard'", Spinner.class);
        addNewCardFragment.tilNumberCard = (TextInputLayout) n0.a.c(view, R.id.til_add_number_card, "field 'tilNumberCard'", TextInputLayout.class);
        addNewCardFragment.etNumberCard = (EfectivaleEditText) n0.a.c(view, R.id.et_number_card_add, "field 'etNumberCard'", EfectivaleEditText.class);
        addNewCardFragment.tilDateExpiration = (TextInputLayout) n0.a.c(view, R.id.til_date_expiration, "field 'tilDateExpiration'", TextInputLayout.class);
        addNewCardFragment.etDateExpiration = (EfectivaleEditText) n0.a.c(view, R.id.et_date_expiration, "field 'etDateExpiration'", EfectivaleEditText.class);
        addNewCardFragment.btnCancel = (Button) n0.a.c(view, R.id.btn_cancel_add_card, "field 'btnCancel'", Button.class);
        addNewCardFragment.btnSalve = (Button) n0.a.c(view, R.id.btn_salve_card, "field 'btnSalve'", Button.class);
        addNewCardFragment.llErrorEmptyNumberCard = (LinearLayout) n0.a.c(view, R.id.ll_error_empty_number_card, "field 'llErrorEmptyNumberCard'", LinearLayout.class);
        addNewCardFragment.llErrorEmptyNumberCardText = (EfectivaleTextView) n0.a.c(view, R.id.ll_error_empty_number_card_text, "field 'llErrorEmptyNumberCardText'", EfectivaleTextView.class);
        addNewCardFragment.llErrorEmptyDateExpiration = (LinearLayout) n0.a.c(view, R.id.ll_error_empty_date_expiration, "field 'llErrorEmptyDateExpiration'", LinearLayout.class);
        addNewCardFragment.rlDateExpitation = (RelativeLayout) n0.a.c(view, R.id.rl_date_expiration, "field 'rlDateExpitation'", RelativeLayout.class);
        addNewCardFragment.rlVerifyCodCont = (RelativeLayout) n0.a.c(view, R.id.rl_verify_cod_cont, "field 'rlVerifyCodCont'", RelativeLayout.class);
        addNewCardFragment.rlNumberNip = (RelativeLayout) n0.a.c(view, R.id.rl_nip_number, "field 'rlNumberNip'", RelativeLayout.class);
        addNewCardFragment.tilNipNumber = (TextInputLayout) n0.a.c(view, R.id.til_nip_number, "field 'tilNipNumber'", TextInputLayout.class);
        addNewCardFragment.etNipNumber = (EfectivaleEditText) n0.a.c(view, R.id.et_nip_number, "field 'etNipNumber'", EfectivaleEditText.class);
        addNewCardFragment.llErrorEmptyNumberNip = (LinearLayout) n0.a.c(view, R.id.ll_error_empty_number_nip, "field 'llErrorEmptyNumberNip'", LinearLayout.class);
        addNewCardFragment.tvErrorNip = (EfectivaleTextView) n0.a.c(view, R.id.tv_error_nip, "field 'tvErrorNip'", EfectivaleTextView.class);
        addNewCardFragment.rlNumberEmployer = (RelativeLayout) n0.a.c(view, R.id.rl_number_employer, "field 'rlNumberEmployer'", RelativeLayout.class);
        addNewCardFragment.tilEmployerNumber = (TextInputLayout) n0.a.c(view, R.id.til_number_employer, "field 'tilEmployerNumber'", TextInputLayout.class);
        addNewCardFragment.etEmployerNumber = (EfectivaleEditText) n0.a.c(view, R.id.et_number_employer, "field 'etEmployerNumber'", EfectivaleEditText.class);
        addNewCardFragment.llErrorEmptyNumberEmployer = (LinearLayout) n0.a.c(view, R.id.ll_error_empty_number_employee, "field 'llErrorEmptyNumberEmployer'", LinearLayout.class);
        addNewCardFragment.tvErrorEmployer = (EfectivaleTextView) n0.a.c(view, R.id.tv_error_employee, "field 'tvErrorEmployer'", EfectivaleTextView.class);
        addNewCardFragment.btnCancelCod = (EfectivaleButton) n0.a.c(view, R.id.btn_cancel_cod_add, "field 'btnCancelCod'", EfectivaleButton.class);
        addNewCardFragment.btnContinueCod = (EfectivaleButton) n0.a.c(view, R.id.btn_button_continue_cod_add, "field 'btnContinueCod'", EfectivaleButton.class);
        addNewCardFragment.etCodigo = (EfectivaleEditText) n0.a.c(view, R.id.et_verify_cod_add, "field 'etCodigo'", EfectivaleEditText.class);
    }

    @CallSuper
    public void unbind() {
        AddNewCardFragment addNewCardFragment = this.target;
        if (addNewCardFragment != null) {
            this.target = null;
            addNewCardFragment.ivTypeCard = null;
            addNewCardFragment.spinnerTypeCard = null;
            addNewCardFragment.tilNumberCard = null;
            addNewCardFragment.etNumberCard = null;
            addNewCardFragment.tilDateExpiration = null;
            addNewCardFragment.etDateExpiration = null;
            addNewCardFragment.btnCancel = null;
            addNewCardFragment.btnSalve = null;
            addNewCardFragment.llErrorEmptyNumberCard = null;
            addNewCardFragment.llErrorEmptyNumberCardText = null;
            addNewCardFragment.llErrorEmptyDateExpiration = null;
            addNewCardFragment.rlDateExpitation = null;
            addNewCardFragment.rlVerifyCodCont = null;
            addNewCardFragment.rlNumberNip = null;
            addNewCardFragment.tilNipNumber = null;
            addNewCardFragment.etNipNumber = null;
            addNewCardFragment.llErrorEmptyNumberNip = null;
            addNewCardFragment.tvErrorNip = null;
            addNewCardFragment.rlNumberEmployer = null;
            addNewCardFragment.tilEmployerNumber = null;
            addNewCardFragment.etEmployerNumber = null;
            addNewCardFragment.llErrorEmptyNumberEmployer = null;
            addNewCardFragment.tvErrorEmployer = null;
            addNewCardFragment.btnCancelCod = null;
            addNewCardFragment.btnContinueCod = null;
            addNewCardFragment.etCodigo = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
