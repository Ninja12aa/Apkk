package K0;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class a extends B0.h {

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f4026e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f4027f;

    public a(c cVar) {
        this.f4027f = cVar;
    }

    @Override // B0.h
    public final void A() {
        this.f4026e = null;
        this.f240b = 0;
        this.f258c = 0L;
        this.f259d = false;
    }

    @Override // B0.h
    public final void B() {
        this.f4027f.m(this);
    }
}
