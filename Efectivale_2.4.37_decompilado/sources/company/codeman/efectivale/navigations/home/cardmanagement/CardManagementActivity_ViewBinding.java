package company.codeman.efectivale.navigations.home.cardmanagement;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardManagementActivity_ViewBinding implements Unbinder {
    private CardManagementActivity target;

    @UiThread
    public CardManagementActivity_ViewBinding(CardManagementActivity cardManagementActivity) {
        this(cardManagementActivity, cardManagementActivity.getWindow().getDecorView());
    }

    @CallSuper
    public void unbind() {
        CardManagementActivity cardManagementActivity = this.target;
        if (cardManagementActivity != null) {
            this.target = null;
            cardManagementActivity.ivReturnView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public CardManagementActivity_ViewBinding(CardManagementActivity cardManagementActivity, View view) {
        this.target = cardManagementActivity;
        cardManagementActivity.ivReturnView = (ImageView) n0.a.c(view, R.id.back_arrow, "field 'ivReturnView'", ImageView.class);
    }
}
