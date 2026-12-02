package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SimpleDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private SimpleDialogFragment f11384b;

    @UiThread
    public SimpleDialogFragment_ViewBinding(SimpleDialogFragment simpleDialogFragment, View view) {
        this.f11384b = simpleDialogFragment;
        simpleDialogFragment.tvText = (EfectivaleTextView) a.c(view, R.id.tv_text_simple, "field 'tvText'", EfectivaleTextView.class);
        simpleDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept_simple, "field 'btnAccept'", EfectivaleButton.class);
    }
}
