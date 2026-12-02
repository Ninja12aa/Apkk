package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class k {

    /* renamed from: o, reason: collision with root package name */
    static final int f9741o = 1;

    /* renamed from: a, reason: collision with root package name */
    private CharSequence f9742a;

    /* renamed from: b, reason: collision with root package name */
    private final TextPaint f9743b;

    /* renamed from: c, reason: collision with root package name */
    private final int f9744c;

    /* renamed from: e, reason: collision with root package name */
    private int f9746e;

    /* renamed from: l, reason: collision with root package name */
    private boolean f9753l;

    /* renamed from: n, reason: collision with root package name */
    private StaticLayoutBuilderConfigurer f9755n;

    /* renamed from: d, reason: collision with root package name */
    private int f9745d = 0;

    /* renamed from: f, reason: collision with root package name */
    private Layout.Alignment f9747f = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g, reason: collision with root package name */
    private int f9748g = Integer.MAX_VALUE;

    /* renamed from: h, reason: collision with root package name */
    private float f9749h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    private float f9750i = 1.0f;

    /* renamed from: j, reason: collision with root package name */
    private int f9751j = f9741o;

    /* renamed from: k, reason: collision with root package name */
    private boolean f9752k = true;

    /* renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f9754m = null;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a extends Exception {
    }

    private k(CharSequence charSequence, TextPaint textPaint, int i6) {
        this.f9742a = charSequence;
        this.f9743b = textPaint;
        this.f9744c = i6;
        this.f9746e = charSequence.length();
    }

    public static k b(CharSequence charSequence, TextPaint textPaint, int i6) {
        return new k(charSequence, textPaint, i6);
    }

    public StaticLayout a() {
        TextDirectionHeuristic textDirectionHeuristic;
        if (this.f9742a == null) {
            this.f9742a = "";
        }
        int max = Math.max(0, this.f9744c);
        CharSequence charSequence = this.f9742a;
        if (this.f9748g == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f9743b, max, this.f9754m);
        }
        int min = Math.min(charSequence.length(), this.f9746e);
        this.f9746e = min;
        if (this.f9753l && this.f9748g == 1) {
            this.f9747f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.f9745d, min, this.f9743b, max);
        obtain.setAlignment(this.f9747f);
        obtain.setIncludePad(this.f9752k);
        if (this.f9753l) {
            textDirectionHeuristic = TextDirectionHeuristics.RTL;
        } else {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        }
        obtain.setTextDirection(textDirectionHeuristic);
        TextUtils.TruncateAt truncateAt = this.f9754m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f9748g);
        float f6 = this.f9749h;
        if (f6 != 0.0f || this.f9750i != 1.0f) {
            obtain.setLineSpacing(f6, this.f9750i);
        }
        if (this.f9748g > 1) {
            obtain.setHyphenationFrequency(this.f9751j);
        }
        StaticLayoutBuilderConfigurer staticLayoutBuilderConfigurer = this.f9755n;
        if (staticLayoutBuilderConfigurer != null) {
            staticLayoutBuilderConfigurer.a(obtain);
        }
        return obtain.build();
    }

    public k c(Layout.Alignment alignment) {
        this.f9747f = alignment;
        return this;
    }

    public k d(TextUtils.TruncateAt truncateAt) {
        this.f9754m = truncateAt;
        return this;
    }

    public k e(int i6) {
        this.f9751j = i6;
        return this;
    }

    public k f(boolean z6) {
        this.f9752k = z6;
        return this;
    }

    public k g(boolean z6) {
        this.f9753l = z6;
        return this;
    }

    public k h(float f6, float f7) {
        this.f9749h = f6;
        this.f9750i = f7;
        return this;
    }

    public k i(int i6) {
        this.f9748g = i6;
        return this;
    }

    public k j(StaticLayoutBuilderConfigurer staticLayoutBuilderConfigurer) {
        this.f9755n = staticLayoutBuilderConfigurer;
        return this;
    }
}
