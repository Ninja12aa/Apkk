package com.medallia.digital.mobilesdk;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* loaded from: classes3.dex */
final class h1 {

    /* renamed from: e, reason: collision with root package name */
    private static final long f23503e = 400;

    /* renamed from: a, reason: collision with root package name */
    private Animation f23504a;

    /* renamed from: b, reason: collision with root package name */
    private Animation f23505b;

    /* renamed from: c, reason: collision with root package name */
    private int f23506c;

    /* renamed from: d, reason: collision with root package name */
    private int f23507d;

    h1() {
    }

    private void a(int i10) {
        this.f23506c = i10;
    }

    private void b(int i10) {
        this.f23507d = i10;
    }

    Animation c(View view) {
        if (!a(view) || this.f23504a == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -view.getMeasuredHeight(), 0.0f);
            this.f23504a = translateAnimation;
            translateAnimation.setDuration(f23503e);
            a(view.getMeasuredHeight());
        }
        return this.f23504a;
    }

    Animation d(View view) {
        if (!a(view) || this.f23504a == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, view.getMeasuredHeight(), 0.0f);
            this.f23504a = translateAnimation;
            translateAnimation.setDuration(f23503e);
            a(view.getMeasuredHeight());
        }
        return this.f23504a;
    }

    Animation e(View view) {
        if (!b(view) || this.f23505b == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, view.getMeasuredWidth());
            this.f23505b = translateAnimation;
            translateAnimation.setDuration(f23503e);
            b(view.getMeasuredHeight());
        }
        return this.f23505b;
    }

    Animation f(View view) {
        if (!b(view) || this.f23505b == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -view.getMeasuredWidth(), 0.0f, 0.0f);
            this.f23505b = translateAnimation;
            translateAnimation.setDuration(f23503e);
            b(view.getMeasuredHeight());
        }
        return this.f23505b;
    }

    Animation g(View view) {
        if (!b(view) || this.f23505b == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, view.getMeasuredWidth(), 0.0f, 0.0f);
            this.f23505b = translateAnimation;
            translateAnimation.setDuration(f23503e);
            b(view.getMeasuredHeight());
        }
        return this.f23505b;
    }

    Animation h(View view) {
        if (!b(view) || this.f23505b == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -view.getMeasuredWidth());
            this.f23505b = translateAnimation;
            translateAnimation.setDuration(f23503e);
            b(view.getMeasuredHeight());
        }
        return this.f23505b;
    }

    private boolean a(int i10, View view) {
        return i10 == view.getMeasuredHeight();
    }

    private boolean b(View view) {
        return a(this.f23507d, view);
    }

    private boolean a(View view) {
        return a(this.f23506c, view);
    }
}
