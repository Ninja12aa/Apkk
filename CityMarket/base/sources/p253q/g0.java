package p253q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: VectorEnabledTintResources.java */
/* JADX INFO: loaded from: classes.dex */
public class g0 extends U {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f34771c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f34772b;

    public g0(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f34772b = new WeakReference<>(context);
    }

    @Override // p253q.U, android.content.res.Resources
    public final Drawable getDrawable(int i10) {
        Context context = this.f34772b.get();
        if (context == null) {
            return a(i10);
        }
        T tB = T.b();
        synchronized (tB) {
            Drawable drawableA = a(i10);
            if (drawableA == null) {
                return null;
            }
            return tB.g(context, i10, false, drawableA);
        }
    }
}
