package l4;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class f extends i4.f {

    /* renamed from: q, reason: collision with root package name */
    public final RectF f14052q;

    public f(i4.k kVar, RectF rectF) {
        super(kVar);
        this.f14052q = rectF;
    }

    @Override // i4.f, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f14054K = this;
        gVar.invalidateSelf();
        return gVar;
    }

    public f(f fVar) {
        super(fVar);
        this.f14052q = fVar.f14052q;
    }
}
