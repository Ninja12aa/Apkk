package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChangeNipPassDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private ChangeNipPassDialogFragment f11368b;

    @UiThread
    public ChangeNipPassDialogFragment_ViewBinding(ChangeNipPassDialogFragment changeNipPassDialogFragment, View view) {
        this.f11368b = changeNipPassDialogFragment;
        changeNipPassDialogFragment.etCurrentPassword = (EditText) a.c(view, R.id.et_current_password, "field 'etCurrentPassword'", EditText.class);
        changeNipPassDialogFragment.etNewPassword = (EditText) a.c(view, R.id.et_new_password, "field 'etNewPassword'", EditText.class);
        changeNipPassDialogFragment.etConfirmPassword = (EditText) a.c(view, R.id.et_confirm_password, "field 'etConfirmPassword'", EditText.class);
        changeNipPassDialogFragment.ivCheckMinChars = (ImageView) a.c(view, R.id.ivCheckMinChars, "field 'ivCheckMinChars'", ImageView.class);
        changeNipPassDialogFragment.tvMinChars = (TextView) a.c(view, R.id.tvMinChars, "field 'tvMinChars'", TextView.class);
        changeNipPassDialogFragment.ivCheckUpper = (ImageView) a.c(view, R.id.ivCheckUpper, "field 'ivCheckUpper'", ImageView.class);
        changeNipPassDialogFragment.tvUpper = (TextView) a.c(view, R.id.tvUpper, "field 'tvUpper'", TextView.class);
        changeNipPassDialogFragment.ivCheckLower = (ImageView) a.c(view, R.id.ivCheckLower, "field 'ivCheckLower'", ImageView.class);
        changeNipPassDialogFragment.tvLower = (TextView) a.c(view, R.id.tvLower, "field 'tvLower'", TextView.class);
        changeNipPassDialogFragment.ivCheckNumber = (ImageView) a.c(view, R.id.ivCheckNumber, "field 'ivCheckNumber'", ImageView.class);
        changeNipPassDialogFragment.tvNumber = (TextView) a.c(view, R.id.tvNumber, "field 'tvNumber'", TextView.class);
        changeNipPassDialogFragment.ivCheckSpecial = (ImageView) a.c(view, R.id.ivCheckSpecial, "field 'ivCheckSpecial'", ImageView.class);
        changeNipPassDialogFragment.tvSpecial = (TextView) a.c(view, R.id.tvSpecial, "field 'tvSpecial'", TextView.class);
        changeNipPassDialogFragment.ivCheckMatch = (ImageView) a.c(view, R.id.ivCheckMatch, "field 'ivCheckMatch'", ImageView.class);
        changeNipPassDialogFragment.tvMatch = (TextView) a.c(view, R.id.tvMatch, "field 'tvMatch'", TextView.class);
        changeNipPassDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept, "field 'btnAccept'", EfectivaleButton.class);
        changeNipPassDialogFragment.btnCancel = (EfectivaleButton) a.c(view, R.id.btn_cancel, "field 'btnCancel'", EfectivaleButton.class);
    }
}
