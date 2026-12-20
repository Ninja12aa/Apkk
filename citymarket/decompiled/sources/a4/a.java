package a4;

import android.graphics.drawable.Drawable;
import g4.k;
import u3.g0;

/* loaded from: classes.dex */
public class a extends g {

    /* renamed from: a, reason: collision with root package name */
    private final i f483a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f484b;

    public a(i iVar, boolean z10) {
        this.f483a = iVar;
        this.f484b = z10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y3.k0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(Drawable drawable) {
        if (this.f483a.d()) {
            k a10 = this.f483a.a();
            y4.c.h(a10);
            if (a10 == null) {
                return;
            }
            if (drawable == null) {
                y4.c.f(a10, g0.f34471p.d(a10.getContext(), "imageStub"), false);
                return;
            }
            if (this.f484b) {
                a10.setLayerType(1, null);
            }
            a10.setImageDrawable(drawable);
        }
    }
}
