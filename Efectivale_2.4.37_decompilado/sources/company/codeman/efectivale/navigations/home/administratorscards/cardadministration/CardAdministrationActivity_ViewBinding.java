package company.codeman.efectivale.navigations.home.administratorscards.cardadministration;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
