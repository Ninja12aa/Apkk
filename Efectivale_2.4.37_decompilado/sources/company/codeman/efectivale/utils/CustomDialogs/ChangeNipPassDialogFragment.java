package company.codeman.efectivale.utils.CustomDialogs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.k;
import butterknife.BindView;
import butterknife.ButterKnife;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.utils.CustomDialogs.ChangeNipPassDialogFragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChangeNipPassDialogFragment extends k {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnCancel;

    @BindView
    EditText etConfirmPassword;

    @BindView
    EditText etCurrentPassword;

    @BindView
    EditText etNewPassword;

    @BindView
    ImageView ivCheckLower;

    @BindView
    ImageView ivCheckMatch;

    @BindView
    ImageView ivCheckMinChars;

    @BindView
    ImageView ivCheckNumber;

    @BindView
    ImageView ivCheckSpecial;

    @BindView
    ImageView ivCheckUpper;

    /* renamed from: t, reason: collision with root package name */
    private OnChangeListener f11366t;

    @BindView
    TextView tvLower;

    @BindView
    TextView tvMatch;

    @BindView
    TextView tvMinChars;

    @BindView
    TextView tvNumber;

    @BindView
    TextView tvSpecial;

    @BindView
    TextView tvUpper;

    /* renamed from: u, reason: collision with root package name */
    View.OnClickListener f11367u = new View.OnClickListener() { // from class: c5.c
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChangeNipPassDialogFragment.this.lambda$new$0(view);
        }
    };

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnChangeListener {
        void onChange(String str, String str2);
    }

    public static ChangeNipPassDialogFragment E(boolean z6, String str, String str2, String str3, String str4, String str5, boolean z7) {
        ChangeNipPassDialogFragment changeNipPassDialogFragment = new ChangeNipPassDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ARG_DIALOG_TITLE", str);
        bundle.putString("ARG_DIALOG_QUESTION_ACCEPT", str5);
        bundle.putString("ARG_DIALOG_ACTUAL", str2);
        bundle.putString("ARG_DIALOG_NEW", str3);
        bundle.putString("ARG_DIALOG_CONFIRM", str4);
        bundle.putBoolean("ARG_DIALOG_NIP_CHANGE", z6);
        bundle.putBoolean("ARG_DIALOG_IS_CANCELABLE", z7);
        changeNipPassDialogFragment.setArguments(bundle);
        return changeNipPassDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_accept) {
            if (id == R.id.btn_cancel) {
                p();
            }
        } else if (validateForm()) {
            this.f11366t.onChange(this.etCurrentPassword.getText().toString(), this.etNewPassword.getText().toString());
            p();
        }
    }

    private boolean validateForm() {
        return true;
    }

    public void F(OnChangeListener onChangeListener) {
        this.f11366t = onChangeListener;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_change_user_password, viewGroup);
        ButterKnife.b(this, inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.btnAccept.setText(getArguments().getString("ARG_DIALOG_QUESTION_ACCEPT"));
        z(getArguments().getBoolean("ARG_DIALOG_IS_CANCELABLE"));
        this.btnAccept.setOnClickListener(this.f11367u);
        this.btnCancel.setOnClickListener(this.f11367u);
    }
}
