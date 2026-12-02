package company.codeman.efectivale.navigations.access;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AccessActivity_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private AccessActivity f11195b;

    @UiThread
    public AccessActivity_ViewBinding(AccessActivity accessActivity, View view) {
        this.f11195b = accessActivity;
        accessActivity.btnBackArrow = (ImageView) a.c(view, R.id.back_arrow, "field 'btnBackArrow'", ImageView.class);
    }
}
