package company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseModelEmpty;
import company.codeman.efectivale.base.BasePresenterEmpty;
import company.codeman.efectivale.base.BaseViewEmpty;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AdministratorCardsBalanceActivity extends BaseActivityMVP<BaseModelEmpty, BaseViewEmpty, BasePresenterEmpty> {

    @BindView
    ImageView ivBackArrow;
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AdministratorCardsBalanceActivity.this.lambda$new$0(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        onBackPressed();
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        AdministratorCardsBalanceFragment administratorCardsBalanceFragment = new AdministratorCardsBalanceFragment();
        administratorCardsBalanceFragment.setArguments(getIntent().getExtras());
        return administratorCardsBalanceFragment;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_base_back_container_toolbar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseActivityMVP
    public void initActivity(Bundle bundle) {
        super.initActivity(bundle);
        this.ivBackArrow.setOnClickListener(this.onClickListener);
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    @NonNull
    public BaseModelEmpty createPresentationModel() {
        return new BaseModelEmpty();
    }
}
