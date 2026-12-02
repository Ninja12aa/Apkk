package company.codeman.efectivale.utils.CustomDialogs;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.k;
import androidx.fragment.app.q;
import b5.h;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.navigations.home.cardmanagement.beans.OnRecoverNipListener;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.CustomDialogs.RecoverNipDialogFragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RecoverNipDialogFragment extends k {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnCancel;

    @BindView
    EfectivaleEditText etPassword;

    @BindView
    LinearLayout llErrorPassword;

    @BindView
    RelativeLayout rlPassword;

    /* renamed from: t, reason: collision with root package name */
    private OnRecoverNipListener f11371t;

    @BindView
    TextInputLayout tilPassword;

    @BindView
    EfectivaleTextView tvErrorPassword;

    @BindView
    EfectivaleTextView tvText;

    @BindView
    EfectivaleTextView tvTitle;

    /* renamed from: u, reason: collision with root package name */
    View.OnClickListener f11372u = new View.OnClickListener() { // from class: c5.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RecoverNipDialogFragment.this.lambda$new$0(view);
        }
    };

    /* renamed from: v, reason: collision with root package name */
    TextWatcher f11373v = new a();

    public static RecoverNipDialogFragment E(String str, String str2, String str3, boolean z6) {
        RecoverNipDialogFragment recoverNipDialogFragment = new RecoverNipDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ARG_DIALOG_TITLE", str);
        bundle.putString("ARG_DIALOG_TEXT", str2);
        bundle.putString("ARG_DIALOG_NIP_RECOVER", str3);
        bundle.putBoolean("ARG_DIALOG_IS_CANCELABLE", z6);
        recoverNipDialogFragment.setArguments(bundle);
        return recoverNipDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_accept) {
            if (id == R.id.btn_cancel) {
                p();
            }
        } else if (validateForm()) {
            this.f11371t.onRecoverNIP(this.etPassword.getText().toString());
            p();
        }
    }

    private boolean validateForm() {
        if (!this.etPassword.getText().toString().isEmpty() && this.etPassword.getText().toString().matches("(?=.*[A-Z])(?=.*[0-9])(?=.*[a-z])(?=.*[!&^%$#@()/*]).{8,}")) {
            h.b(getActivity(), this.llErrorPassword, this.tilPassword, this.etPassword);
            return true;
        }
        h.c(getActivity(), this.llErrorPassword, this.tilPassword, this.etPassword);
        return false;
    }

    public void F(OnRecoverNipListener onRecoverNipListener) {
        this.f11371t = onRecoverNipListener;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_recover_nip, viewGroup);
        ButterKnife.b(this, inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.tvTitle.setText(getArguments().getString("ARG_DIALOG_TITLE"));
        this.tvText.setText(getArguments().getString("ARG_DIALOG_TEXT"));
        this.btnAccept.setText(getArguments().getString("ARG_DIALOG_NIP_RECOVER"));
        this.etPassword.addTextChangedListener(this.f11373v);
        this.btnAccept.setOnClickListener(this.f11372u);
        this.btnCancel.setOnClickListener(this.f11372u);
        z(getArguments().getBoolean("ARG_DIALOG_IS_CANCELABLE"));
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (RecoverNipDialogFragment.this.llErrorPassword.getVisibility() == 0) {
                q activity = RecoverNipDialogFragment.this.getActivity();
                RecoverNipDialogFragment recoverNipDialogFragment = RecoverNipDialogFragment.this;
                h.b(activity, recoverNipDialogFragment.llErrorPassword, recoverNipDialogFragment.tilPassword, recoverNipDialogFragment.etPassword);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }
}
