package F6;

import E0.T;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f2014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f2015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f2016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f2017j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f2018k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f2019l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f2020m;

    /* JADX WARN: Type inference failed for: r0v1, types: [F6.b] */
    public f(@NonNull com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.f2017j = new a(this, 0);
        this.f2018k = new View.OnFocusChangeListener() { // from class: F6.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                f fVar = this.f2007a;
                fVar.t(fVar.u());
            }
        };
        this.f2012e = p340v6.i.c(aVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f2013f = p340v6.i.c(aVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f2014g = p340v6.i.d(aVar.getContext(), R.attr.motionEasingLinearInterpolator, p022b6.b.f16263a);
        this.f2015h = p340v6.i.d(aVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, p022b6.b.f16266d);
    }

    @Override // F6.q
    public final void a() {
        if (this.f2047b.f20411p != null) {
            return;
        }
        t(u());
    }

    @Override // F6.q
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // F6.q
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // F6.q
    public final View.OnFocusChangeListener e() {
        return this.f2018k;
    }

    @Override // F6.q
    public final View.OnClickListener f() {
        return this.f2017j;
    }

    @Override // F6.q
    public final View.OnFocusChangeListener g() {
        return this.f2018k;
    }

    @Override // F6.q
    public final void m(EditText editText) {
        this.f2016i = editText;
        this.f2046a.setEndIconVisible(u());
    }

    @Override // F6.q
    public final void p(boolean z10) {
        if (this.f2047b.f20411p == null) {
            return;
        }
        t(z10);
    }

    @Override // F6.q
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f2015h);
        valueAnimatorOfFloat.setDuration(this.f2013f);
        valueAnimatorOfFloat.addUpdateListener(new c(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f2014g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i10 = this.f2012e;
        valueAnimatorOfFloat2.setDuration(i10);
        valueAnimatorOfFloat2.addUpdateListener(new T(this, 1));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f2019l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f2019l.addListener(new d(this));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i10);
        valueAnimatorOfFloat3.addUpdateListener(new T(this, 1));
        this.f2020m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new e(this));
    }

    @Override // F6.q
    public final void s() {
        EditText editText = this.f2016i;
        if (editText != null) {
            editText.post(new C6.h(this, 3));
        }
    }

    public final void t(boolean z10) {
        boolean z11 = this.f2047b.d() == z10;
        if (z10 && !this.f2019l.isRunning()) {
            this.f2020m.cancel();
            this.f2019l.start();
            if (z11) {
                this.f2019l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f2019l.cancel();
        this.f2020m.start();
        if (z11) {
            this.f2020m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.f2016i;
        return editText != null && (editText.hasFocus() || this.f2049d.hasFocus()) && this.f2016i.getText().length() > 0;
    }
}
