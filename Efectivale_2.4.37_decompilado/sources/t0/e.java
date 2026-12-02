package t0;

import a1.j;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e implements Resource, Initializable {

    /* renamed from: b, reason: collision with root package name */
    protected final Drawable f14649b;

    public e(Drawable drawable) {
        this.f14649b = (Drawable) j.e(drawable);
    }

    public void a() {
        Drawable drawable = this.f14649b;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof com.bumptech.glide.load.resource.gif.c) {
            ((com.bumptech.glide.load.resource.gif.c) drawable).e().prepareToDraw();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f14649b.getConstantState();
        if (constantState == null) {
            return this.f14649b;
        }
        return constantState.newDrawable();
    }
}
