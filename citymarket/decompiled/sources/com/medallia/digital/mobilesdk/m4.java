package com.medallia.digital.mobilesdk;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.medallia.digital.mobilesdk.Broadcasts;
import java.io.File;

/* loaded from: classes3.dex */
class m4 extends Dialog {

    /* renamed from: t, reason: collision with root package name */
    private static final int f23896t = 10;

    /* renamed from: u, reason: collision with root package name */
    private static final int f23897u = 25;

    /* renamed from: v, reason: collision with root package name */
    private static final String f23898v = "#004ccb";

    /* renamed from: a, reason: collision with root package name */
    private TextView f23899a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f23900b;

    /* renamed from: c, reason: collision with root package name */
    private ImageView f23901c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f23902d;

    /* renamed from: e, reason: collision with root package name */
    private TextView f23903e;

    /* renamed from: f, reason: collision with root package name */
    private ThanksButton f23904f;

    /* renamed from: g, reason: collision with root package name */
    private TextView f23905g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f23906h;

    /* renamed from: i, reason: collision with root package name */
    private View f23907i;

    /* renamed from: j, reason: collision with root package name */
    private final h2 f23908j;

    /* renamed from: k, reason: collision with root package name */
    private final q7 f23909k;

    /* renamed from: l, reason: collision with root package name */
    private final RelativeLayout f23910l;

    /* renamed from: m, reason: collision with root package name */
    private LinearLayout f23911m;

    /* renamed from: n, reason: collision with root package name */
    private e f23912n;

    /* renamed from: o, reason: collision with root package name */
    private d f23913o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f23914p;

    /* renamed from: q, reason: collision with root package name */
    private t5 f23915q;

    /* renamed from: r, reason: collision with root package name */
    private t5 f23916r;

    /* renamed from: s, reason: collision with root package name */
    private MDAppearanceMode f23917s;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z3.e("Thank You Prompt was closed by close button");
            m4.this.f23912n.close();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z3.e("Thank You Prompt was closed by x button");
            m4.this.f23912n.close();
        }
    }

    class c extends ClickableSpan {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ URLSpan f23920a;

        c(URLSpan uRLSpan) {
            this.f23920a = uRLSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (m4.this.f23913o.a(this.f23920a.getURL())) {
                Broadcasts.d.a(Broadcasts.d.a.formBlockedUrl, m4.this.f23908j.getFormId(), m4.this.f23908j.getFormType(), this.f23920a.getURL());
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(this.f23920a.getURL()));
                intent.setFlags(268435456);
                g4.c().d().startActivity(intent);
                m4.this.f23912n.close();
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    interface d {
        boolean a(String str);
    }

    interface e {
        void close();
    }

    m4(Context context, h2 h2Var, boolean z10, t5 t5Var, t5 t5Var2, MDAppearanceMode mDAppearanceMode) {
        super(context, R.style.MedalliaTYPDialog);
        this.f23914p = false;
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        setContentView(R.layout.medallia_thank_you_promt_dialog);
        this.f23910l = (RelativeLayout) findViewById(R.id.medallia_thank_you_prompt_root_view);
        this.f23908j = h2Var;
        this.f23909k = h2Var.i();
        d();
        a(z10, t5Var, t5Var2, mDAppearanceMode);
        f();
        a();
        b();
        e();
        c();
    }

    private int a(int i10) {
        return (i10 * g4.c().b().getResources().getDisplayMetrics().densityDpi) / 160;
    }

    private void d() {
        this.f23901c = (ImageView) findViewById(R.id.medallia_logo_image);
        this.f23902d = (TextView) findViewById(R.id.thank_you_title);
        this.f23903e = (TextView) findViewById(R.id.thank_you_subtitle);
        this.f23904f = (ThanksButton) findViewById(R.id.thank_you_button);
        this.f23905g = (TextView) findViewById(R.id.thank_you_power_by);
        this.f23899a = (TextView) findViewById(R.id.medallia_typ_form_title);
        this.f23900b = (ImageView) findViewById(R.id.medallia_modal_close_button);
        this.f23906h = (ImageView) findViewById(R.id.powerBy_logo);
        this.f23911m = (LinearLayout) findViewById(R.id.poweredby_container);
        this.f23907i = findViewById(R.id.medallia_delimiter);
    }

    private void e() {
        MDAppearanceMode mDAppearanceMode;
        t5 t5Var;
        q7 q7Var = this.f23909k;
        if (q7Var != null) {
            String n10 = q7Var.n();
            String l10 = this.f23909k.l();
            String e10 = this.f23909k.e();
            String a10 = this.f23909k.a();
            try {
                if (this.f23914p && (t5Var = this.f23915q) != null) {
                    e10 = t5Var.c().c();
                    a10 = this.f23915q.b().a();
                }
            } catch (Exception unused) {
                z3.f("Error on set thank you prompt content text and background dark mode color");
            }
            if (!this.f23908j.isPoweredByVisible()) {
                this.f23905g.setVisibility(8);
                this.f23906h.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f23911m.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, a(25));
                this.f23911m.setLayoutParams(layoutParams);
            } else if (this.f23914p && (mDAppearanceMode = this.f23917s) != null && mDAppearanceMode.equals(MDAppearanceMode.dark)) {
                this.f23906h.setImageResource(R.drawable.md_dark_logo_power_by);
                this.f23905g.setTextColor(-1);
            }
            if (TextUtils.isEmpty(n10)) {
                this.f23902d.setVisibility(8);
            } else {
                b(this.f23902d, "<html>" + n10 + "</html>");
                a(this.f23902d, this.f23909k.g());
            }
            if (TextUtils.isEmpty(l10)) {
                this.f23903e.setVisibility(8);
            } else {
                b(this.f23903e, "<html>" + l10 + "</html>");
                a(this.f23903e, this.f23909k.g());
            }
            if (!TextUtils.isEmpty(e10)) {
                try {
                    this.f23902d.setTextColor(Color.parseColor(e10));
                    this.f23903e.setTextColor(Color.parseColor(e10));
                } catch (Exception unused2) {
                    z3.f("Error on set thank you prompt content color");
                }
            }
            if (TextUtils.isEmpty(a10)) {
                return;
            }
            try {
                this.f23910l.setBackgroundColor(Color.parseColor(a10));
            } catch (Exception unused3) {
                z3.f("Error on set thank you content background color");
            }
        }
    }

    private void f() {
        t5 t5Var;
        String title = this.f23908j.getTitle();
        String titleTextColor = this.f23908j.getTitleTextColor();
        String titleBackgroundColor = this.f23908j.getTitleBackgroundColor();
        try {
            if (this.f23914p && (t5Var = this.f23916r) != null) {
                titleTextColor = t5Var.c().b();
                titleBackgroundColor = this.f23916r.b().b();
                this.f23907i.setBackgroundColor(Color.parseColor(titleBackgroundColor));
            }
        } catch (Exception unused) {
            z3.f("Error on set prompt title text and background dark mode color");
        }
        if (!TextUtils.isEmpty(title)) {
            this.f23899a.setText(title);
        }
        if (!TextUtils.isEmpty(titleTextColor)) {
            try {
                this.f23899a.setTextColor(Color.parseColor(titleTextColor));
                this.f23900b.setColorFilter(Color.parseColor(titleTextColor), PorterDuff.Mode.SRC_IN);
                q7 q7Var = this.f23909k;
                if (q7Var != null && !TextUtils.isEmpty(q7Var.o())) {
                    this.f23900b.setContentDescription(this.f23909k.o());
                }
            } catch (Exception unused2) {
                z3.f("Error on set prompt title text color");
            }
        }
        if (TextUtils.isEmpty(titleBackgroundColor)) {
            return;
        }
        try {
            this.f23899a.setBackgroundColor(Color.parseColor(titleBackgroundColor));
        } catch (Exception unused3) {
            z3.f("Error on set prompt title background color");
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.f23904f = null;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        dismiss();
    }

    private void b() {
        MDAppearanceMode mDAppearanceMode;
        q7 q7Var = this.f23909k;
        if (q7Var != null) {
            String h10 = q7Var.h();
            String i10 = this.f23909k.i();
            MDGifView mDGifView = (MDGifView) findViewById(R.id.GifImageView);
            if (!this.f23909k.q()) {
                this.f23901c.setVisibility(8);
                return;
            }
            this.f23901c.setVisibility(0);
            if (this.f23914p && (mDAppearanceMode = this.f23917s) != null && mDAppearanceMode.equals(MDAppearanceMode.dark)) {
                this.f23901c.setImageResource(R.drawable.md_place_dark_holder_image);
                i10 = this.f23909k.f();
            }
            if (!TextUtils.isEmpty(i10)) {
                File d10 = e2.d(i10);
                if (d10.exists()) {
                    if (i10.endsWith(".gif")) {
                        mDGifView.setGifImageUri(Uri.fromFile(d10));
                        if (!TextUtils.isEmpty(h10)) {
                            mDGifView.setContentDescription(h10);
                        }
                        mDGifView.setVisibility(0);
                        mDGifView.play();
                        this.f23901c.setVisibility(8);
                    } else {
                        this.f23901c.setImageBitmap(BitmapFactory.decodeFile(d10.getAbsolutePath()));
                        mDGifView.setVisibility(8);
                    }
                }
            }
            if (TextUtils.isEmpty(h10)) {
                return;
            }
            this.f23901c.setContentDescription(h10);
        }
    }

    private void c() {
        this.f23904f.setOnClickListener(new a());
        this.f23900b.setOnClickListener(new b());
    }

    private String a(String str) {
        return str.replace("&lt", "<").replace("&gt&lt/", "</").replace("&gt", ">");
    }

    protected void b(TextView textView, String str) {
        Spannable spannable = (Spannable) Html.fromHtml(a(str));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannable.length(), URLSpan.class)) {
            a(spannableStringBuilder, uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void a() {
        t5 t5Var;
        q7 q7Var = this.f23909k;
        if (q7Var != null) {
            String c10 = q7Var.c();
            String d10 = this.f23909k.d();
            String b10 = this.f23909k.b();
            try {
                if (this.f23914p && (t5Var = this.f23915q) != null) {
                    d10 = t5Var.c().a();
                    b10 = this.f23915q.a().a();
                }
            } catch (Exception unused) {
                z3.f("Error on set thank you close button text and background dark mode color");
            }
            if (!this.f23909k.p()) {
                this.f23904f.setVisibility(8);
                return;
            }
            if (!TextUtils.isEmpty(c10)) {
                this.f23904f.setText(c10.toUpperCase());
            }
            if (!TextUtils.isEmpty(d10)) {
                try {
                    this.f23904f.setTextColor(Color.parseColor(d10));
                } catch (Exception unused2) {
                    z3.f("Error on set thank you close button text color");
                }
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (TextUtils.isEmpty(b10)) {
                gradientDrawable.setColor(Color.parseColor(f23898v));
            } else {
                try {
                    gradientDrawable.setColor(Color.parseColor(b10));
                } catch (Exception unused3) {
                    z3.f("Error on set thank you close button background color");
                }
            }
            gradientDrawable.setCornerRadius(10.0f);
            this.f23904f.requestFocus();
            this.f23904f.setBackground(gradientDrawable);
        }
    }

    protected void a(SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan) {
        spannableStringBuilder.setSpan(new c(uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
        spannableStringBuilder.removeSpan(uRLSpan);
    }

    private void a(TextView textView, String str) {
        if (str == null || textView == null) {
            return;
        }
        try {
            textView.setTypeface(Typeface.create(str, 0));
        } catch (Exception unused) {
            z3.c("Failed on setting font: " + str);
        }
    }

    protected void a(d dVar) {
        this.f23913o = dVar;
    }

    protected void a(e eVar) {
        this.f23912n = eVar;
    }

    private void a(boolean z10, t5 t5Var, t5 t5Var2, MDAppearanceMode mDAppearanceMode) {
        h2 h2Var;
        if (this.f23909k == null || (h2Var = this.f23908j) == null || !h2Var.isDarkModeEnabled()) {
            return;
        }
        this.f23914p = this.f23908j.isDarkModeEnabled();
        if (z10) {
            this.f23915q = t5Var;
            this.f23916r = t5Var2;
            this.f23917s = mDAppearanceMode;
        } else {
            this.f23917s = u7.c().a();
            this.f23915q = u7.c().a(this.f23909k.m());
            this.f23916r = u7.c().a(this.f23908j.getHeaderThemeName());
        }
    }
}
