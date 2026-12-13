package p;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14881a;

    /* renamed from: b, reason: collision with root package name */
    public final l f14882b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14883c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14884d;

    /* renamed from: e, reason: collision with root package name */
    public View f14885e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14887g;

    /* renamed from: h, reason: collision with root package name */
    public w f14888h;

    /* renamed from: i, reason: collision with root package name */
    public t f14889i;

    /* renamed from: j, reason: collision with root package name */
    public u f14890j;

    /* renamed from: f, reason: collision with root package name */
    public int f14886f = 8388611;

    /* renamed from: k, reason: collision with root package name */
    public final u f14891k = new u(this);

    public v(int i9, Context context, View view, l lVar, boolean z8) {
        this.f14881a = context;
        this.f14882b = lVar;
        this.f14885e = view;
        this.f14883c = z8;
        this.f14884d = i9;
    }

    public final t a() {
        t c3;
        if (this.f14889i == null) {
            Context context = this.f14881a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                c3 = new f(context, this.f14885e, this.f14884d, this.f14883c);
            } else {
                View view = this.f14885e;
                Context context2 = this.f14881a;
                boolean z8 = this.f14883c;
                c3 = new C(this.f14884d, context2, view, this.f14882b, z8);
            }
            c3.l(this.f14882b);
            c3.r(this.f14891k);
            c3.n(this.f14885e);
            c3.j(this.f14888h);
            c3.o(this.f14887g);
            c3.p(this.f14886f);
            this.f14889i = c3;
        }
        return this.f14889i;
    }

    public final boolean b() {
        t tVar = this.f14889i;
        return tVar != null && tVar.b();
    }

    public void c() {
        this.f14889i = null;
        u uVar = this.f14890j;
        if (uVar != null) {
            uVar.onDismiss();
        }
    }

    public final void d(int i9, int i10, boolean z8, boolean z9) {
        t a2 = a();
        a2.s(z9);
        if (z8) {
            if ((Gravity.getAbsoluteGravity(this.f14886f, this.f14885e.getLayoutDirection()) & 7) == 5) {
                i9 -= this.f14885e.getWidth();
            }
            a2.q(i9);
            a2.t(i10);
            int i11 = (int) ((this.f14881a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a2.f14879a = new Rect(i9 - i11, i10 - i11, i9 + i11, i10 + i11);
        }
        a2.c();
    }
}
