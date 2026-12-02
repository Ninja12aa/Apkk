package company.codeman.efectivale.navigations.home.MyProfile;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MyProfileFragment_ViewBinding implements Unbinder {
    private MyProfileFragment target;

    @UiThread
    public MyProfileFragment_ViewBinding(MyProfileFragment myProfileFragment, View view) {
        this.target = myProfileFragment;
        myProfileFragment.etName = (EfectivaleEditText) n0.a.c(view, R.id.et_profile_name, "field 'etName'", EfectivaleEditText.class);
        myProfileFragment.etLastName = (EfectivaleEditText) n0.a.c(view, R.id.et_profile_last_name, "field 'etLastName'", EfectivaleEditText.class);
        myProfileFragment.etJob = (EfectivaleEditText) n0.a.c(view, R.id.et_profile_job, "field 'etJob'", EfectivaleEditText.class);
        myProfileFragment.etColony = (EfectivaleEditText) n0.a.c(view, R.id.et_profile_col, "field 'etColony'", EfectivaleEditText.class);
        myProfileFragment.etNumberEmploye = (EfectivaleEditText) n0.a.c(view, R.id.et_profile_number_employe, "field 'etNumberEmploye'", EfectivaleEditText.class);
        myProfileFragment.btnChangePass = (Button) n0.a.c(view, R.id.btn_change_pass, "field 'btnChangePass'", Button.class);
        myProfileFragment.etAdminName = (EfectivaleEditText) n0.a.c(view, R.id.et_admin_profile_name, "field 'etAdminName'", EfectivaleEditText.class);
        myProfileFragment.etAdminLastName = (EfectivaleEditText) n0.a.c(view, R.id.et_admin_profile_last_name, "field 'etAdminLastName'", EfectivaleEditText.class);
        myProfileFragment.etAdminClient = (EfectivaleEditText) n0.a.c(view, R.id.et_admin_profile_client, "field 'etAdminClient'", EfectivaleEditText.class);
        myProfileFragment.etAdminConsginee = (EfectivaleEditText) n0.a.c(view, R.id.et_admin_profile_consignee, "field 'etAdminConsginee'", EfectivaleEditText.class);
        myProfileFragment.etAdminAddress = (EfectivaleEditText) n0.a.c(view, R.id.et_admin_profile_address, "field 'etAdminAddress'", EfectivaleEditText.class);
        myProfileFragment.llFinalUser = (LinearLayout) n0.a.c(view, R.id.ll_final_user, "field 'llFinalUser'", LinearLayout.class);
        myProfileFragment.llAdminUser = (LinearLayout) n0.a.c(view, R.id.ll_admin_user, "field 'llAdminUser'", LinearLayout.class);
        myProfileFragment.btnBillingInformation = (EfectivaleButton) n0.a.c(view, R.id.btn_billing_information, "field 'btnBillingInformation'", EfectivaleButton.class);
    }

    @CallSuper
    public void unbind() {
        MyProfileFragment myProfileFragment = this.target;
        if (myProfileFragment != null) {
            this.target = null;
            myProfileFragment.etName = null;
            myProfileFragment.etLastName = null;
            myProfileFragment.etJob = null;
            myProfileFragment.etColony = null;
            myProfileFragment.etNumberEmploye = null;
            myProfileFragment.btnChangePass = null;
            myProfileFragment.etAdminName = null;
            myProfileFragment.etAdminLastName = null;
            myProfileFragment.etAdminClient = null;
            myProfileFragment.etAdminConsginee = null;
            myProfileFragment.etAdminAddress = null;
            myProfileFragment.llFinalUser = null;
            myProfileFragment.llAdminUser = null;
            myProfileFragment.btnBillingInformation = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
