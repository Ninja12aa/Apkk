package n;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D0 implements H {

    /* renamed from: a, reason: collision with root package name */
    public Toolbar f11809a;

    /* renamed from: b, reason: collision with root package name */
    public int f11810b;

    /* renamed from: c, reason: collision with root package name */
    public View f11811c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f11812d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f11813e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f11814f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11815g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f11816h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f11817i;
    public CharSequence j;

    /* renamed from: k, reason: collision with root package name */
    public Window.Callback f11818k;

    /* renamed from: l, reason: collision with root package name */
    public int f11819l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f11820m;

    public final void a(int i6) {
        View view;
        Toolbar toolbar = this.f11809a;
        int i7 = this.f11810b ^ i6;
        this.f11810b = i6;
        if (i7 != 0) {
            if ((i7 & 4) != 0) {
                if ((i6 & 4) != 0) {
                    b();
                }
                if ((this.f11810b & 4) != 0) {
                    Drawable drawable = this.f11814f;
                    if (drawable == null) {
                        drawable = this.f11820m;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i7 & 3) != 0) {
                c();
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 8) != 0) {
                    toolbar.setTitle(this.f11816h);
                    toolbar.setSubtitle(this.f11817i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i7 & 16) != 0 && (view = this.f11811c) != null) {
                if ((i6 & 16) != 0) {
                    toolbar.addView(view);
                } else {
                    toolbar.removeView(view);
                }
            }
        }
    }

    public final void b() {
        Toolbar toolbar = this.f11809a;
        if ((this.f11810b & 4) != 0) {
            if (TextUtils.isEmpty(this.j)) {
                toolbar.setNavigationContentDescription(this.f11819l);
            } else {
                toolbar.setNavigationContentDescription(this.j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i6 = this.f11810b;
        if ((i6 & 2) != 0) {
            if ((i6 & 1) != 0) {
                drawable = this.f11813e;
                if (drawable == null) {
                    drawable = this.f11812d;
                }
            } else {
                drawable = this.f11812d;
            }
        } else {
            drawable = null;
        }
        this.f11809a.setLogo(drawable);
    }
}
