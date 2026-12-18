package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class o0 extends h0 {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f1587b;

    public o0(Context context, Resources resources) {
        super(resources);
        this.f1587b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i6) {
        Drawable a7 = a(i6);
        Context context = (Context) this.f1587b.get();
        if (a7 != null && context != null) {
            ResourceManagerInternal.h().x(context, i6, a7);
        }
        return a7;
    }
}
