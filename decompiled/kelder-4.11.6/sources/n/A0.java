package n;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final class A0 implements H {

    /* renamed from: a, reason: collision with root package name */
    public Toolbar f11009a;

    /* renamed from: b, reason: collision with root package name */
    public int f11010b;

    /* renamed from: c, reason: collision with root package name */
    public View f11011c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f11012d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f11013e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f11014f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11015g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f11016h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f11017i;
    public CharSequence j;

    /* renamed from: k, reason: collision with root package name */
    public Window.Callback f11018k;

    /* renamed from: l, reason: collision with root package name */
    public int f11019l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f11020m;

    public final void a(int i5) {
        View view;
        int i6 = this.f11010b ^ i5;
        this.f11010b = i5;
        if (i6 != 0) {
            if ((i6 & 4) != 0) {
                if ((i5 & 4) != 0) {
                    b();
                }
                int i7 = this.f11010b & 4;
                Toolbar toolbar = this.f11009a;
                if (i7 != 0) {
                    Drawable drawable = this.f11014f;
                    if (drawable == null) {
                        drawable = this.f11020m;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i6 & 3) != 0) {
                c();
            }
            int i8 = i6 & 8;
            Toolbar toolbar2 = this.f11009a;
            if (i8 != 0) {
                if ((i5 & 8) != 0) {
                    toolbar2.setTitle(this.f11016h);
                    toolbar2.setSubtitle(this.f11017i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i6 & 16) == 0 || (view = this.f11011c) == null) {
                return;
            }
            if ((i5 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f11010b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.j);
            Toolbar toolbar = this.f11009a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.f11019l);
            } else {
                toolbar.setNavigationContentDescription(this.j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i5 = this.f11010b;
        if ((i5 & 2) == 0) {
            drawable = null;
        } else if ((i5 & 1) != 0) {
            drawable = this.f11013e;
            if (drawable == null) {
                drawable = this.f11012d;
            }
        } else {
            drawable = this.f11012d;
        }
        this.f11009a.setLogo(drawable);
    }
}
