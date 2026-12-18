package y0;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.transition.Transition;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class e extends g implements Transition.ViewAdapter {

    /* renamed from: k, reason: collision with root package name */
    private Animatable f15511k;

    public e(ImageView imageView) {
        super(imageView);
    }

    private void o(Object obj) {
        if (obj instanceof Animatable) {
            Animatable animatable = (Animatable) obj;
            this.f15511k = animatable;
            animatable.start();
            return;
        }
        this.f15511k = null;
    }

    private void r(Object obj) {
        q(obj);
        o(obj);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void b() {
        Animatable animatable = this.f15511k;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public void c(Object obj, Transition transition) {
        if (transition != null && transition.a(obj, this)) {
            o(obj);
        } else {
            r(obj);
        }
    }

    @Override // y0.a, com.bumptech.glide.request.target.Target
    public void e(Drawable drawable) {
        super.e(drawable);
        r(null);
        p(drawable);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void f() {
        Animatable animatable = this.f15511k;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // y0.g, y0.a, com.bumptech.glide.request.target.Target
    public void g(Drawable drawable) {
        super.g(drawable);
        r(null);
        p(drawable);
    }

    @Override // y0.g, y0.a, com.bumptech.glide.request.target.Target
    public void i(Drawable drawable) {
        super.i(drawable);
        Animatable animatable = this.f15511k;
        if (animatable != null) {
            animatable.stop();
        }
        r(null);
        p(drawable);
    }

    public void p(Drawable drawable) {
        ((ImageView) this.f15514b).setImageDrawable(drawable);
    }

    protected abstract void q(Object obj);
}
