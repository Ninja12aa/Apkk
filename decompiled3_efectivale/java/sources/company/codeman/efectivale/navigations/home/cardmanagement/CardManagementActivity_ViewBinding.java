package company.codeman.efectivale.navigations.home.cardmanagement;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
