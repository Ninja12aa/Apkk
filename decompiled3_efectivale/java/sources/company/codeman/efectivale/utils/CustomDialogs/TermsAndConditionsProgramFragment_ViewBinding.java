package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class TermsAndConditionsProgramFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private TermsAndConditionsProgramFragment f11389b;

    @UiThread
    public TermsAndConditionsProgramFragment_ViewBinding(TermsAndConditionsProgramFragment termsAndConditionsProgramFragment, View view) {
        this.f11389b = termsAndConditionsProgramFragment;
        termsAndConditionsProgramFragment.wbTerminosDespensaPlus = (WebView) a.c(view, R.id.webViewTerminos_DespensaPlus, "field 'wbTerminosDespensaPlus'", WebView.class);
    }
}
