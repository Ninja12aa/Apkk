package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvApiResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface VerCvvView extends BaseViewMVP {
    void onSesionExpirada(String str);

    void onValidateNipError(String str);

    void onValidateNipSuccess(VerCvvResponse verCvvResponse);

    void onVerCvvError(String str);

    void onVerCvvSuccess(VerCvvApiResponse verCvvApiResponse);

    void onVerifyCodError(String str);

    void onVerifyCodSuccess(VerCvvResponse verCvvResponse);
}
