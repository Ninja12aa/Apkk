package company.codeman.efectivale.navigations.home.cardmanagement;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardManagementHeaderFragment_ViewBinding implements Unbinder {
    private CardManagementHeaderFragment target;

    @UiThread
    public CardManagementHeaderFragment_ViewBinding(CardManagementHeaderFragment cardManagementHeaderFragment, View view) {
        this.target = cardManagementHeaderFragment;
        cardManagementHeaderFragment.tvTitleManage = (EfectivaleTextView) n0.a.c(view, R.id.tv_manage, "field 'tvTitleManage'", EfectivaleTextView.class);
        cardManagementHeaderFragment.tvUserName = (EfectivaleTextView) n0.a.c(view, R.id.tv_user_name, "field 'tvUserName'", EfectivaleTextView.class);
        cardManagementHeaderFragment.lblCardNumber = (EfectivaleTextView) n0.a.c(view, R.id.lbl_card_number, "field 'lblCardNumber'", EfectivaleTextView.class);
        cardManagementHeaderFragment.tvCardBlocked = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_blocked, "field 'tvCardBlocked'", EfectivaleTextView.class);
        cardManagementHeaderFragment.imgCard = (ImageView) n0.a.c(view, R.id.img_card, "field 'imgCard'", ImageView.class);
        cardManagementHeaderFragment.brillo = n0.a.b(view, R.id.brillo, "field 'brillo'");
    }

    @CallSuper
    public void unbind() {
        CardManagementHeaderFragment cardManagementHeaderFragment = this.target;
        if (cardManagementHeaderFragment != null) {
            this.target = null;
            cardManagementHeaderFragment.tvTitleManage = null;
            cardManagementHeaderFragment.tvUserName = null;
            cardManagementHeaderFragment.lblCardNumber = null;
            cardManagementHeaderFragment.tvCardBlocked = null;
            cardManagementHeaderFragment.imgCard = null;
            cardManagementHeaderFragment.brillo = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
