package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import android.widget.CheckBox;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class BaseUrlDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private BaseUrlDialogFragment f11355b;

    @UiThread
    public BaseUrlDialogFragment_ViewBinding(BaseUrlDialogFragment baseUrlDialogFragment, View view) {
        this.f11355b = baseUrlDialogFragment;
        baseUrlDialogFragment.tvBaseUrl = (EfectivaleTextView) a.c(view, R.id.tv_base_url, "field 'tvBaseUrl'", EfectivaleTextView.class);
        baseUrlDialogFragment.cbDesarrollo = (CheckBox) a.c(view, R.id.cb_desarrollo, "field 'cbDesarrollo'", CheckBox.class);
        baseUrlDialogFragment.cbJuan = (CheckBox) a.c(view, R.id.cb_juan, "field 'cbJuan'", CheckBox.class);
        baseUrlDialogFragment.cbLuis = (CheckBox) a.c(view, R.id.cb_luis, "field 'cbLuis'", CheckBox.class);
        baseUrlDialogFragment.etBaseUrl = (EfectivaleEditText) a.c(view, R.id.et_base_url, "field 'etBaseUrl'", EfectivaleEditText.class);
        baseUrlDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept_base_url, "field 'btnAccept'", EfectivaleButton.class);
        baseUrlDialogFragment.btnCancel = (EfectivaleButton) a.c(view, R.id.btn_cancel_base_url, "field 'btnCancel'", EfectivaleButton.class);
    }
}
