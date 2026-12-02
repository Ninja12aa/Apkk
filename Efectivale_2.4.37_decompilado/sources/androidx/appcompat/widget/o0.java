package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
