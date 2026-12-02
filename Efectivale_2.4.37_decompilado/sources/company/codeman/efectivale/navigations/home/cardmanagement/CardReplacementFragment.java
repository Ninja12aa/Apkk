package company.codeman.efectivale.navigations.home.cardmanagement;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import b5.h;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardReplacementFragment extends CardManagementHeaderFragment {

    @BindView
    EfectivaleButton btnCancelReplacement;

    @BindView
    EfectivaleButton btnRequestReplacement;
    View.OnClickListener clickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.g
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CardReplacementFragment.this.lambda$new$0(view);
        }
    };

    @BindView
    EfectivaleEditText etDescription;

    @BindView
    LinearLayout llDescriptionError;

    @BindView
    RelativeLayout rlReason;

    @BindView
    Spinner spReason;

    @BindView
    TextInputLayout tilDescription;

    private int getReasonValue(String str) {
        str.getClass();
        char c7 = 65535;
        switch (str.hashCode()) {
            case -1744605656:
                if (str.equals("Extravío")) {
                    c7 = 0;
                    break;
                }
                break;
            case -1179681563:
                if (str.equals("Vencimiento")) {
                    c7 = 1;
                    break;
                }
                break;
            case 2552682:
                if (str.equals("Robo")) {
                    c7 = 2;
                    break;
                }
                break;
        }
        switch (c7) {
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
                return 1;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_cancel_replacement) {
            if (id == R.id.btn_request_replacement && validateForm()) {
                if (this.dataCards.getCardType() == 6) {
                    ((CardManagementActivity) getActivity()).sendRequestCancellationRequest(this.etDescription.getText().toString(), 1);
                    return;
                } else {
                    ((CardManagementActivity) getActivity()).sendRequestCancellationRequest(this.etDescription.getText().toString(), getReasonValue(this.spReason.getSelectedItem().toString()));
                    return;
                }
            }
            return;
        }
        getActivity().onBackPressed();
    }

    private boolean validateForm() {
        if (!this.etDescription.getText().toString().isEmpty() && this.etDescription.getText().length() >= 2) {
            h.b(getActivity(), this.llDescriptionError, this.tilDescription, this.etDescription);
            return true;
        }
        h.c(getActivity(), this.llDescriptionError, this.tilDescription, this.etDescription);
        return false;
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_card_replacement;
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        this.btnCancelReplacement.setOnClickListener(this.clickListener);
        this.btnRequestReplacement.setOnClickListener(this.clickListener);
        if (this.dataCards.getCardType() == 6) {
            this.rlReason.setVisibility(8);
        }
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public CardManagementModel createPresentationModel() {
        return CardManagementModel.getInstance();
    }
}
