package company.codeman.efectivale.navigations.home.MyProfile.ChangePassword;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChangePasswordFragment_ViewBinding implements Unbinder {
    private ChangePasswordFragment target;

    @UiThread
    public ChangePasswordFragment_ViewBinding(ChangePasswordFragment changePasswordFragment, View view) {
        this.target = changePasswordFragment;
        changePasswordFragment.etCurrentPassword = (EditText) n0.a.c(view, R.id.et_current_password, "field 'etCurrentPassword'", EditText.class);
        changePasswordFragment.etNewPassword = (EditText) n0.a.c(view, R.id.et_new_password, "field 'etNewPassword'", EditText.class);
        changePasswordFragment.etConfirmPassword = (EditText) n0.a.c(view, R.id.et_confirm_password, "field 'etConfirmPassword'", EditText.class);
        changePasswordFragment.btnAccept = (EfectivaleButton) n0.a.c(view, R.id.btn_accept, "field 'btnAccept'", EfectivaleButton.class);
        changePasswordFragment.ivCheckMinChars = (ImageView) n0.a.c(view, R.id.ivCheckMinChars, "field 'ivCheckMinChars'", ImageView.class);
        changePasswordFragment.tvMinChars = (TextView) n0.a.c(view, R.id.tvMinChars, "field 'tvMinChars'", TextView.class);
        changePasswordFragment.ivCheckUpper = (ImageView) n0.a.c(view, R.id.ivCheckUpper, "field 'ivCheckUpper'", ImageView.class);
        changePasswordFragment.tvUpper = (TextView) n0.a.c(view, R.id.tvUpper, "field 'tvUpper'", TextView.class);
        changePasswordFragment.ivCheckLower = (ImageView) n0.a.c(view, R.id.ivCheckLower, "field 'ivCheckLower'", ImageView.class);
        changePasswordFragment.tvLower = (TextView) n0.a.c(view, R.id.tvLower, "field 'tvLower'", TextView.class);
        changePasswordFragment.ivCheckNumber = (ImageView) n0.a.c(view, R.id.ivCheckNumber, "field 'ivCheckNumber'", ImageView.class);
        changePasswordFragment.tvNumber = (TextView) n0.a.c(view, R.id.tvNumber, "field 'tvNumber'", TextView.class);
        changePasswordFragment.ivCheckSpecial = (ImageView) n0.a.c(view, R.id.ivCheckSpecial, "field 'ivCheckSpecial'", ImageView.class);
        changePasswordFragment.tvSpecial = (TextView) n0.a.c(view, R.id.tvSpecial, "field 'tvSpecial'", TextView.class);
        changePasswordFragment.ivCheckMatch = (ImageView) n0.a.c(view, R.id.ivCheckMatch, "field 'ivCheckMatch'", ImageView.class);
        changePasswordFragment.tvMatch = (TextView) n0.a.c(view, R.id.tvMatch, "field 'tvMatch'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        ChangePasswordFragment changePasswordFragment = this.target;
        if (changePasswordFragment != null) {
            this.target = null;
            changePasswordFragment.etCurrentPassword = null;
            changePasswordFragment.etNewPassword = null;
            changePasswordFragment.etConfirmPassword = null;
            changePasswordFragment.btnAccept = null;
            changePasswordFragment.ivCheckMinChars = null;
            changePasswordFragment.tvMinChars = null;
            changePasswordFragment.ivCheckUpper = null;
            changePasswordFragment.tvUpper = null;
            changePasswordFragment.ivCheckLower = null;
            changePasswordFragment.tvLower = null;
            changePasswordFragment.ivCheckNumber = null;
            changePasswordFragment.tvNumber = null;
            changePasswordFragment.ivCheckSpecial = null;
            changePasswordFragment.tvSpecial = null;
            changePasswordFragment.ivCheckMatch = null;
            changePasswordFragment.tvMatch = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
