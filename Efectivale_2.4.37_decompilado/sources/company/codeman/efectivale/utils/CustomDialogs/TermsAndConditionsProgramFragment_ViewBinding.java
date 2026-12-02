package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class TermsAndConditionsProgramFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private TermsAndConditionsProgramFragment f11392b;

    @UiThread
    public TermsAndConditionsProgramFragment_ViewBinding(TermsAndConditionsProgramFragment termsAndConditionsProgramFragment, View view) {
        this.f11392b = termsAndConditionsProgramFragment;
        termsAndConditionsProgramFragment.wbTerminosDespensaPlus = (WebView) a.c(view, R.id.webViewTerminos_DespensaPlus, "field 'wbTerminosDespensaPlus'", WebView.class);
    }
}
