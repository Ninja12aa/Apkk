package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class TextDrawableHelper {

    /* renamed from: c, reason: collision with root package name */
    private float f9656c;

    /* renamed from: f, reason: collision with root package name */
    private e3.c f9659f;

    /* renamed from: a, reason: collision with root package name */
    private final TextPaint f9654a = new TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    private final e3.e f9655b = new a();

    /* renamed from: d, reason: collision with root package name */
    private boolean f9657d = true;

    /* renamed from: e, reason: collision with root package name */
    private WeakReference f9658e = new WeakReference(null);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface TextDrawableDelegate {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends e3.e {
        a() {
        }

        @Override // e3.e
        public void a(int i6) {
            TextDrawableHelper.this.f9657d = true;
            TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) TextDrawableHelper.this.f9658e.get();
            if (textDrawableDelegate != null) {
                textDrawableDelegate.a();
            }
        }

        @Override // e3.e
        public void b(Typeface typeface, boolean z6) {
            if (!z6) {
                TextDrawableHelper.this.f9657d = true;
                TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) TextDrawableHelper.this.f9658e.get();
                if (textDrawableDelegate != null) {
                    textDrawableDelegate.a();
                }
            }
        }
    }

    public TextDrawableHelper(TextDrawableDelegate textDrawableDelegate) {
        g(textDrawableDelegate);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f9654a.measureText(charSequence, 0, charSequence.length());
    }

    public e3.c d() {
        return this.f9659f;
    }

    public TextPaint e() {
        return this.f9654a;
    }

    public float f(String str) {
        if (!this.f9657d) {
            return this.f9656c;
        }
        float c7 = c(str);
        this.f9656c = c7;
        this.f9657d = false;
        return c7;
    }

    public void g(TextDrawableDelegate textDrawableDelegate) {
        this.f9658e = new WeakReference(textDrawableDelegate);
    }

    public void h(e3.c cVar, Context context) {
        if (this.f9659f != cVar) {
            this.f9659f = cVar;
            if (cVar != null) {
                cVar.o(context, this.f9654a, this.f9655b);
                TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) this.f9658e.get();
                if (textDrawableDelegate != null) {
                    this.f9654a.drawableState = textDrawableDelegate.getState();
                }
                cVar.n(context, this.f9654a, this.f9655b);
                this.f9657d = true;
            }
            TextDrawableDelegate textDrawableDelegate2 = (TextDrawableDelegate) this.f9658e.get();
            if (textDrawableDelegate2 != null) {
                textDrawableDelegate2.a();
                textDrawableDelegate2.onStateChange(textDrawableDelegate2.getState());
            }
        }
    }

    public void i(boolean z6) {
        this.f9657d = z6;
    }

    public void j(Context context) {
        this.f9659f.n(context, this.f9654a, this.f9655b);
    }
}
