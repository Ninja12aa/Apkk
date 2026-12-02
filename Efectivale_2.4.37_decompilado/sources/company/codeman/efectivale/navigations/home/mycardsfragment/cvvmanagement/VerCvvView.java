package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvApiResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
