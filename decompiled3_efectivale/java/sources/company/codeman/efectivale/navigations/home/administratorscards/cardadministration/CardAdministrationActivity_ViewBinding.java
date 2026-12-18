package company.codeman.efectivale.navigations.home.administratorscards.cardadministration;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class CardAdministrationActivity_ViewBinding implements Unbinder {
    private CardAdministrationActivity target;

    @UiThread
    public CardAdministrationActivity_ViewBinding(CardAdministrationActivity cardAdministrationActivity) {
        this(cardAdministrationActivity, cardAdministrationActivity.getWindow().getDecorView());
    }

    @CallSuper
    public void unbind() {
        CardAdministrationActivity cardAdministrationActivity = this.target;
        if (cardAdministrationActivity != null) {
            this.target = null;
            cardAdministrationActivity.ivBackArrow = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public CardAdministrationActivity_ViewBinding(CardAdministrationActivity cardAdministrationActivity, View view) {
        this.target = cardAdministrationActivity;
        cardAdministrationActivity.ivBackArrow = (ImageView) n0.a.c(view, R.id.back_arrow, "field 'ivBackArrow'", ImageView.class);
    }
}
