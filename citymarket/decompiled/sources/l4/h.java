package l4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.genexus.android.layout.s;
import i2.q;
import k3.w;
import n5.t;
import p3.j;
import u3.g0;

/* loaded from: classes.dex */
public abstract class h {
    public static void d(ViewGroup viewGroup, w wVar, c cVar, j jVar) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        p3.f D1 = jVar == null ? p3.f.f32563e : jVar.D1();
        if (D1 != null && (layoutParams = viewGroup.getLayoutParams()) != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) n5.d.a(ViewGroup.MarginLayoutParams.class, layoutParams)) != null) {
            marginLayoutParams.setMargins(D1.f32564a, D1.f32565b, D1.f32566c, D1.f32567d);
            if (wVar != null) {
                if (layoutParams.width > 0) {
                    layoutParams.width = wVar.g1(jVar);
                }
                if (!wVar.w1() && layoutParams.height > 0) {
                    layoutParams.height = wVar.f1(jVar);
                }
            }
            ViewGroup viewGroup2 = (ViewGroup) n5.d.a(ViewGroup.class, viewGroup.getParent());
            if (viewGroup2 != null) {
                viewGroup2.updateViewLayout(viewGroup, layoutParams);
                viewGroup2.requestLayout();
                viewGroup2.invalidate();
            }
        }
        if (jVar == null) {
            return;
        }
        t.R(viewGroup, jVar);
        if ((viewGroup.getChildAt(1) == cVar) != (p3.h.f(jVar) == 1)) {
            View childAt = viewGroup.getChildAt(0);
            viewGroup.removeView(childAt);
            viewGroup.addView(childAt);
        }
        t.J(viewGroup, jVar, n5.a.f31544d);
        t.K(cVar, p3.h.c(jVar));
        Integer a10 = p3.h.a(jVar);
        if (a10 == null) {
            a10 = t.r(viewGroup.getContext(), q.f29046c);
        }
        if (a10 != null) {
            cVar.setSelectedIndicatorColors(a10.intValue());
        }
        t.L(cVar, p3.h.d(jVar));
        cVar.setDividerColors(0);
    }

    public static j e(TextView textView, j jVar, j jVar2, j jVar3) {
        j j10 = j(textView.isSelected(), jVar, jVar2);
        if (j10 == null || j10 == jVar3) {
            return jVar3;
        }
        t.J(textView, j10, n5.a.f31544d);
        t.N(textView, j10);
        if (!j10.l1()) {
            textView.setAllCaps(false);
        }
        return j10;
    }

    public static j f(b bVar, j jVar, j jVar2, j jVar3) {
        j j10 = j(bVar.isSelected(), jVar, jVar2);
        if (j10 == null || j10 == jVar3) {
            return jVar3;
        }
        t.J(bVar, j10, n5.a.f31544d);
        t.N(bVar.c(), j10);
        if (!j10.l1()) {
            bVar.c().setAllCaps(false);
        }
        return j10;
    }

    public static void g(TextView textView, j jVar, j jVar2) {
        textView.setTag(s.f7721b, e(textView, jVar, jVar2, null));
    }

    public static void h(LinearLayout linearLayout, int i10, boolean z10) {
        linearLayout.getLayoutParams().height = i10;
        int f10 = g0.f34458c.f(2);
        if (z10) {
            linearLayout.setPadding(f10, 0, f10, 0);
        } else {
            linearLayout.setPadding(linearLayout.getPaddingLeft(), 0, linearLayout.getPaddingRight(), 0);
        }
    }

    private static Drawable i(Context context, Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Bitmap c10 = n5.c.c(drawable);
        int f10 = g0.f34458c.f(24);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), n5.c.d(context.getResources(), c10, f10, f10, f3.f.FIT));
        bitmapDrawable.setGravity(17);
        return bitmapDrawable;
    }

    private static j j(boolean z10, j jVar, j jVar2) {
        if (jVar == null || jVar2 == null) {
            if (jVar != null) {
                return jVar;
            }
            if (jVar2 == null) {
                return null;
            }
        } else if (!z10) {
            return jVar;
        }
        return jVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Context context, final TextView textView, final Drawable drawable, final int i10, final Drawable drawable2) {
        new Handler(context.getMainLooper()).post(new Runnable() { // from class: l4.g
            @Override // java.lang.Runnable
            public final void run() {
                h.n(textView, drawable, drawable2, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(final Context context, String str, final TextView textView, final int i10, final Drawable drawable) {
        g0.f34462g.d(context, str, false, new a4.h() { // from class: l4.f
            @Override // y3.q1
            public final void a(Object obj) {
                h.l(context, textView, drawable, i10, (Drawable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(TextView textView, Drawable drawable, Drawable drawable2, int i10) {
        Drawable c10 = n5.e.c(drawable, drawable2);
        if (c10 != null) {
            textView.setCompoundDrawablePadding(g0.f34458c.f(4));
            n5.e.d(textView, c10, i10);
        }
    }

    public static void o(final TextView textView, String str, final String str2, final int i10) {
        final Context context = textView.getContext();
        Drawable i11 = i(context, g0.f34462g.o(context, str));
        Drawable i12 = i(context, g0.f34462g.o(context, str2));
        if (i11 == null && i12 == null) {
            g0.f34462g.d(context, str, false, new a4.h() { // from class: l4.e
                @Override // y3.q1
                public final void a(Object obj) {
                    h.m(context, str2, textView, i10, (Drawable) obj);
                }
            });
        } else {
            n(textView, i11, i12, i10);
        }
    }
}
