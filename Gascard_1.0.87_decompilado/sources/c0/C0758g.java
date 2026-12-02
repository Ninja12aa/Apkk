package c0;

import O2.G6;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0758g {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f6342a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f6343b;

    /* renamed from: c, reason: collision with root package name */
    public final Q[] f6344c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6345d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6346e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6347f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6348g;

    /* renamed from: h, reason: collision with root package name */
    public final CharSequence f6349h;

    /* renamed from: i, reason: collision with root package name */
    public final PendingIntent f6350i;

    public C0758g(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, Q[] qArr, Q[] qArr2, boolean z3, boolean z4, boolean z6) {
        this.f6346e = true;
        this.f6343b = iconCompat;
        if (iconCompat != null) {
            int i6 = iconCompat.f5798a;
            if ((i6 == -1 ? G6.c(iconCompat.f5799b) : i6) == 2) {
                this.f6348g = iconCompat.f();
            }
        }
        this.f6349h = C0764m.b(charSequence);
        this.f6350i = pendingIntent;
        this.f6342a = bundle == null ? new Bundle() : bundle;
        this.f6344c = qArr;
        this.f6345d = z3;
        this.f6346e = z4;
        this.f6347f = z6;
    }

    public final IconCompat a() {
        int i6;
        if (this.f6343b == null && (i6 = this.f6348g) != 0) {
            this.f6343b = IconCompat.e(null, "", i6);
        }
        return this.f6343b;
    }
}
