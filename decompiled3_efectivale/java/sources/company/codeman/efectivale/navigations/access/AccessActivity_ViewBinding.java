package company.codeman.efectivale.navigations.access;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class AccessActivity_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private AccessActivity f11192b;

    @UiThread
    public AccessActivity_ViewBinding(AccessActivity accessActivity, View view) {
        this.f11192b = accessActivity;
        accessActivity.btnBackArrow = (ImageView) a.c(view, R.id.back_arrow, "field 'btnBackArrow'", ImageView.class);
    }
}
