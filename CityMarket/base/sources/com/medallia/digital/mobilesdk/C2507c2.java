package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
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
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2507c2 extends AbstractC2519e2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f24596n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f24597o = 4.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f24598p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f24599q = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f24600r = 600;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final double f24601s = 0.2d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f24602t = 0.7f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f24603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f24604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f24605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C2585p2 f24606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f24607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View.OnLayoutChangeListener f24608l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View.OnLayoutChangeListener f24609m;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c2$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            C2507c2 c2507c2 = C2507c2.this;
            C2513d2 c2513d2 = c2507c2.f24681a;
            if (c2513d2 != null && c2513d2.f24660f) {
                c2507c2.f24685e = motionEvent.getAction() == 0;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c2$b */
    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c2$b$a */
        public class a extends RunnableC2573n2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f24612a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f24613b;

            public a(String str, String str2) {
                this.f24612a = str;
                this.f24613b = str2;
            }

            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                super.a();
                C2507c2.this.f24605i.setContentDescription(this.f24612a);
                C2507c2 c2507c2 = C2507c2.this;
                String str = c2507c2.f24681a.f24656b;
                if (str != null) {
                    c2507c2.setContentDescription(this.f24613b + " " + str + " ");
                }
            }
        }

        public b() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            String strG = C2507c2.g();
            String strA = G1.e().a(strG, C2507c2.this.f24686f, G1.c.ALERT, (G1.a) null);
            S3.b().c().execute(new a(G1.e().a(strG, C2507c2.this.f24686f, G1.c.CLOSE, (G1.a) null), strA));
        }
    }

    public C2507c2(C2513d2 c2513d2, Context context, String str) {
        super(c2513d2, context, str);
    }

    private int a(int i10) {
        return (i10 * getResources().getDisplayMetrics().densityDpi) / 160;
    }

    private GradientDrawable a(int i10, int i11) {
        return a(Integer.valueOf(i10), (float[]) null, i11);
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

    private View.OnLayoutChangeListener a(TextView textView, View.OnLayoutChangeListener onLayoutChangeListener) {
        if (textView == null) {
            return onLayoutChangeListener;
        }
        if (onLayoutChangeListener != null) {
            textView.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        G4 g10 = new G4(textView, 0);
        textView.addOnLayoutChangeListener(g10);
        return g10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(TextView textView, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Layout layout;
        int lineCount;
        if ((i10 == i14 && i12 == i16 && i11 == i15 && i13 == i17) || (layout = textView.getLayout()) == null || (lineCount = layout.getLineCount()) <= 0) {
            return;
        }
        if (layout.getEllipsisCount(lineCount - 1) <= 0) {
            WeakHashMap<View, E0.V> weakHashMap = E0.L.f1469a;
            E0.L.f.p(textView, null);
        } else {
            CharSequence text = textView.getText();
            WeakHashMap<View, E0.V> weakHashMap2 = E0.L.f1469a;
            E0.L.f.p(textView, text);
            J1.b("tooltip was set");
        }
    }

    private void a(TextView textView, String str, int i10) {
        if (str == null || textView == null) {
            return;
        }
        try {
            textView.setTypeface(Typeface.create(str, i10));
        } catch (Exception unused) {
            J1.c("Failed on setting font: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g() {
        ConfigurationContract configurationContractA = V.c().a();
        H1 localization = configurationContractA != null ? configurationContractA.getLocalization() : null;
        return (localization == null || localization.f() == null) ? "" : localization.f().getLocalUrl();
    }

    private void h() {
        View view = this.f24607k;
        if (view == null) {
            return;
        }
        view.setOnTouchListener(new a());
    }

    private void i() {
        S3.b().a().execute(new b());
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2519e2
    public void a() {
        float f10 = getResources().getDisplayMetrics().density;
        this.f24606j.b(true);
        this.f24606j.b(f24596n * f10);
        this.f24606j.a(f10 * f24597o);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2519e2
    public RelativeLayout b(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.medallia_view_banner, (ViewGroup) this.f24682b, false);
        C2585p2 c2585p2 = new C2585p2(getContext(), null, 0, R.style.MedalliaDefaultShadowStyle);
        this.f24606j = c2585p2;
        c2585p2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f24684d.removeAllViews();
        this.f24684d.addView(this.f24606j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        if (this.f24681a.f24659e == C2571n0.b.TOP) {
            layoutParams.setMargins(0, 0, 0, a(10));
        } else {
            layoutParams.setMargins(0, a(10), 0, 0);
        }
        this.f24683c.setLayoutParams(layoutParams);
        this.f24606j.addView(this.f24683c);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.medallia_banner_root_view);
        this.f24607k = viewInflate.findViewById(R.id.text_container);
        h();
        this.f24603g = (TextView) viewInflate.findViewById(R.id.medallia_banner_title_text_view);
        TextView textView = (TextView) viewInflate.findViewById(R.id.medallia_banner_message_text_view);
        this.f24604h = (TextView) viewInflate.findViewById(R.id.medallia_positive_view);
        this.f24605i = (ImageView) viewInflate.findViewById(R.id.medallia_negative_view);
        String str = this.f24681a.f24655a;
        if (str != null) {
            textView.setText(str);
            textView.setAlpha(f24602t);
            a(textView, this.f24681a.f24667m, 0);
        }
        String str2 = this.f24681a.f24656b;
        if (str2 != null) {
            this.f24603g.setText(str2);
            a(this.f24603g, this.f24681a.f24667m, 1);
            this.f24608l = a(this.f24603g, this.f24608l);
        }
        i();
        if (!TextUtils.isEmpty(this.f24681a.f24657c)) {
            try {
                relativeLayout.setBackgroundColor(Color.parseColor(this.f24681a.f24657c));
            } catch (Exception unused) {
                J1.f("Error on set banner background color");
            }
        }
        if (!TextUtils.isEmpty(this.f24681a.f24658d)) {
            try {
                this.f24603g.setTextColor(Color.parseColor(this.f24681a.f24658d));
                textView.setTextColor(Color.parseColor(this.f24681a.f24658d));
            } catch (Exception unused2) {
                J1.f("Error on set banner background color");
            }
        }
        if (this.f24681a.f24660f) {
            this.f24604h.setVisibility(0);
            try {
                a(this.f24604h, this.f24681a.f24667m, 1);
                if (!TextUtils.isEmpty(this.f24681a.f24663i)) {
                    this.f24604h.setBackgroundColor(Color.parseColor(this.f24681a.f24663i));
                }
                if (!TextUtils.isEmpty(this.f24681a.f24662h)) {
                    this.f24604h.setTextColor(Color.parseColor(this.f24681a.f24662h));
                }
                if (!TextUtils.isEmpty(this.f24681a.f24661g)) {
                    this.f24604h.setText(this.f24681a.f24661g);
                    this.f24609m = a(this.f24604h, this.f24609m);
                }
            } catch (Exception unused3) {
                J1.f("Error on set banner action button");
            }
            this.f24605i.setVisibility(0);
            try {
                Drawable drawableB = S1.c().b() != null ? p270r0.a.C0448a.b(S1.c().b(), R.drawable.md_close_banner) : null;
                if (drawableB != null && !TextUtils.isEmpty(this.f24681a.f24664j)) {
                    drawableB.setColorFilter(Color.parseColor(this.f24681a.f24664j), PorterDuff.Mode.MULTIPLY);
                    this.f24605i.setImageDrawable(drawableB);
                }
            } catch (Exception unused4) {
                J1.c("Error on set banner close button color");
            }
        } else {
            this.f24604h.setVisibility(8);
            this.f24605i.setVisibility(8);
        }
        if (this.f24681a.f24666l) {
            if (getResources().getConfiguration().smallestScreenWidthDp < f24600r) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f24683c.getLayoutParams();
                layoutParams2.setMargins(a(10), a(10), a(10), a(10));
                this.f24683c.setLayoutParams(layoutParams2);
            } else if (S1.c().b().getResources().getConfiguration().orientation == 2) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((Activity) S1.c().d().getBaseContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int i10 = (int) (((double) displayMetrics.widthPixels) * f24601s);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f24683c.getLayoutParams();
                layoutParams3.setMargins(i10, a(10), i10, a(10));
                this.f24683c.setLayoutParams(layoutParams3);
            } else {
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f24683c.getLayoutParams();
                layoutParams4.setMargins(a(10), a(10), a(10), a(10));
                this.f24683c.setLayoutParams(layoutParams4);
            }
        }
        a();
        return relativeLayout;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2519e2
    public boolean b() {
        return this.f24681a.f24660f;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2519e2
    public boolean c() {
        return this.f24681a.f24665k;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2519e2
    public boolean d() {
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2519e2
    public View e() {
        return this.f24605i;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2519e2
    public View f() {
        return this.f24604h;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f24608l = a(this.f24603g, this.f24608l);
        this.f24609m = a(this.f24604h, this.f24609m);
    }
}
