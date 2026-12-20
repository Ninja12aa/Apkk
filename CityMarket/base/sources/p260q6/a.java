package p260q6;

import android.content.Context;
import android.graphics.Color;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.medallia.digital.mobilesdk.C2606t1;
import p371x6.b;

/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f35199f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f35204e;

    public a(@NonNull Context context) {
        this(b.b(context, R.attr.elevationOverlayEnabled, false), p212n6.a.b(context, R.attr.elevationOverlayColor, 0), p212n6.a.b(context, R.attr.elevationOverlayAccentColor, 0), p212n6.a.b(context, R.attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    public a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f35200a = z10;
        this.f35201b = i10;
        this.f35202c = i11;
        this.f35203d = i12;
        this.f35204e = f10;
    }

    public final int a(int i10, float f10) {
        int i11;
        float f11 = this.f35204e;
        float fMin = (f11 <= 0.0f || f10 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i10);
        int iD = p212n6.a.d(p318u0.a.d(i10, C2606t1.f25309c), this.f35201b, fMin);
        if (fMin > 0.0f && (i11 = this.f35202c) != 0) {
            iD = p318u0.a.b(p318u0.a.d(i11, f35199f), iD);
        }
        return p318u0.a.d(iD, iAlpha);
    }
}
