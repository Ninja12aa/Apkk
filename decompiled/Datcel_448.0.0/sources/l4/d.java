package l4;

import J2.Q;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public final class d extends o {

    /* renamed from: e, reason: collision with root package name */
    public final int f14044e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14045f;

    /* renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f14046g;

    /* renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f14047h;

    /* renamed from: i, reason: collision with root package name */
    public EditText f14048i;

    /* renamed from: j, reason: collision with root package name */
    public final Q f14049j;

    /* renamed from: k, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0976a f14050k;
    public AnimatorSet l;
    public ValueAnimator m;

    public d(n nVar) {
        super(nVar);
        this.f14049j = new Q(this, 3);
        this.f14050k = new ViewOnFocusChangeListenerC0976a(this, 0);
        this.f14044e = p8.a.x(R.attr.motionDurationShort3, 100, nVar.getContext());
        this.f14045f = p8.a.x(R.attr.motionDurationShort3, 150, nVar.getContext());
        this.f14046g = p8.a.y(nVar.getContext(), R.attr.motionEasingLinearInterpolator, P3.a.f5305a);
        this.f14047h = p8.a.y(nVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, P3.a.f5308d);
    }

    @Override // l4.o
    public final void a() {
        if (this.f14098b.f14077C != null) {
            return;
        }
        t(u());
    }

    @Override // l4.o
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // l4.o
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // l4.o
    public final View.OnFocusChangeListener e() {
        return this.f14050k;
    }

    @Override // l4.o
    public final View.OnClickListener f() {
        return this.f14049j;
    }

    @Override // l4.o
    public final View.OnFocusChangeListener g() {
        return this.f14050k;
    }

    @Override // l4.o
    public final void m(EditText editText) {
        this.f14048i = editText;
        this.f14097a.setEndIconVisible(u());
    }

    @Override // l4.o
    public final void p(boolean z8) {
        if (this.f14098b.f14077C == null) {
            return;
        }
        t(z8);
    }

    @Override // l4.o
    public final void r() {
        final int i9 = 1;
        final int i10 = 0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.f14047h);
        ofFloat.setDuration(this.f14045f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l4.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f14041b;

            {
                this.f14041b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i9) {
                    case 0:
                        d dVar = this.f14041b;
                        dVar.getClass();
                        dVar.f14100d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f14041b;
                        dVar2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f14100d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f14046g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i11 = this.f14044e;
        ofFloat2.setDuration(i11);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l4.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f14041b;

            {
                this.f14041b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i10) {
                    case 0:
                        d dVar = this.f14041b;
                        dVar.getClass();
                        dVar.f14100d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f14041b;
                        dVar2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f14100d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.l.addListener(new c(this, i10));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(i11);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l4.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f14041b;

            {
                this.f14041b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i10) {
                    case 0:
                        d dVar = this.f14041b;
                        dVar.getClass();
                        dVar.f14100d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f14041b;
                        dVar2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f14100d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        this.m = ofFloat3;
        ofFloat3.addListener(new c(this, i9));
    }

    @Override // l4.o
    public final void s() {
        EditText editText = this.f14048i;
        if (editText != null) {
            editText.post(new com.google.android.material.timepicker.e(this, 10));
        }
    }

    public final void t(boolean z8) {
        boolean z9 = this.f14098b.d() == z8;
        if (z8 && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z9) {
                this.l.end();
                return;
            }
            return;
        }
        if (z8) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z9) {
            this.m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.f14048i;
        if (editText != null) {
            return (editText.hasFocus() || this.f14100d.hasFocus()) && this.f14048i.getText().length() > 0;
        }
        return false;
    }
}
