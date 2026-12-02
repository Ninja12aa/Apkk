package company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AdministratorCardsBalanceActivity_ViewBinding implements Unbinder {
    private AdministratorCardsBalanceActivity target;

    @UiThread
    public AdministratorCardsBalanceActivity_ViewBinding(AdministratorCardsBalanceActivity administratorCardsBalanceActivity) {
        this(administratorCardsBalanceActivity, administratorCardsBalanceActivity.getWindow().getDecorView());
    }

    @CallSuper
    public void unbind() {
        AdministratorCardsBalanceActivity administratorCardsBalanceActivity = this.target;
        if (administratorCardsBalanceActivity != null) {
            this.target = null;
            administratorCardsBalanceActivity.ivBackArrow = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public AdministratorCardsBalanceActivity_ViewBinding(AdministratorCardsBalanceActivity administratorCardsBalanceActivity, View view) {
        this.target = administratorCardsBalanceActivity;
        administratorCardsBalanceActivity.ivBackArrow = (ImageView) n0.a.c(view, R.id.back_arrow, "field 'ivBackArrow'", ImageView.class);
    }
}
