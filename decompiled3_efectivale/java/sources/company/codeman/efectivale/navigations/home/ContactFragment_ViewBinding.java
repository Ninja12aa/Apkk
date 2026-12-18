package company.codeman.efectivale.navigations.home;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
