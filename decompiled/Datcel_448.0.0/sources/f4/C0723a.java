package f4;

import E2.e;
import android.graphics.Typeface;
import androidx.lifecycle.G;
import c4.C0521b;

/* renamed from: f4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0723a extends e {

    /* renamed from: c, reason: collision with root package name */
    public final Typeface f11968c;

    /* renamed from: d, reason: collision with root package name */
    public final G f11969d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11970e;

    public C0723a(G g2, Typeface typeface) {
        this.f11968c = typeface;
        this.f11969d = g2;
    }

    @Override // E2.e
    public final void A(Typeface typeface, boolean z8) {
        if (this.f11970e) {
            return;
        }
        C0521b c0521b = (C0521b) this.f11969d.f9048b;
        if (c0521b.j(typeface)) {
            c0521b.h(false);
        }
    }

    @Override // E2.e
    public final void z(int i9) {
        if (this.f11970e) {
            return;
        }
        C0521b c0521b = (C0521b) this.f11969d.f9048b;
        if (c0521b.j(this.f11968c)) {
            c0521b.h(false);
        }
    }
}
