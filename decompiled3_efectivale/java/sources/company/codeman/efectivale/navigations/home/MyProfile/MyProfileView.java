package company.codeman.efectivale.navigations.home.MyProfile;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.BaseViewMVP;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface MyProfileView extends BaseViewMVP {
    void onErrorChangePassword(String str);

    void onSuccessChangePassword(BaseResponse baseResponse);
}
