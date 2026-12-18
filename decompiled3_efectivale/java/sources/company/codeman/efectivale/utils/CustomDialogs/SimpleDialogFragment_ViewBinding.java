package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class SimpleDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private SimpleDialogFragment f11381b;

    @UiThread
    public SimpleDialogFragment_ViewBinding(SimpleDialogFragment simpleDialogFragment, View view) {
        this.f11381b = simpleDialogFragment;
        simpleDialogFragment.tvText = (EfectivaleTextView) a.c(view, R.id.tv_text_simple, "field 'tvText'", EfectivaleTextView.class);
        simpleDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept_simple, "field 'btnAccept'", EfectivaleButton.class);
    }
}
