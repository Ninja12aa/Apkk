package company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class EfectiMapsActivity_ViewBinding implements Unbinder {
    private EfectiMapsActivity target;

    @UiThread
    public EfectiMapsActivity_ViewBinding(EfectiMapsActivity efectiMapsActivity) {
        this(efectiMapsActivity, efectiMapsActivity.getWindow().getDecorView());
    }

    @CallSuper
    public void unbind() {
        EfectiMapsActivity efectiMapsActivity = this.target;
        if (efectiMapsActivity != null) {
            this.target = null;
            efectiMapsActivity.backArrow = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public EfectiMapsActivity_ViewBinding(EfectiMapsActivity efectiMapsActivity, View view) {
        this.target = efectiMapsActivity;
        efectiMapsActivity.backArrow = (ImageView) n0.a.c(view, R.id.back_arrow, "field 'backArrow'", ImageView.class);
    }
}
