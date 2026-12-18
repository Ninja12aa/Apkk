package company.codeman.efectivale.navigations.home.webviewgeneral;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseModelEmpty;
import company.codeman.efectivale.base.BasePresenterEmpty;
import company.codeman.efectivale.base.BaseViewEmpty;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class WebViewGeneralActivity extends BaseActivityMVP<BaseModelEmpty, BaseViewEmpty, BasePresenterEmpty> {
    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        WebViewGeneralFragment webViewGeneralFragment = new WebViewGeneralFragment();
        webViewGeneralFragment.setArguments(getIntent().getExtras());
        return webViewGeneralFragment;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_home;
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
