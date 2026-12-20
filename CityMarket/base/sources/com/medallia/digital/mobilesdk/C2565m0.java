package com.medallia.digital.mobilesdk;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2565m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f25083e = 400;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation f25084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animation f25085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25087d;

    private void a(int i10) {
        this.f25086c = i10;
    }

    private boolean a(int i10, View view) {
        return i10 == view.getMeasuredHeight();
    }

    private boolean a(View view) {
        return a(this.f25086c, view);
    }

    private void b(int i10) {
        this.f25087d = i10;
    }

    private boolean b(View view) {
        return a(this.f25087d, view);
    }

    public Animation c(View view) {
        if (!a(view) || this.f25084a == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -view.getMeasuredHeight(), 0.0f);
            this.f25084a = translateAnimation;
            translateAnimation.setDuration(f25083e);
            a(view.getMeasuredHeight());
        }
        return this.f25084a;
    }

    public Animation d(View view) {
        if (!a(view) || this.f25084a == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, view.getMeasuredHeight(), 0.0f);
            this.f25084a = translateAnimation;
            translateAnimation.setDuration(f25083e);
            a(view.getMeasuredHeight());
        }
        return this.f25084a;
    }

    public Animation e(View view) {
        if (!b(view) || this.f25085b == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, view.getMeasuredWidth());
            this.f25085b = translateAnimation;
            translateAnimation.setDuration(f25083e);
            b(view.getMeasuredHeight());
        }
        return this.f25085b;
    }

    public Animation f(View view) {
        if (!b(view) || this.f25085b == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -view.getMeasuredWidth(), 0.0f, 0.0f);
            this.f25085b = translateAnimation;
            translateAnimation.setDuration(f25083e);
            b(view.getMeasuredHeight());
        }
        return this.f25085b;
    }

    public Animation g(View view) {
        if (!b(view) || this.f25085b == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, view.getMeasuredWidth(), 0.0f, 0.0f);
            this.f25085b = translateAnimation;
            translateAnimation.setDuration(f25083e);
            b(view.getMeasuredHeight());
        }
        return this.f25085b;
    }

    public Animation h(View view) {
        if (!b(view) || this.f25085b == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -view.getMeasuredWidth());
            this.f25085b = translateAnimation;
            translateAnimation.setDuration(f25083e);
            b(view.getMeasuredHeight());
        }
        return this.f25085b;
    }
}
