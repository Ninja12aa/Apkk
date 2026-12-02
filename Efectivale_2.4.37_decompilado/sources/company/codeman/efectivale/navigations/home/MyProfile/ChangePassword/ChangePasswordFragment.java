package company.codeman.efectivale.navigations.home.MyProfile.ChangePassword;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChangePasswordFragment extends BaseFragmentMVP<ChangePasswordModel, ChangePasswordView, ChangePasswordPresenter> implements ChangePasswordView {

    @BindView
    EfectivaleButton btnAccept;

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
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordFragment.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ChangePasswordFragment.this.validateForm()) {
                ((ChangePasswordPresenter) ChangePasswordFragment.this.getPresenter()).setNewPassword(ChangePasswordFragment.this.etCurrentPassword.getText().toString(), ChangePasswordFragment.this.etNewPassword.getText().toString(), false);
            }
        }
    };
    private ProgressDialog progressDialog;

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

    public static /* synthetic */ boolean m(EditText editText, View view, MotionEvent motionEvent) {
        boolean z6;
        if (motionEvent.getAction() == 1 && editText.getCompoundDrawables()[2] != null) {
            if (motionEvent.getRawX() >= (editText.getRight() - editText.getCompoundDrawables()[2].getBounds().width()) - editText.getPaddingRight()) {
                view.performClick();
                if (editText.getInputType() == 145) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Typeface typeface = editText.getTypeface();
                if (z6) {
                    editText.setInputType(129);
                    editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_eye_gray, 0);
                } else {
                    editText.setInputType(145);
                    editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_eye_blue, 0);
                }
                editText.setTypeface(typeface);
                editText.setSelection(editText.getText().length());
                return true;
            }
        }
        return false;
    }

    public static ChangePasswordFragment newInstance() {
        return new ChangePasswordFragment();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void setupPasswordVisibility(final EditText editText) {
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ChangePasswordFragment.m(editText, view, motionEvent);
            }
        });
    }

    private void setupTextWatcher() {
        this.etCurrentPassword.addTextChangedListener(new TextWatcher() { // from class: company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordFragment.1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
                ChangePasswordFragment.this.etCurrentPassword.setError(null);
                ChangePasswordFragment.this.etNewPassword.setError(null);
                ChangePasswordFragment.this.etConfirmPassword.setError(null);
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            }
        });
        this.etNewPassword.addTextChangedListener(new TextWatcher() { // from class: company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordFragment.2
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
                String charSequence2 = charSequence.toString();
                ChangePasswordFragment.this.etCurrentPassword.setError(null);
                ChangePasswordFragment.this.etNewPassword.setError(null);
                ChangePasswordFragment.this.etConfirmPassword.setError(null);
                ChangePasswordFragment.this.validateRules(charSequence2);
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            }
        });
        this.etConfirmPassword.addTextChangedListener(new TextWatcher() { // from class: company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordFragment.3
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
                ChangePasswordFragment.this.etCurrentPassword.setError(null);
                ChangePasswordFragment.this.etNewPassword.setError(null);
                ChangePasswordFragment.this.etConfirmPassword.setError(null);
                ChangePasswordFragment changePasswordFragment = ChangePasswordFragment.this;
                changePasswordFragment.validateRules(changePasswordFragment.etNewPassword.getText().toString());
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            }
        });
    }

    private void updateRuleUI(ImageView imageView, TextView textView, boolean z6) {
        if (z6) {
            imageView.setImageResource(R.drawable.ic_check_green);
            textView.setTextColor(ContextCompat.c(getContext(), R.color.grass));
        } else {
            imageView.setImageResource(R.drawable.ic_check_empty);
            textView.setTextColor(ContextCompat.c(getContext(), R.color.color_gray_transparent));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateForm() {
        String trim = this.etCurrentPassword.getText().toString().trim();
        String trim2 = this.etNewPassword.getText().toString().trim();
        String trim3 = this.etConfirmPassword.getText().toString().trim();
        if (trim.isEmpty()) {
            this.etCurrentPassword.setError("La contraseña actual es obligatoria");
            this.etCurrentPassword.requestFocus();
            return false;
        }
        if (trim2.isEmpty()) {
            this.etNewPassword.setError("Ingresa tu nueva contraseña");
            this.etNewPassword.requestFocus();
            return false;
        }
        if (trim2.length() < 10) {
            this.etNewPassword.setError("La contraseña debe tener al menos 10 caracteres");
            this.etNewPassword.requestFocus();
            return false;
        }
        if (trim2.equals(trim)) {
            this.etNewPassword.setError("La nueva contraseña no puede ser igual a la actual");
            this.etNewPassword.requestFocus();
            return false;
        }
        if (!trim2.equals(trim3)) {
            this.etConfirmPassword.setError("Las contraseñas no coinciden");
            this.etConfirmPassword.requestFocus();
            return false;
        }
        return true;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_change_user_password;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_change_user_password, viewGroup, false);
    }

    @Override // company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordView
    public void onErrorChangePassword(String str) {
        hideLoading();
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordView
    public void onSuccessChangePassword(BaseResponse baseResponse) {
        hideLoading();
        if (baseResponse.getCodeResponse() == 1) {
            DialogBuilder.b(baseResponse.getMessage(), getString(R.string.action_accept), getActivity(), false, new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordFragment.5
                @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
                public void OnAcept(DialogInterface dialogInterface, int i6) {
                    if (ChangePasswordFragment.this.getActivity() != null) {
                        EfectivaleApplication.d().e().a("KEY_DATA_USER");
                        Intent intent = new Intent(ChangePasswordFragment.this.getActivity(), (Class<?>) AccessActivity.class);
                        intent.addFlags(268468224);
                        ChangePasswordFragment.this.startActivity(intent);
                        ChangePasswordFragment.this.getActivity().finish();
                    }
                }
            });
            return;
        }
        if (baseResponse.getCodeResponse() == 0) {
            if (this.preferencesHelper.d("KEY_MEMORIA_BTNBIO")) {
                this.preferencesHelper.m(this.etNewPassword.getText().toString());
            }
            DialogBuilder.b(baseResponse.getMessage(), getString(R.string.action_accept), getActivity(), false, new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordFragment.6
                @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
                public void OnAcept(DialogInterface dialogInterface, int i6) {
                    if (ChangePasswordFragment.this.getActivity() != null) {
                        ChangePasswordFragment.this.getActivity().onBackPressed();
                    }
                }
            });
            return;
        }
        DialogBuilder.a(baseResponse.getMessage(), getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.btnAccept.setOnClickListener(this.onClickListener);
        this.btnAccept.setEnabled(false);
        this.btnAccept.setAlpha(0.5f);
        setupTextWatcher();
        setupPasswordVisibility(this.etCurrentPassword);
        setupPasswordVisibility(this.etNewPassword);
        setupPasswordVisibility(this.etConfirmPassword);
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    public void validateRules(String str) {
        boolean z6;
        boolean z7;
        float f6;
        boolean z8 = false;
        if (str.length() >= 10) {
            z6 = true;
        } else {
            z6 = false;
        }
        updateRuleUI(this.ivCheckMinChars, this.tvMinChars, z6);
        boolean matches = str.matches(".*[A-Z].*");
        updateRuleUI(this.ivCheckUpper, this.tvUpper, matches);
        boolean matches2 = str.matches(".*[a-z].*");
        updateRuleUI(this.ivCheckLower, this.tvLower, matches2);
        boolean matches3 = str.matches(".*[0-9].*");
        updateRuleUI(this.ivCheckNumber, this.tvNumber, matches3);
        boolean matches4 = str.matches(".*[!&^%$#@()*/].*");
        updateRuleUI(this.ivCheckSpecial, this.tvSpecial, matches4);
        String obj = this.etConfirmPassword.getText().toString();
        if (!str.isEmpty() && str.equals(obj)) {
            z7 = true;
        } else {
            z7 = false;
        }
        updateRuleUI(this.ivCheckMatch, this.tvMatch, z7);
        if (z6 && matches && matches2 && matches3 && matches4 && z7) {
            z8 = true;
        }
        this.btnAccept.setEnabled(z8);
        EfectivaleButton efectivaleButton = this.btnAccept;
        if (z8) {
            f6 = 1.0f;
        } else {
            f6 = 0.5f;
        }
        efectivaleButton.setAlpha(f6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public ChangePasswordModel createPresentationModel() {
        return new ChangePasswordModel();
    }
}
