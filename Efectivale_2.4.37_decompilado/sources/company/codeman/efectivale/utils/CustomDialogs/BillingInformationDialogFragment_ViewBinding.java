package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BillingInformationDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private BillingInformationDialogFragment f11365b;

    @UiThread
    public BillingInformationDialogFragment_ViewBinding(BillingInformationDialogFragment billingInformationDialogFragment, View view) {
        this.f11365b = billingInformationDialogFragment;
        billingInformationDialogFragment.tvNameCompany = (EfectivaleTextView) a.c(view, R.id.tv_name_company, "field 'tvNameCompany'", EfectivaleTextView.class);
        billingInformationDialogFragment.tvRFC = (EfectivaleTextView) a.c(view, R.id.tv_rfc, "field 'tvRFC'", EfectivaleTextView.class);
        billingInformationDialogFragment.tvAddress = (EfectivaleTextView) a.c(view, R.id.tv_address, "field 'tvAddress'", EfectivaleTextView.class);
        billingInformationDialogFragment.tvEmail = (EfectivaleTextView) a.c(view, R.id.tv_email, "field 'tvEmail'", EfectivaleTextView.class);
        billingInformationDialogFragment.btnShared = (EfectivaleButton) a.c(view, R.id.btn_shared, "field 'btnShared'", EfectivaleButton.class);
        billingInformationDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept, "field 'btnAccept'", EfectivaleButton.class);
    }
}
