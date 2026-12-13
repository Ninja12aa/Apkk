package I;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import org.apache.tika.utils.StringUtils;

/* renamed from: I.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0062k {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f2956a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f2957b;

    /* renamed from: c, reason: collision with root package name */
    public final W[] f2958c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2959d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2960e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f2961f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2962g;

    /* renamed from: h, reason: collision with root package name */
    public final CharSequence f2963h;

    /* renamed from: i, reason: collision with root package name */
    public final PendingIntent f2964i;

    public C0062k(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, W[] wArr, W[] wArr2, boolean z8, boolean z9, boolean z10) {
        this.f2960e = true;
        this.f2957b = iconCompat;
        if (iconCompat != null) {
            int i9 = iconCompat.f8820a;
            if ((i9 == -1 ? android.support.v4.media.session.b.t(iconCompat.f8821b) : i9) == 2) {
                this.f2962g = iconCompat.h();
            }
        }
        this.f2963h = C0068q.b(charSequence);
        this.f2964i = pendingIntent;
        this.f2956a = bundle == null ? new Bundle() : bundle;
        this.f2958c = wArr;
        this.f2959d = z8;
        this.f2960e = z9;
        this.f2961f = z10;
    }

    public final IconCompat a() {
        int i9;
        if (this.f2957b == null && (i9 = this.f2962g) != 0) {
            this.f2957b = IconCompat.g(null, StringUtils.EMPTY, i9);
        }
        return this.f2957b;
    }
}
