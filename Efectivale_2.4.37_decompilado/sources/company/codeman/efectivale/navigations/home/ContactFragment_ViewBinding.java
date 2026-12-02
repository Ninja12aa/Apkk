package company.codeman.efectivale.navigations.home;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ContactFragment_ViewBinding implements Unbinder {
    private ContactFragment target;

    @UiThread
    public ContactFragment_ViewBinding(ContactFragment contactFragment, View view) {
        this.target = contactFragment;
        contactFragment.llServicesPhone = (LinearLayout) n0.a.c(view, R.id.ll_services_phone, "field 'llServicesPhone'", LinearLayout.class);
        contactFragment.llBalanceReportPhone = (LinearLayout) n0.a.c(view, R.id.ll_balance_report_phone, "field 'llBalanceReportPhone'", LinearLayout.class);
        contactFragment.llHelpPhone = (LinearLayout) n0.a.c(view, R.id.ll_help_phone, "field 'llHelpPhone'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        ContactFragment contactFragment = this.target;
        if (contactFragment != null) {
            this.target = null;
            contactFragment.llServicesPhone = null;
            contactFragment.llBalanceReportPhone = null;
            contactFragment.llHelpPhone = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
