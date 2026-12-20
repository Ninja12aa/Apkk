package F6;

import E0.L;
import E0.V;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p253q.D;

/* JADX INFO: compiled from: IndicatorViewController.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f2050A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Typeface f2051B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f2055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f2056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f2057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f2058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f2059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f2060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f2062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f2063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f2064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f2067p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2068q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public D f2069r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f2070s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2071t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2072u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f2073v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f2074w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2075x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public D f2076y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2077z;

    /* JADX INFO: compiled from: IndicatorViewController.java */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f2079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f2081d;

        public a(int i10, TextView textView, int i11, TextView textView2) {
            this.f2078a = i10;
            this.f2079b = textView;
            this.f2080c = i11;
            this.f2081d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            D d10;
            int i10 = this.f2078a;
            s sVar = s.this;
            sVar.f2065n = i10;
            sVar.f2063l = null;
            TextView textView = this.f2079b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f2080c == 1 && (d10 = sVar.f2069r) != null) {
                    d10.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f2081d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            TextView textView = this.f2081d;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
            }
        }
    }

    public s(@NonNull TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f2058g = context;
        this.f2059h = textInputLayout;
        this.f2064m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f2052a = p340v6.i.c(context, R.attr.motionDurationShort4, 217);
        this.f2053b = p340v6.i.c(context, R.attr.motionDurationMedium4, 167);
        this.f2054c = p340v6.i.c(context, R.attr.motionDurationShort4, 167);
        this.f2055d = p340v6.i.d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, p022b6.b.f16266d);
        LinearInterpolator linearInterpolator = p022b6.b.f16263a;
        this.f2056e = p340v6.i.d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f2057f = p340v6.i.d(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(D d10, int i10) {
        if (this.f2060i == null && this.f2062k == null) {
            Context context = this.f2058g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f2060i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f2060i;
            TextInputLayout textInputLayout = this.f2059h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f2062k = new FrameLayout(context);
            this.f2060i.addView(this.f2062k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i10 == 0 || i10 == 1) {
            this.f2062k.setVisibility(0);
            this.f2062k.addView(d10);
        } else {
            this.f2060i.addView(d10, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f2060i.setVisibility(0);
        this.f2061j++;
    }

    public final void b() {
        if (this.f2060i != null) {
            TextInputLayout textInputLayout = this.f2059h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f2058g;
                boolean zD = p371x6.c.d(context);
                LinearLayout linearLayout = this.f2060i;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                int paddingStart = editText.getPaddingStart();
                if (zD) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zD) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zD) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f2063l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(@NonNull ArrayList arrayList, boolean z10, D d10, int i10, int i11, int i12) {
        if (d10 == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            boolean z11 = i12 == i10;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(d10, (Property<D, Float>) View.ALPHA, z11 ? 1.0f : 0.0f);
            int i13 = this.f2054c;
            objectAnimatorOfFloat.setDuration(z11 ? this.f2053b : i13);
            objectAnimatorOfFloat.setInterpolator(z11 ? this.f2056e : this.f2057f);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorOfFloat.setStartDelay(i13);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(d10, (Property<D, Float>) View.TRANSLATION_Y, -this.f2064m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f2052a);
            objectAnimatorOfFloat2.setInterpolator(this.f2055d);
            objectAnimatorOfFloat2.setStartDelay(i13);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i10) {
        if (i10 == 1) {
            return this.f2069r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f2076y;
    }

    public final void f() {
        this.f2067p = null;
        c();
        if (this.f2065n == 1) {
            if (!this.f2075x || TextUtils.isEmpty(this.f2074w)) {
                this.f2066o = 0;
            } else {
                this.f2066o = 2;
            }
        }
        i(this.f2065n, this.f2066o, h(this.f2069r, ""));
    }

    public final void g(D d10, int i10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f2060i;
        if (linearLayout == null) {
            return;
        }
        if ((i10 == 0 || i10 == 1) && (frameLayout = this.f2062k) != null) {
            frameLayout.removeView(d10);
        } else {
            linearLayout.removeView(d10);
        }
        int i11 = this.f2061j - 1;
        this.f2061j = i11;
        LinearLayout linearLayout2 = this.f2060i;
        if (i11 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(D d10, @NonNull CharSequence charSequence) {
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        TextInputLayout textInputLayout = this.f2059h;
        return textInputLayout.isLaidOut() && textInputLayout.isEnabled() && !(this.f2066o == this.f2065n && d10 != null && TextUtils.equals(d10.getText(), charSequence));
    }

    public final void i(int i10, int i11, boolean z10) {
        TextView textViewE;
        TextView textViewE2;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f2063l = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f2075x, this.f2076y, 2, i10, i11);
            d(arrayList, this.f2068q, this.f2069r, 1, i10, i11);
            p022b6.c.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i11, e(i10), i10, e(i11)));
            animatorSet.start();
        } else if (i10 != i11) {
            if (i11 != 0 && (textViewE2 = e(i11)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i10 != 0 && (textViewE = e(i10)) != null) {
                textViewE.setVisibility(4);
                if (i10 == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            this.f2065n = i11;
        }
        TextInputLayout textInputLayout = this.f2059h;
        textInputLayout.r();
        textInputLayout.u(z10, false);
        textInputLayout.x();
    }
}
