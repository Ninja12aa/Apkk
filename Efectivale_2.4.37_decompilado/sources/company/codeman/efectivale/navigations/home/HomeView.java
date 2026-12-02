package company.codeman.efectivale.navigations.home;

import company.codeman.efectivale.base.BaseResponse;
import io.appflate.droidmvp.DroidMVPView;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface HomeView extends DroidMVPView {
    void hideLoading();

    void onErrorSignout(String str);

    void onInitSpinner(List<String> list);

    void onSuccessSignout(BaseResponse baseResponse);

    void showLoading(boolean z6);
}
