package m;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11672a;

    /* renamed from: b, reason: collision with root package name */
    public final h f11673b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11674c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11675d;

    /* renamed from: e, reason: collision with root package name */
    public View f11676e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11678g;

    /* renamed from: h, reason: collision with root package name */
    public m f11679h;

    /* renamed from: i, reason: collision with root package name */
    public j f11680i;
    public PopupWindow.OnDismissListener j;

    /* renamed from: f, reason: collision with root package name */
    public int f11677f = 8388611;

    /* renamed from: k, reason: collision with root package name */
    public final k f11681k = new k(this);

    public l(Context context, h hVar, View view, boolean z3, int i6, int i7) {
        this.f11672a = context;
        this.f11673b = hVar;
        this.f11676e = view;
        this.f11674c = z3;
        this.f11675d = i6;
    }

    public final j a() {
        j qVar;
        if (this.f11680i == null) {
            Context context = this.f11672a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                qVar = new e(context, this.f11676e, this.f11675d, this.f11674c);
            } else {
                qVar = new q(this.f11672a, this.f11673b, this.f11676e, this.f11675d, this.f11674c);
            }
            qVar.l(this.f11673b);
            qVar.r(this.f11681k);
            qVar.n(this.f11676e);
            qVar.j(this.f11679h);
            qVar.o(this.f11678g);
            qVar.p(this.f11677f);
            this.f11680i = qVar;
        }
        return this.f11680i;
    }

    public final boolean b() {
        j jVar = this.f11680i;
        if (jVar != null && jVar.i()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.f11680i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i6, int i7, boolean z3, boolean z4) {
        j a6 = a();
        a6.s(z4);
        if (z3) {
            if ((Gravity.getAbsoluteGravity(this.f11677f, this.f11676e.getLayoutDirection()) & 7) == 5) {
                i6 -= this.f11676e.getWidth();
            }
            a6.q(i6);
            a6.t(i7);
            int i8 = (int) ((this.f11672a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a6.f11670H = new Rect(i6 - i8, i7 - i8, i6 + i8, i7 + i8);
        }
        a6.a();
    }
}
