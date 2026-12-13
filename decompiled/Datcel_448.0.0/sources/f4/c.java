package f4;

import E2.e;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f11973c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPaint f11974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f11975e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f11976f;

    public c(d dVar, Context context, TextPaint textPaint, e eVar) {
        this.f11976f = dVar;
        this.f11973c = context;
        this.f11974d = textPaint;
        this.f11975e = eVar;
    }

    @Override // E2.e
    public final void A(Typeface typeface, boolean z8) {
        this.f11976f.g(this.f11973c, this.f11974d, typeface);
        this.f11975e.A(typeface, z8);
    }

    @Override // E2.e
    public final void z(int i9) {
        this.f11975e.z(i9);
    }
}
