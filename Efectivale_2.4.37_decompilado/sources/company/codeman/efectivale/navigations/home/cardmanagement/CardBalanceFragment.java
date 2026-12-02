package company.codeman.efectivale.navigations.home.cardmanagement;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.q;
import b5.h;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.navigations.home.cardmanagement.beans.DecimalsInputFilter;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardBalanceFragment extends CardManagementHeaderFragment {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnCancel;

    @BindView
    EfectivaleEditText etReason;

    @BindView
    EfectivaleEditText etRequest;

    @BindView
    LinearLayout llErrorReason;

    @BindView
    LinearLayout llErrorRequest;

    @BindView
    TextInputLayout tilReason;

    @BindView
    TextInputLayout tilRequest;
    private TextWatcher onTextWatcherListener = new TextWatcher() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.CardBalanceFragment.1
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (!CardBalanceFragment.this.etReason.getText().toString().isEmpty() && CardBalanceFragment.this.etReason.getText().toString().length() > 2) {
                q activity = CardBalanceFragment.this.getActivity();
                CardBalanceFragment cardBalanceFragment = CardBalanceFragment.this;
                h.b(activity, cardBalanceFragment.llErrorReason, cardBalanceFragment.tilReason, cardBalanceFragment.etReason);
            }
            if (!CardBalanceFragment.this.etRequest.getText().toString().equals(".")) {
                if (!CardBalanceFragment.this.etRequest.getText().toString().isEmpty() && Double.parseDouble(CardBalanceFragment.this.etRequest.getText().toString()) > 0.0d) {
                    q activity2 = CardBalanceFragment.this.getActivity();
                    CardBalanceFragment cardBalanceFragment2 = CardBalanceFragment.this;
                    h.b(activity2, cardBalanceFragment2.llErrorRequest, cardBalanceFragment2.tilRequest, cardBalanceFragment2.etRequest);
                    return;
                }
                return;
            }
            q activity3 = CardBalanceFragment.this.getActivity();
            CardBalanceFragment cardBalanceFragment3 = CardBalanceFragment.this;
            h.b(activity3, cardBalanceFragment3.llErrorRequest, cardBalanceFragment3.tilRequest, cardBalanceFragment3.etRequest);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    };
    private View.OnClickListener clickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CardBalanceFragment.this.lambda$new$0(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_accept_amount) {
            if (id == R.id.btn_cancel_amount) {
                getActivity().onBackPressed();
            }
        } else if (validateForm()) {
            ((CardManagementActivity) getActivity()).sendRequestAmountRequest(Float.parseFloat(this.etRequest.getText().toString()), this.etReason.getText().toString());
        }
    }

    private boolean validateForm() {
        if (!this.etReason.getText().toString().isEmpty() && this.etReason.getText().toString().length() >= 2) {
            if (!this.etRequest.getText().toString().isEmpty() && !this.etRequest.getText().toString().equals(".") && Float.parseFloat(this.etRequest.getText().toString()) > 0.0f) {
                return true;
            }
            h.c(getActivity(), this.llErrorRequest, this.tilRequest, this.etRequest);
            return false;
        }
        h.c(getActivity(), this.llErrorReason, this.tilReason, this.etReason);
        return false;
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_card_balance;
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        this.etReason.addTextChangedListener(this.onTextWatcherListener);
        this.etRequest.addTextChangedListener(this.onTextWatcherListener);
        this.etRequest.setFilters(new InputFilter[]{new DecimalsInputFilter(5, 2, 99999.99d)});
        this.btnCancel.setOnClickListener(this.clickListener);
        this.btnAccept.setOnClickListener(this.clickListener);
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
