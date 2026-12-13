package q;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final class b1 implements InterfaceC1117i0 {

    /* renamed from: a, reason: collision with root package name */
    public Toolbar f15245a;

    /* renamed from: b, reason: collision with root package name */
    public int f15246b;

    /* renamed from: c, reason: collision with root package name */
    public View f15247c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f15248d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f15249e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f15250f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15251g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f15252h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f15253i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f15254j;

    /* renamed from: k, reason: collision with root package name */
    public Window.Callback f15255k;
    public boolean l;
    public C1120k m;

    /* renamed from: n, reason: collision with root package name */
    public int f15256n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f15257o;

    public final void a(int i9) {
        View view;
        int i10 = this.f15246b ^ i9;
        this.f15246b = i9;
        if (i10 != 0) {
            if ((i10 & 4) != 0) {
                if ((i9 & 4) != 0) {
                    b();
                }
                int i11 = this.f15246b & 4;
                Toolbar toolbar = this.f15245a;
                if (i11 != 0) {
                    Drawable drawable = this.f15250f;
                    if (drawable == null) {
                        drawable = this.f15257o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i10 & 3) != 0) {
                c();
            }
            int i12 = i10 & 8;
            Toolbar toolbar2 = this.f15245a;
            if (i12 != 0) {
                if ((i9 & 8) != 0) {
                    toolbar2.setTitle(this.f15252h);
                    toolbar2.setSubtitle(this.f15253i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i10 & 16) == 0 || (view = this.f15247c) == null) {
                return;
            }
            if ((i9 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f15246b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.f15254j);
            Toolbar toolbar = this.f15245a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.f15256n);
            } else {
                toolbar.setNavigationContentDescription(this.f15254j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i9 = this.f15246b;
        if ((i9 & 2) == 0) {
            drawable = null;
        } else if ((i9 & 1) != 0) {
            drawable = this.f15249e;
            if (drawable == null) {
                drawable = this.f15248d;
            }
        } else {
            drawable = this.f15248d;
        }
        this.f15245a.setLogo(drawable);
    }
}
