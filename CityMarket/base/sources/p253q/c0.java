package p253q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TintResources.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f34752b;

    public c0(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f34752b = new WeakReference<>(context);
    }

    @Override // p253q.U, android.content.res.Resources
    public final Drawable getDrawable(int i10) {
        Drawable drawableA = a(i10);
        Context context = this.f34752b.get();
        if (drawableA != null && context != null) {
            T.b().h(context, i10, drawableA);
        }
        return drawableA;
    }
}
