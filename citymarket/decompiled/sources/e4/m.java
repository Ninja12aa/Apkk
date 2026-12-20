package e4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import g3.q;
import java.util.List;
import k3.p;
import n5.t;
import u3.g0;

/* loaded from: classes.dex */
public class m extends e {

    /* renamed from: i, reason: collision with root package name */
    private MenuItem f27304i;

    /* renamed from: j, reason: collision with root package name */
    private final int f27305j;

    /* renamed from: k, reason: collision with root package name */
    private b f27306k;

    /* renamed from: l, reason: collision with root package name */
    private String f27307l;

    /* renamed from: m, reason: collision with root package name */
    private String f27308m;

    /* renamed from: n, reason: collision with root package name */
    private p3.j f27309n;

    /* renamed from: o, reason: collision with root package name */
    private n5.b f27310o;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m.this.f27310o.setVisible(false, false);
        }
    }

    public interface b {
        void a(m mVar);
    }

    public m(k3.f fVar, int i10, Context context) {
        super(fVar, context);
        this.f27310o = null;
        this.f27305j = i10;
    }

    private void j(p3.j jVar) {
        SpannableString l10;
        if (this.f27304i != null) {
            String caption = getCaption();
            if (jVar == null || (l10 = l(caption, jVar)) == null) {
                u(caption);
            } else {
                t(l10);
            }
        }
    }

    private SpannableString l(String str, p3.j jVar) {
        Integer t10 = t.t(jVar.c1());
        Integer t11 = t.t(jVar.V0());
        if (t10 == null && t11 == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString(str + " ");
        if (t10 != null) {
            spannableString.setSpan(new ForegroundColorSpan(t10.intValue()), 0, spannableString.length(), 0);
        }
        if (t11 != null) {
            p3.f H1 = jVar.H1();
            if (H1.f()) {
                spannableString.setSpan(new BackgroundColorSpan(t11.intValue()), 0, spannableString.length() - 1, 0);
            } else {
                spannableString.setSpan(new o(t11, t10, H1), 0, spannableString.length() - 1, 0);
            }
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(ValueAnimator valueAnimator) {
        this.f27310o.invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(ValueAnimator valueAnimator) {
        this.f27310o.invalidateSelf();
    }

    private void o(String str) {
        MenuItem menuItem = this.f27304i;
        if (menuItem != null) {
            menuItem.setContentDescription(str);
        }
    }

    private void t(SpannableString spannableString) {
        MenuItem menuItem = this.f27304i;
        if (menuItem != null) {
            menuItem.setTitle(spannableString);
        }
    }

    private void u(String str) {
        MenuItem menuItem = this.f27304i;
        if (menuItem != null) {
            menuItem.setTitle(str);
        }
    }

    @Override // com.genexus.android.core.controls.l, d3.d
    public void B(String str, q.b bVar) {
        if (!str.equalsIgnoreCase("BadgeText")) {
            super.B(str, bVar);
            return;
        }
        if (bVar == null) {
            this.f27307l = null;
            return;
        }
        String l10 = bVar.l();
        this.f27307l = l10;
        n5.b bVar2 = this.f27310o;
        if (bVar2 != null) {
            bVar2.c(l10);
        }
    }

    @Override // e4.e
    public /* bridge */ /* synthetic */ p a() {
        return super.a();
    }

    @Override // e4.e
    public /* bridge */ /* synthetic */ int b() {
        return super.b();
    }

    @Override // e4.e
    public /* bridge */ /* synthetic */ List c() {
        return super.c();
    }

    @Override // e4.e
    public /* bridge */ /* synthetic */ int e() {
        return super.e();
    }

    @Override // e4.e
    public /* bridge */ /* synthetic */ void f(int i10) {
        super.f(i10);
    }

    @Override // e4.e, com.genexus.android.core.controls.b1
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // e4.e, com.genexus.android.core.controls.l, com.genexus.android.core.controls.b1
    public /* bridge */ /* synthetic */ p3.j getThemeClass() {
        return super.getThemeClass();
    }

    public int k() {
        return this.f27305j;
    }

    public void p(Context context, MenuItem menuItem, Drawable drawable) {
        p3.j jVar;
        LayerDrawable layerDrawable;
        String str = this.f27307l;
        if (str == null || str.trim().length() <= 0) {
            String str2 = this.f27308m;
            if (str2 == null || str2.trim().length() <= 0 || (jVar = this.f27309n) == null || !jVar.t2()) {
                menuItem.setIcon(drawable);
                this.f27308m = this.f27307l;
            }
            n5.b bVar = new n5.b(context);
            this.f27310o = bVar;
            bVar.c(this.f27308m);
            this.f27310o.d(this.f27309n);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f27310o, "zoom", 1.0f, 0.0f);
            ofFloat.setDuration(this.f27309n.Q0().intValue());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e4.l
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    m.this.n(valueAnimator);
                }
            });
            ofFloat.addListener(new a());
            ofFloat.start();
            layerDrawable = new LayerDrawable(new Drawable[]{drawable, this.f27310o});
        } else {
            n5.b bVar2 = new n5.b(context);
            this.f27310o = bVar2;
            bVar2.c(this.f27307l);
            this.f27310o.d(this.f27309n);
            p3.j jVar2 = this.f27309n;
            if (jVar2 != null && jVar2.t2()) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f27310o, "zoom", 1.5f, 1.0f);
                ofFloat2.setDuration(this.f27309n.Q0().intValue());
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e4.k
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        m.this.m(valueAnimator);
                    }
                });
                ofFloat2.start();
            }
            layerDrawable = new LayerDrawable(new Drawable[]{drawable, this.f27310o});
        }
        menuItem.setIcon(layerDrawable);
        this.f27308m = this.f27307l;
    }

    public void q(MenuItem menuItem) {
        this.f27304i = menuItem;
        j(getThemeClass());
        if (Build.VERSION.SDK_INT >= 26) {
            o(getName());
        }
    }

    @Override // com.genexus.android.core.controls.l, d3.d
    public q.b r(String str) {
        return str.equalsIgnoreCase("BadgeText") ? q.b.G(this.f27307l) : super.r(str);
    }

    @Override // com.genexus.android.core.controls.l, com.genexus.android.core.controls.b1
    public void requestLayout() {
        super.requestLayout();
        b bVar = this.f27306k;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public void s(b bVar) {
        this.f27306k = bVar;
    }

    @Override // com.genexus.android.core.controls.l, com.genexus.android.core.controls.b1
    public void setCaption(String str) {
        super.setCaption(str);
        j(getThemeClass());
    }

    @Override // com.genexus.android.core.controls.l, com.genexus.android.core.controls.b1
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        MenuItem menuItem = this.f27304i;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    @Override // com.genexus.android.core.controls.l, com.genexus.android.core.controls.b1
    public void setThemeClass(p3.j jVar) {
        super.setThemeClass(jVar);
        if (jVar == null) {
            this.f27309n = null;
            return;
        }
        this.f27309n = g0.f34475t.i(jVar.getName() + "_Badge");
        j(jVar);
    }

    @Override // com.genexus.android.core.controls.l, com.genexus.android.core.controls.b1
    public void setVisible(boolean z10) {
        super.setVisible(z10);
        MenuItem menuItem = this.f27304i;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }
}
