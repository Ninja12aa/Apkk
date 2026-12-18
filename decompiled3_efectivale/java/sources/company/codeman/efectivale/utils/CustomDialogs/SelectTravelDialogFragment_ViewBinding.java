package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class SelectTravelDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private SelectTravelDialogFragment f11379b;

    @UiThread
    public SelectTravelDialogFragment_ViewBinding(SelectTravelDialogFragment selectTravelDialogFragment, View view) {
        this.f11379b = selectTravelDialogFragment;
        selectTravelDialogFragment.ivWaze = (ImageView) a.c(view, R.id.iv_select_waze, "field 'ivWaze'", ImageView.class);
        selectTravelDialogFragment.ivGoogleMaps = (ImageView) a.c(view, R.id.iv_select_google_map, "field 'ivGoogleMaps'", ImageView.class);
        selectTravelDialogFragment.btnCancel = (EfectivaleButton) a.c(view, R.id.btn_cancel_select_travel, "field 'btnCancel'", EfectivaleButton.class);
        selectTravelDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept_select_travel, "field 'btnAccept'", EfectivaleButton.class);
    }
}
