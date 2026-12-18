package company.codeman.efectivale.navigations.home.mycardsfragment.promociones;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class AllPromotionsFragment_ViewBinding implements Unbinder {
    private AllPromotionsFragment target;

    @UiThread
    public AllPromotionsFragment_ViewBinding(AllPromotionsFragment allPromotionsFragment, View view) {
        this.target = allPromotionsFragment;
        allPromotionsFragment.rvAllPromotions = (RecyclerView) n0.a.c(view, R.id.rv_all_promotions, "field 'rvAllPromotions'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        AllPromotionsFragment allPromotionsFragment = this.target;
        if (allPromotionsFragment != null) {
            this.target = null;
            allPromotionsFragment.rvAllPromotions = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
