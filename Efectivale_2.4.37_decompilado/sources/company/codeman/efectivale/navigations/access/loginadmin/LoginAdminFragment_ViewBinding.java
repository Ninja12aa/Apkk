package company.codeman.efectivale.navigations.access.loginadmin;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleEditText;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LoginAdminFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private LoginAdminFragment f11223b;

    @UiThread
    public LoginAdminFragment_ViewBinding(LoginAdminFragment loginAdminFragment, View view) {
        this.f11223b = loginAdminFragment;
        loginAdminFragment.btnAdminLogin = (Button) a.c(view, R.id.btn_admin_login, "field 'btnAdminLogin'", Button.class);
        loginAdminFragment.btnAdminForget = (TextView) a.c(view, R.id.btn_admin_forget, "field 'btnAdminForget'", TextView.class);
        loginAdminFragment.tilUserAdmin = (TextInputLayout) a.c(view, R.id.til_user_admin_login, "field 'tilUserAdmin'", TextInputLayout.class);
        loginAdminFragment.etUserAdmin = (EfectivaleEditText) a.c(view, R.id.et_user_admin_login, "field 'etUserAdmin'", EfectivaleEditText.class);
        loginAdminFragment.tilClientAdmin = (TextInputLayout) a.c(view, R.id.til_client_admin_login, "field 'tilClientAdmin'", TextInputLayout.class);
        loginAdminFragment.etClientAdmin = (EfectivaleEditText) a.c(view, R.id.et_client_admin_login, "field 'etClientAdmin'", EfectivaleEditText.class);
        loginAdminFragment.tilConsigneeAdmin = (TextInputLayout) a.c(view, R.id.til_consignee_admin_login, "field 'tilConsigneeAdmin'", TextInputLayout.class);
        loginAdminFragment.etConsigneeAdmin = (EfectivaleEditText) a.c(view, R.id.et_enter_consignee_admin_login, "field 'etConsigneeAdmin'", EfectivaleEditText.class);
        loginAdminFragment.tilPassAdmin = (TextInputLayout) a.c(view, R.id.til_password_admin_login, "field 'tilPassAdmin'", TextInputLayout.class);
        loginAdminFragment.etPassAdmin = (EfectivaleEditText) a.c(view, R.id.et_enter_password_admin_login, "field 'etPassAdmin'", EfectivaleEditText.class);
    }
}
