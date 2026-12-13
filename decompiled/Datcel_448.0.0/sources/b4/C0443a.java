package b4;

import D2.e;
import android.content.Context;
import com.linn.datcel.R;
import r2.AbstractC1192f;

/* renamed from: b4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0443a {

    /* renamed from: f, reason: collision with root package name */
    public static final int f9417f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9418a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9419b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9420c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9421d;

    /* renamed from: e, reason: collision with root package name */
    public final float f9422e;

    public C0443a(Context context) {
        boolean y8 = e.y(context, R.attr.elevationOverlayEnabled, false);
        int f9 = AbstractC1192f.f(R.attr.elevationOverlayColor, 0, context);
        int f10 = AbstractC1192f.f(R.attr.elevationOverlayAccentColor, 0, context);
        int f11 = AbstractC1192f.f(R.attr.colorSurface, 0, context);
        float f12 = context.getResources().getDisplayMetrics().density;
        this.f9418a = y8;
        this.f9419b = f9;
        this.f9420c = f10;
        this.f9421d = f11;
        this.f9422e = f12;
    }
}
