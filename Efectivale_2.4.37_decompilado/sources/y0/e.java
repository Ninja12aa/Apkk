package y0;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.transition.Transition;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e extends g implements Transition.ViewAdapter {

    /* renamed from: k, reason: collision with root package name */
    private Animatable f15525k;

    public e(ImageView imageView) {
        super(imageView);
    }

    private void o(Object obj) {
        if (obj instanceof Animatable) {
            Animatable animatable = (Animatable) obj;
            this.f15525k = animatable;
            animatable.start();
            return;
        }
        this.f15525k = null;
    }

    private void r(Object obj) {
        q(obj);
        o(obj);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void b() {
        Animatable animatable = this.f15525k;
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
        Animatable animatable = this.f15525k;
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
        Animatable animatable = this.f15525k;
        if (animatable != null) {
            animatable.stop();
        }
        r(null);
        p(drawable);
    }

    public void p(Drawable drawable) {
        ((ImageView) this.f15528b).setImageDrawable(drawable);
    }

    protected abstract void q(Object obj);
}
