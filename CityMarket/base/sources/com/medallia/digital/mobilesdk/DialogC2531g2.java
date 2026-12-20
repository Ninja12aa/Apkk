package com.medallia.digital.mobilesdk;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.opengl.GLES10;
import android.text.Html;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.io.File;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class DialogC2531g2 extends Dialog {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final double f24752A = 0.9d;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f24753v = 10;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f24754w = 25;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f24755x = "#004ccb";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f24756y = 2048;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f24757z = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f24758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f24759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f24760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f24761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f24762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ThanksButton f24763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f24764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f24765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f24766i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final O0 f24767j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final N3 f24768k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RelativeLayout f24769l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private LinearLayout f24770m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f24771n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private f f24772o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24773p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private O2 f24774q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private O2 f24775r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MDAppearanceMode f24776s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View.OnLayoutChangeListener f24777t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View.OnLayoutChangeListener f24778u;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g2$a */
    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f24779a;

        public a(File file) {
            this.f24779a = file;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Bitmap bitmap) {
            DialogC2531g2.this.f24760c.setImageBitmap(bitmap);
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            final Bitmap bitmapB = DialogC2531g2.this.b(this.f24779a.getAbsolutePath());
            if (bitmapB != null) {
                DialogC2531g2.this.f24760c.post(new Runnable() { // from class: com.medallia.digital.mobilesdk.L4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23949a.a(bitmapB);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g2$b */
    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24781a;

        public b(String str) {
            this.f24781a = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            int iC = DialogC2531g2.this.c();
            int iMin = iC > 0 ? Math.min(iC, 4096) : 2048;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(this.f24781a, options);
            int iRound = options.outWidth;
            int iRound2 = options.outHeight;
            if (iRound > iMin || iRound2 > iMin) {
                float f10 = iMin;
                float f11 = iRound;
                float f12 = iRound2;
                float fMin = Math.min(f10 / f11, f10 / f12);
                iRound = Math.round(f11 * fMin);
                iRound2 = Math.round(f12 * fMin);
            }
            options.inSampleSize = DialogC2531g2.this.a(options, iRound, iRound2);
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.f24781a, options);
            if (bitmapDecodeFile == null || (bitmapDecodeFile.getWidth() == iRound && bitmapDecodeFile.getHeight() == iRound2)) {
                DialogC2531g2.this.f24760c.setImageBitmap(bitmapDecodeFile);
                return;
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, iRound, iRound2, true);
            bitmapDecodeFile.recycle();
            DialogC2531g2.this.f24760c.setImageBitmap(bitmapCreateScaledBitmap);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g2$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            J1.e("Thank You Prompt was closed by close button");
            DialogC2531g2.this.f24771n.close();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g2$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            J1.e("Thank You Prompt was closed by x button");
            DialogC2531g2.this.f24771n.close();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g2$e */
    public class e extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ URLSpan f24785a;

        public e(URLSpan uRLSpan) {
            this.f24785a = uRLSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (DialogC2531g2.this.f24772o.a(this.f24785a.getURL())) {
                Broadcasts.e.a(Broadcasts.e.a.formBlockedUrl, DialogC2531g2.this.f24767j.getFormId(), DialogC2531g2.this.f24767j.getFormType(), this.f24785a.getURL());
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(this.f24785a.getURL()));
                intent.setFlags(268435456);
                intent.addCategory("android.intent.category.BROWSABLE");
                S1.c().d().startActivity(intent);
                DialogC2531g2.this.f24771n.close();
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g2$f */
    public interface f {
        boolean a(String str);
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g2$g */
    public interface g {
        void close();
    }

    public DialogC2531g2(Context context, O0 o10, boolean z10, O2 o11, O2 o12, MDAppearanceMode mDAppearanceMode) {
        super(context, R.style.MedalliaTYPDialog);
        this.f24773p = false;
        final Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            window.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            window.setLayout((int) (((double) displayMetrics.widthPixels) * f24752A), -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        setContentView(R.layout.medallia_thank_you_promt_dialog);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.medallia_thank_you_prompt_root_view);
        this.f24769l = relativeLayout;
        if (window != null && relativeLayout != null) {
            relativeLayout.post(new Runnable() { // from class: com.medallia.digital.mobilesdk.J4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23906a.a(window);
                }
            });
        }
        this.f24767j = o10;
        this.f24768k = o10.i();
        e();
        a(z10, o11, o12, mDAppearanceMode);
        g();
        a();
        b();
        f();
        d();
    }

    private int a(int i10) {
        return (i10 * S1.c().b().getResources().getDisplayMetrics().densityDpi) / 160;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(BitmapFactory.Options options, int i10, int i11) {
        int i12 = options.outHeight;
        int i13 = options.outWidth;
        int i14 = 1;
        if (i12 <= i11 && i13 <= i10) {
            return 1;
        }
        int i15 = i12 / 2;
        int i16 = i13 / 2;
        while (i15 / i14 >= i11 && i16 / i14 >= i10) {
            i14 *= 2;
        }
        return i14;
    }

    private View.OnLayoutChangeListener a(final TextView textView, View.OnLayoutChangeListener onLayoutChangeListener) {
        if (textView == null) {
            return onLayoutChangeListener;
        }
        if (onLayoutChangeListener != null) {
            textView.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        View.OnLayoutChangeListener onLayoutChangeListener2 = new View.OnLayoutChangeListener() { // from class: com.medallia.digital.mobilesdk.K4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                DialogC2531g2.a(textView, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        };
        textView.addOnLayoutChangeListener(onLayoutChangeListener2);
        return onLayoutChangeListener2;
    }

    private String a(String str) {
        return str.replace("&lt", "<").replace("&gt&lt/", "</").replace("&gt", ">");
    }

    private void a() {
        O2 o10;
        N3 n10 = this.f24768k;
        if (n10 != null) {
            String strC = n10.c();
            String strD = this.f24768k.d();
            String strB = this.f24768k.b();
            try {
                if (this.f24773p && (o10 = this.f24774q) != null) {
                    strD = o10.c().a();
                    strB = this.f24774q.a().a();
                }
            } catch (Exception unused) {
                J1.f("Error on set thank you close button text and background dark mode color");
            }
            if (!this.f24768k.p()) {
                this.f24763f.setVisibility(8);
                return;
            }
            if (!TextUtils.isEmpty(strC)) {
                this.f24763f.setText(strC);
                this.f24763f.setAllCaps(false);
                this.f24778u = a(this.f24763f, this.f24778u);
            }
            if (!TextUtils.isEmpty(strD)) {
                try {
                    this.f24763f.setTextColor(Color.parseColor(strD));
                } catch (Exception unused2) {
                    J1.f("Error on set thank you close button text color");
                }
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (TextUtils.isEmpty(strB)) {
                gradientDrawable.setColor(Color.parseColor(f24755x));
            } else {
                try {
                    gradientDrawable.setColor(Color.parseColor(strB));
                } catch (Exception unused3) {
                    J1.f("Error on set thank you close button background color");
                }
            }
            gradientDrawable.setCornerRadius(10.0f);
            this.f24763f.requestFocus();
            this.f24763f.setBackground(gradientDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Window window) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        window.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.heightPixels;
        int i11 = displayMetrics.widthPixels;
        double height = this.f24769l.getHeight();
        double d10 = ((double) i10) * f24752A;
        if (height > d10) {
            window.setLayout((int) (((double) i11) * f24752A), (int) d10);
        }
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
        }
    }

    private void a(TextView textView, String str) {
        if (str == null || textView == null) {
            return;
        }
        try {
            textView.setTypeface(Typeface.create(str, 0));
        } catch (Exception unused) {
            J1.c("Failed on setting font: ".concat(str));
        }
    }

    private void a(boolean z10, O2 o10, O2 o11, MDAppearanceMode mDAppearanceMode) {
        O0 o12;
        if (this.f24768k == null || (o12 = this.f24767j) == null || !o12.isDarkModeEnabled()) {
            return;
        }
        this.f24773p = this.f24767j.isDarkModeEnabled();
        if (z10) {
            this.f24774q = o10;
            this.f24775r = o11;
            this.f24776s = mDAppearanceMode;
        } else {
            this.f24776s = R3.c().a();
            this.f24774q = R3.c().a(this.f24768k.m());
            this.f24775r = R3.c().a(this.f24767j.getHeaderThemeName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap b(String str) {
        int iC = c();
        int iMin = iC > 0 ? Math.min(iC, 4096) : 2048;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int iRound = options.outWidth;
        int iRound2 = options.outHeight;
        if (iRound > iMin || iRound2 > iMin) {
            float f10 = iMin;
            float f11 = iRound;
            float f12 = iRound2;
            float fMin = Math.min(f10 / f11, f10 / f12);
            iRound = Math.round(f11 * fMin);
            iRound2 = Math.round(f12 * fMin);
        }
        options.inSampleSize = a(options, iRound, iRound2);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        if (bitmapDecodeFile == null || (bitmapDecodeFile.getWidth() == iRound && bitmapDecodeFile.getHeight() == iRound2)) {
            return bitmapDecodeFile;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, iRound, iRound2, true);
        bitmapDecodeFile.recycle();
        return bitmapCreateScaledBitmap;
    }

    private void b() {
        MDAppearanceMode mDAppearanceMode;
        N3 n10 = this.f24768k;
        if (n10 != null) {
            String strH = n10.h();
            String strI = this.f24768k.i();
            MDGifView mDGifView = (MDGifView) findViewById(R.id.GifImageView);
            if (!this.f24768k.q()) {
                this.f24760c.setVisibility(8);
                return;
            }
            this.f24760c.setVisibility(0);
            if (this.f24773p && (mDAppearanceMode = this.f24776s) != null && mDAppearanceMode.equals(MDAppearanceMode.dark)) {
                this.f24760c.setImageResource(R.drawable.md_place_dark_holder_image);
                strI = this.f24768k.f();
            }
            if (!TextUtils.isEmpty(strI)) {
                File fileD = L0.d(strI);
                if (fileD.exists()) {
                    if (strI.endsWith(".gif")) {
                        mDGifView.setGifImageUri(Uri.fromFile(fileD));
                        if (!TextUtils.isEmpty(strH)) {
                            mDGifView.setContentDescription(strH);
                        }
                        mDGifView.setVisibility(0);
                        mDGifView.play();
                        this.f24760c.setVisibility(8);
                    } else {
                        S3.b().a().execute(new a(fileD));
                        mDGifView.setVisibility(8);
                    }
                }
            }
            if (TextUtils.isEmpty(strH)) {
                return;
            }
            this.f24760c.setContentDescription(strH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c() {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        int i10 = iArr[0];
        if (i10 > 0) {
            return i10;
        }
        return 2048;
    }

    private void c(String str) {
        S3.b().a().execute(new b(str));
    }

    private void d() {
        this.f24763f.setOnClickListener(new c());
        this.f24759b.setOnClickListener(new d());
    }

    private void e() {
        this.f24760c = (ImageView) findViewById(R.id.medallia_logo_image);
        this.f24761d = (TextView) findViewById(R.id.thank_you_title);
        this.f24762e = (TextView) findViewById(R.id.thank_you_subtitle);
        this.f24763f = (ThanksButton) findViewById(R.id.thank_you_button);
        this.f24764g = (TextView) findViewById(R.id.thank_you_power_by);
        this.f24758a = (TextView) findViewById(R.id.medallia_typ_form_title);
        this.f24759b = (ImageView) findViewById(R.id.medallia_modal_close_button);
        this.f24765h = (ImageView) findViewById(R.id.powerBy_logo);
        this.f24770m = (LinearLayout) findViewById(R.id.poweredby_container);
        this.f24766i = findViewById(R.id.medallia_delimiter);
    }

    private void f() {
        MDAppearanceMode mDAppearanceMode;
        O2 o10;
        N3 n10 = this.f24768k;
        if (n10 != null) {
            String strN = n10.n();
            String strL = this.f24768k.l();
            String strE = this.f24768k.e();
            String strA = this.f24768k.a();
            try {
                if (this.f24773p && (o10 = this.f24774q) != null) {
                    strE = o10.c().c();
                    strA = this.f24774q.b().a();
                }
            } catch (Exception unused) {
                J1.f("Error on set thank you prompt content text and background dark mode color");
            }
            if (!this.f24767j.isPoweredByVisible()) {
                this.f24764g.setVisibility(8);
                this.f24765h.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f24770m.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, a(25));
                this.f24770m.setLayoutParams(layoutParams);
            } else if (this.f24773p && (mDAppearanceMode = this.f24776s) != null && mDAppearanceMode.equals(MDAppearanceMode.dark)) {
                this.f24765h.setImageResource(R.drawable.md_dark_logo_power_by);
                this.f24764g.setTextColor(-1);
            }
            if (TextUtils.isEmpty(strN)) {
                this.f24761d.setVisibility(8);
            } else {
                b(this.f24761d, android.support.v4.media.session.c.k("<html>", strN, "</html>"));
                a(this.f24761d, this.f24768k.g());
            }
            if (TextUtils.isEmpty(strL)) {
                this.f24762e.setVisibility(8);
            } else {
                b(this.f24762e, android.support.v4.media.session.c.k("<html>", strL, "</html>"));
                a(this.f24762e, this.f24768k.g());
            }
            if (!TextUtils.isEmpty(strE)) {
                try {
                    this.f24761d.setTextColor(Color.parseColor(strE));
                    this.f24762e.setTextColor(Color.parseColor(strE));
                } catch (Exception unused2) {
                    J1.f("Error on set thank you prompt content color");
                }
            }
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            try {
                this.f24769l.setBackgroundColor(Color.parseColor(strA));
            } catch (Exception unused3) {
                J1.f("Error on set thank you content background color");
            }
        }
    }

    private void g() {
        O2 o10;
        String title = this.f24767j.getTitle();
        String titleTextColor = this.f24767j.getTitleTextColor();
        String titleBackgroundColor = this.f24767j.getTitleBackgroundColor();
        try {
            if (this.f24773p && (o10 = this.f24775r) != null) {
                titleTextColor = o10.c().b();
                titleBackgroundColor = this.f24775r.b().b();
                this.f24766i.setBackgroundColor(Color.parseColor(titleBackgroundColor));
            }
        } catch (Exception unused) {
            J1.f("Error on set prompt title text and background dark mode color");
        }
        if (!TextUtils.isEmpty(title)) {
            this.f24758a.setText(title);
            this.f24777t = a(this.f24758a, this.f24777t);
        }
        if (!TextUtils.isEmpty(titleTextColor)) {
            try {
                this.f24758a.setTextColor(Color.parseColor(titleTextColor));
                this.f24759b.setColorFilter(Color.parseColor(titleTextColor), PorterDuff.Mode.SRC_IN);
                N3 n10 = this.f24768k;
                if (n10 != null && !TextUtils.isEmpty(n10.o())) {
                    this.f24759b.setContentDescription(this.f24768k.o());
                }
            } catch (Exception unused2) {
                J1.f("Error on set prompt title text color");
            }
        }
        if (TextUtils.isEmpty(titleBackgroundColor)) {
            return;
        }
        try {
            this.f24758a.setBackgroundColor(Color.parseColor(titleBackgroundColor));
        } catch (Exception unused3) {
            J1.f("Error on set prompt title background color");
        }
    }

    public void a(SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan) {
        spannableStringBuilder.setSpan(new e(uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
        spannableStringBuilder.removeSpan(uRLSpan);
    }

    public void a(f fVar) {
        this.f24772o = fVar;
    }

    public void a(g gVar) {
        this.f24771n = gVar;
    }

    public void b(TextView textView, String str) {
        Spannable spannable = (Spannable) Html.fromHtml(a(str));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannable.length(), URLSpan.class)) {
            a(spannableStringBuilder, uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.f24763f = null;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        J1.b("TYP dispatchTouchEvent");
        Broadcasts.k.a(Broadcasts.k.a.TouchEvent, motionEvent.getAction());
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        dismiss();
    }
}
