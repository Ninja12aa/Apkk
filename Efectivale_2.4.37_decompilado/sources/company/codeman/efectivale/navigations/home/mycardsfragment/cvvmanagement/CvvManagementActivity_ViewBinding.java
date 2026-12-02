package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CvvManagementActivity_ViewBinding implements Unbinder {
    private CvvManagementActivity target;

    @UiThread
    public CvvManagementActivity_ViewBinding(CvvManagementActivity cvvManagementActivity) {
        this(cvvManagementActivity, cvvManagementActivity.getWindow().getDecorView());
    }

    @CallSuper
    public void unbind() {
        CvvManagementActivity cvvManagementActivity = this.target;
        if (cvvManagementActivity != null) {
            this.target = null;
            cvvManagementActivity.ivReturnView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public CvvManagementActivity_ViewBinding(CvvManagementActivity cvvManagementActivity, View view) {
        this.target = cvvManagementActivity;
        cvvManagementActivity.ivReturnView = (ImageView) n0.a.c(view, R.id.back_arrow, "field 'ivReturnView'", ImageView.class);
    }
}
