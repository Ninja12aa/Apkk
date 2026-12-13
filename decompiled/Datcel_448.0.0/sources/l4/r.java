package l4;

import U.L;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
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
import com.google.android.material.textfield.TextInputLayout;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.apache.tika.utils.StringUtils;
import q.Z;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: A, reason: collision with root package name */
    public ColorStateList f14107A;

    /* renamed from: B, reason: collision with root package name */
    public Typeface f14108B;

    /* renamed from: a, reason: collision with root package name */
    public final int f14109a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14110b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14111c;

    /* renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f14112d;

    /* renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f14113e;

    /* renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f14114f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f14115g;

    /* renamed from: h, reason: collision with root package name */
    public final TextInputLayout f14116h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f14117i;

    /* renamed from: j, reason: collision with root package name */
    public int f14118j;

    /* renamed from: k, reason: collision with root package name */
    public FrameLayout f14119k;
    public AnimatorSet l;
    public final float m;

    /* renamed from: n, reason: collision with root package name */
    public int f14120n;

    /* renamed from: o, reason: collision with root package name */
    public int f14121o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f14122p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14123q;

    /* renamed from: r, reason: collision with root package name */
    public Z f14124r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f14125s;

    /* renamed from: t, reason: collision with root package name */
    public int f14126t;

    /* renamed from: u, reason: collision with root package name */
    public int f14127u;

    /* renamed from: v, reason: collision with root package name */
    public ColorStateList f14128v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f14129w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f14130x;

    /* renamed from: y, reason: collision with root package name */
    public Z f14131y;

    /* renamed from: z, reason: collision with root package name */
    public int f14132z;

    public r(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f14115g = context;
        this.f14116h = textInputLayout;
        this.m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f14109a = p8.a.x(R.attr.motionDurationShort4, 217, context);
        this.f14110b = p8.a.x(R.attr.motionDurationMedium4, 167, context);
        this.f14111c = p8.a.x(R.attr.motionDurationShort4, 167, context);
        this.f14112d = p8.a.y(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, P3.a.f5308d);
        LinearInterpolator linearInterpolator = P3.a.f5305a;
        this.f14113e = p8.a.y(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f14114f = p8.a.y(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(Z z8, int i9) {
        if (this.f14117i == null && this.f14119k == null) {
            Context context = this.f14115g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f14117i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f14117i;
            TextInputLayout textInputLayout = this.f14116h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f14119k = new FrameLayout(context);
            this.f14117i.addView(this.f14119k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i9 == 0 || i9 == 1) {
            this.f14119k.setVisibility(0);
            this.f14119k.addView(z8);
        } else {
            this.f14117i.addView(z8, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f14117i.setVisibility(0);
        this.f14118j++;
    }

    public final void b() {
        if (this.f14117i != null) {
            TextInputLayout textInputLayout = this.f14116h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f14115g;
                boolean O5 = D3.c.O(context);
                LinearLayout linearLayout = this.f14117i;
                WeakHashMap weakHashMap = L.f6624a;
                int paddingStart = editText.getPaddingStart();
                if (O5) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (O5) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (O5) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z8, Z z9, int i9, int i10, int i11) {
        if (z9 == null || !z8) {
            return;
        }
        if (i9 == i11 || i9 == i10) {
            boolean z10 = i11 == i9;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z9, (Property<Z, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
            int i12 = this.f14111c;
            ofFloat.setDuration(z10 ? this.f14110b : i12);
            ofFloat.setInterpolator(z10 ? this.f14113e : this.f14114f);
            if (i9 == i11 && i10 != 0) {
                ofFloat.setStartDelay(i12);
            }
            arrayList.add(ofFloat);
            if (i11 != i9 || i10 == 0) {
                return;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(z9, (Property<Z, Float>) View.TRANSLATION_Y, -this.m, 0.0f);
            ofFloat2.setDuration(this.f14109a);
            ofFloat2.setInterpolator(this.f14112d);
            ofFloat2.setStartDelay(i12);
            arrayList.add(ofFloat2);
        }
    }

    public final TextView e(int i9) {
        if (i9 == 1) {
            return this.f14124r;
        }
        if (i9 != 2) {
            return null;
        }
        return this.f14131y;
    }

    public final void f() {
        this.f14122p = null;
        c();
        if (this.f14120n == 1) {
            if (!this.f14130x || TextUtils.isEmpty(this.f14129w)) {
                this.f14121o = 0;
            } else {
                this.f14121o = 2;
            }
        }
        i(this.f14120n, this.f14121o, h(this.f14124r, StringUtils.EMPTY));
    }

    public final void g(Z z8, int i9) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f14117i;
        if (linearLayout == null) {
            return;
        }
        if ((i9 == 0 || i9 == 1) && (frameLayout = this.f14119k) != null) {
            frameLayout.removeView(z8);
        } else {
            linearLayout.removeView(z8);
        }
        int i10 = this.f14118j - 1;
        this.f14118j = i10;
        LinearLayout linearLayout2 = this.f14117i;
        if (i10 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(Z z8, CharSequence charSequence) {
        WeakHashMap weakHashMap = L.f6624a;
        TextInputLayout textInputLayout = this.f14116h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f14121o == this.f14120n && z8 != null && TextUtils.equals(z8.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void i(int i9, int i10, boolean z8) {
        TextView e9;
        TextView e10;
        r rVar = this;
        if (i9 == i10) {
            return;
        }
        if (z8) {
            AnimatorSet animatorSet = new AnimatorSet();
            rVar.l = animatorSet;
            ArrayList arrayList = new ArrayList();
            rVar.d(arrayList, rVar.f14130x, rVar.f14131y, 2, i9, i10);
            rVar.d(arrayList, rVar.f14123q, rVar.f14124r, 1, i9, i10);
            int size = arrayList.size();
            long j9 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                Animator animator = (Animator) arrayList.get(i11);
                j9 = Math.max(j9, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
            ofInt.setDuration(j9);
            arrayList.add(0, ofInt);
            animatorSet.playTogether(arrayList);
            p pVar = new p(this, i10, e(i9), i9, rVar.e(i10));
            rVar = this;
            animatorSet.addListener(pVar);
            animatorSet.start();
        } else if (i9 != i10) {
            if (i10 != 0 && (e10 = rVar.e(i10)) != null) {
                e10.setVisibility(0);
                e10.setAlpha(1.0f);
            }
            if (i9 != 0 && (e9 = e(i9)) != null) {
                e9.setVisibility(4);
                if (i9 == 1) {
                    e9.setText((CharSequence) null);
                }
            }
            rVar.f14120n = i10;
        }
        TextInputLayout textInputLayout = rVar.f14116h;
        textInputLayout.r();
        textInputLayout.u(z8, false);
        textInputLayout.x();
    }
}
