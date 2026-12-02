package company.codeman.efectivale.navigations.home.mycardsfragment.promociones;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AllPromotionsActivity_ViewBinding implements Unbinder {
    private AllPromotionsActivity target;

    @UiThread
    public AllPromotionsActivity_ViewBinding(AllPromotionsActivity allPromotionsActivity) {
        this(allPromotionsActivity, allPromotionsActivity.getWindow().getDecorView());
    }

    @CallSuper
    public void unbind() {
        AllPromotionsActivity allPromotionsActivity = this.target;
        if (allPromotionsActivity != null) {
            this.target = null;
            allPromotionsActivity.ivReturnView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public AllPromotionsActivity_ViewBinding(AllPromotionsActivity allPromotionsActivity, View view) {
        this.target = allPromotionsActivity;
        allPromotionsActivity.ivReturnView = (ImageView) n0.a.c(view, R.id.back_arrow, "field 'ivReturnView'", ImageView.class);
    }
}
