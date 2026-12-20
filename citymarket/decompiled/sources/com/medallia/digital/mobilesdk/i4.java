package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.medallia.digital.mobilesdk.i1;
import com.medallia.digital.mobilesdk.w3;

/* loaded from: classes3.dex */
class i4 extends k4 {

    /* renamed from: k, reason: collision with root package name */
    private static final float f23643k = 1.0f;

    /* renamed from: l, reason: collision with root package name */
    private static final float f23644l = 4.0f;

    /* renamed from: m, reason: collision with root package name */
    private static final int f23645m = 15;

    /* renamed from: n, reason: collision with root package name */
    private static final int f23646n = 10;

    /* renamed from: o, reason: collision with root package name */
    private static final int f23647o = 600;

    /* renamed from: p, reason: collision with root package name */
    private static final double f23648p = 0.2d;

    /* renamed from: q, reason: collision with root package name */
    private static final float f23649q = 0.7f;

    /* renamed from: g, reason: collision with root package name */
    private TextView f23650g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f23651h;

    /* renamed from: i, reason: collision with root package name */
    private v4 f23652i;

    /* renamed from: j, reason: collision with root package name */
    private View f23653j;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            i4 i4Var = i4.this;
            j4 j4Var = i4Var.f23761a;
            if (j4Var != null && j4Var.f23720f) {
                i4Var.f23765e = motionEvent.getAction() == 0;
            }
            return false;
        }
    }

    i4(j4 j4Var, Context context, String str) {
        super(j4Var, context, str);
    }

    private int a(int i10) {
        return (i10 * getResources().getDisplayMetrics().densityDpi) / 160;
    }

    private void g() {
        View view = this.f23653j;
        if (view == null) {
            return;
        }
        view.setOnTouchListener(new a());
    }

    private String h() {
        ConfigurationContract a10 = t0.c().a();
        x3 localization = a10 != null ? a10.getLocalization() : null;
        return w3.d().a((localization == null || localization.f() == null) ? "" : localization.f().getLocalUrl(), this.f23766f, w3.c.ALERT, (w3.a) null);
    }

    @Override // com.medallia.digital.mobilesdk.k4
    RelativeLayout b(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.medallia_view_banner, (ViewGroup) this.f23762b, false);
        v4 v4Var = new v4(getContext(), null, 0, R.style.MedalliaDefaultShadowStyle);
        this.f23652i = v4Var;
        v4Var.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f23764d.removeAllViews();
        this.f23764d.addView(this.f23652i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        if (this.f23761a.f23719e == i1.c.TOP) {
            layoutParams.setMargins(0, 0, 0, a(10));
        } else {
            layoutParams.setMargins(0, a(10), 0, 0);
        }
        this.f23763c.setLayoutParams(layoutParams);
        this.f23652i.addView(this.f23763c);
        RelativeLayout relativeLayout = (RelativeLayout) inflate.findViewById(R.id.medallia_banner_root_view);
        this.f23653j = inflate.findViewById(R.id.text_container);
        g();
        TextView textView = (TextView) inflate.findViewById(R.id.medallia_banner_title_text_view);
        TextView textView2 = (TextView) inflate.findViewById(R.id.medallia_banner_message_text_view);
        this.f23650g = (TextView) inflate.findViewById(R.id.medallia_positive_view);
        this.f23651h = (ImageView) inflate.findViewById(R.id.medallia_negative_view);
        String str = this.f23761a.f23715a;
        if (str != null) {
            textView2.setText(str);
            textView2.setAlpha(f23649q);
            a(textView2, this.f23761a.f23727m, 0);
        }
        String str2 = this.f23761a.f23716b;
        if (str2 != null) {
            textView.setText(str2);
            setContentDescription(String.format("%s %s ", h(), this.f23761a.f23716b));
            a(textView, this.f23761a.f23727m, 1);
        }
        if (!TextUtils.isEmpty(this.f23761a.f23717c)) {
            try {
                relativeLayout.setBackgroundColor(Color.parseColor(this.f23761a.f23717c));
            } catch (Exception unused) {
                z3.f("Error on set banner background color");
            }
        }
        if (!TextUtils.isEmpty(this.f23761a.f23718d)) {
            try {
                textView.setTextColor(Color.parseColor(this.f23761a.f23718d));
                textView2.setTextColor(Color.parseColor(this.f23761a.f23718d));
            } catch (Exception unused2) {
                z3.f("Error on set banner background color");
            }
        }
        if (this.f23761a.f23720f) {
            this.f23650g.setVisibility(0);
            try {
                a(this.f23650g, this.f23761a.f23727m, 1);
                if (!TextUtils.isEmpty(this.f23761a.f23723i)) {
                    this.f23650g.setBackgroundColor(Color.parseColor(this.f23761a.f23723i));
                }
                if (!TextUtils.isEmpty(this.f23761a.f23722h)) {
                    this.f23650g.setTextColor(Color.parseColor(this.f23761a.f23722h));
                }
                if (!TextUtils.isEmpty(this.f23761a.f23721g)) {
                    this.f23650g.setText(this.f23761a.f23721g);
                }
            } catch (Exception unused3) {
                z3.f("Error on set banner action button");
            }
            this.f23651h.setVisibility(0);
            try {
                Drawable drawable = getResources().getDrawable(R.drawable.md_close_banner);
                if (drawable != null && !TextUtils.isEmpty(this.f23761a.f23724j)) {
                    drawable.setColorFilter(Color.parseColor(this.f23761a.f23724j), PorterDuff.Mode.MULTIPLY);
                    this.f23651h.setImageDrawable(drawable);
                }
            } catch (Exception unused4) {
                z3.c("Error on set banner close button color");
            }
        } else {
            this.f23650g.setVisibility(8);
            this.f23651h.setVisibility(8);
        }
        if (this.f23761a.f23726l) {
            if (getResources().getConfiguration().smallestScreenWidthDp < f23647o || g4.c().b().getResources().getConfiguration().orientation != 2) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f23763c.getLayoutParams();
                layoutParams2.setMargins(a(10), a(10), a(10), a(10));
                this.f23763c.setLayoutParams(layoutParams2);
            } else {
                ((Activity) g4.c().d().getBaseContext()).getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
                int i10 = (int) (r9.widthPixels * f23648p);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f23763c.getLayoutParams();
                layoutParams3.setMargins(i10, a(10), i10, a(10));
                this.f23763c.setLayoutParams(layoutParams3);
            }
        }
        a();
        return relativeLayout;
    }

    @Override // com.medallia.digital.mobilesdk.k4
    boolean c() {
        return this.f23761a.f23725k;
    }

    @Override // com.medallia.digital.mobilesdk.k4
    boolean d() {
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.k4
    View e() {
        return this.f23651h;
    }

    @Override // com.medallia.digital.mobilesdk.k4
    View f() {
        return this.f23650g;
    }

    private GradientDrawable a(int i10, int i11) {
        return a(Integer.valueOf(i10), (float[]) null, i11);
    }

    @Override // com.medallia.digital.mobilesdk.k4
    boolean b() {
        return this.f23761a.f23720f;
    }

    private GradientDrawable a(int i10, String str) {
        float f10 = i10;
        return a(new float[]{0.0f, 0.0f, 0.0f, 0.0f, f10, f10, f10, f10}, Color.parseColor(str));
    }

    private GradientDrawable a(Integer num, float[] fArr, int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i10);
        if (fArr != null) {
            gradientDrawable.setCornerRadii(fArr);
        }
        if (num != null) {
            gradientDrawable.setCornerRadius(num.intValue());
        }
        return gradientDrawable;
    }

    private GradientDrawable a(float[] fArr, int i10) {
        return a((Integer) null, fArr, i10);
    }

    @Override // com.medallia.digital.mobilesdk.k4
    void a() {
        float f10 = getResources().getDisplayMetrics().density;
        this.f23652i.b(true);
        this.f23652i.b(1.0f * f10);
        this.f23652i.a(f10 * f23644l);
    }

    private void a(TextView textView, String str, int i10) {
        if (str == null || textView == null) {
            return;
        }
        try {
            textView.setTypeface(Typeface.create(str, i10));
        } catch (Exception unused) {
            z3.c("Failed on setting font: " + str);
        }
    }
}
