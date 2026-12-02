package company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class EfectiMapsFragment_ViewBinding implements Unbinder {
    private EfectiMapsFragment target;

    @UiThread
    public EfectiMapsFragment_ViewBinding(EfectiMapsFragment efectiMapsFragment, View view) {
        this.target = efectiMapsFragment;
        efectiMapsFragment.llGoTo = (LinearLayout) n0.a.c(view, R.id.ll_go_to, "field 'llGoTo'", LinearLayout.class);
        efectiMapsFragment.tvType = (EfectivaleTextView) n0.a.c(view, R.id.tv_station_type, "field 'tvType'", EfectivaleTextView.class);
        efectiMapsFragment.tvName = (EfectivaleTextView) n0.a.c(view, R.id.tv_station_name, "field 'tvName'", EfectivaleTextView.class);
        efectiMapsFragment.tvAddress = (EfectivaleTextView) n0.a.c(view, R.id.tv_station_address, "field 'tvAddress'", EfectivaleTextView.class);
        efectiMapsFragment.tvDistance = (EfectivaleTextView) n0.a.c(view, R.id.tv_station_distance, "field 'tvDistance'", EfectivaleTextView.class);
        efectiMapsFragment.imGoTo = (ImageView) n0.a.c(view, R.id.img_station_go_to, "field 'imGoTo'", ImageView.class);
        efectiMapsFragment.llSearchArea = (LinearLayout) n0.a.c(view, R.id.ll_search_area, "field 'llSearchArea'", LinearLayout.class);
        efectiMapsFragment.btnSearchArea = (EfectivaleButton) n0.a.c(view, R.id.btn_search_area, "field 'btnSearchArea'", EfectivaleButton.class);
        efectiMapsFragment.llEfectitagArea = (LinearLayout) n0.a.c(view, R.id.ll_efectitag_area, "field 'llEfectitagArea'", LinearLayout.class);
        efectiMapsFragment.btnWithTag = (EfectivaleButton) n0.a.c(view, R.id.btn_with_tag, "field 'btnWithTag'", EfectivaleButton.class);
        efectiMapsFragment.btnWithBoth = (EfectivaleButton) n0.a.c(view, R.id.btn_both_tag, "field 'btnWithBoth'", EfectivaleButton.class);
    }

    @CallSuper
    public void unbind() {
        EfectiMapsFragment efectiMapsFragment = this.target;
        if (efectiMapsFragment != null) {
            this.target = null;
            efectiMapsFragment.llGoTo = null;
            efectiMapsFragment.tvType = null;
            efectiMapsFragment.tvName = null;
            efectiMapsFragment.tvAddress = null;
            efectiMapsFragment.tvDistance = null;
            efectiMapsFragment.imGoTo = null;
            efectiMapsFragment.llSearchArea = null;
            efectiMapsFragment.btnSearchArea = null;
            efectiMapsFragment.llEfectitagArea = null;
            efectiMapsFragment.btnWithTag = null;
            efectiMapsFragment.btnWithBoth = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
