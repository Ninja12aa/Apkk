package t0;

import a1.j;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class e implements Resource, Initializable {

    /* renamed from: b, reason: collision with root package name */
    protected final Drawable f14647b;

    public e(Drawable drawable) {
        this.f14647b = (Drawable) j.e(drawable);
    }

    public void a() {
        Drawable drawable = this.f14647b;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof com.bumptech.glide.load.resource.gif.c) {
            ((com.bumptech.glide.load.resource.gif.c) drawable).e().prepareToDraw();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f14647b.getConstantState();
        if (constantState == null) {
            return this.f14647b;
        }
        return constantState.newDrawable();
    }
}
