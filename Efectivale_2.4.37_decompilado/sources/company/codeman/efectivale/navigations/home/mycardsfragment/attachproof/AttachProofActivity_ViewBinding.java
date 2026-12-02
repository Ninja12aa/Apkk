package company.codeman.efectivale.navigations.home.mycardsfragment.attachproof;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AttachProofActivity_ViewBinding implements Unbinder {
    private AttachProofActivity target;

    @UiThread
    public AttachProofActivity_ViewBinding(AttachProofActivity attachProofActivity) {
        this(attachProofActivity, attachProofActivity.getWindow().getDecorView());
    }

    @CallSuper
    public void unbind() {
        AttachProofActivity attachProofActivity = this.target;
        if (attachProofActivity != null) {
            this.target = null;
            attachProofActivity.ivReturnView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public AttachProofActivity_ViewBinding(AttachProofActivity attachProofActivity, View view) {
        this.target = attachProofActivity;
        attachProofActivity.ivReturnView = (ImageView) a.c(view, R.id.back_arrow, "field 'ivReturnView'", ImageView.class);
    }
}
