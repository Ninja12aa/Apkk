package company.codeman.efectivale.navigations.home;

import company.codeman.efectivale.base.BaseResponse;
import io.appflate.droidmvp.DroidMVPView;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface HomeView extends DroidMVPView {
    void hideLoading();

    void onErrorSignout(String str);

    void onInitSpinner(List<String> list);

    void onSuccessSignout(BaseResponse baseResponse);

    void showLoading(boolean z6);
}
