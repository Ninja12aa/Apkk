package com.google.android.material.resources;

import android.graphics.Typeface;
import e3.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class CancelableFontCallback extends e {

    /* renamed from: a, reason: collision with root package name */
    private final Typeface f9782a;

    /* renamed from: b, reason: collision with root package name */
    private final ApplyFont f9783b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9784c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ApplyFont {
        void a(Typeface typeface);
    }

    public CancelableFontCallback(ApplyFont applyFont, Typeface typeface) {
        this.f9782a = typeface;
        this.f9783b = applyFont;
    }

    private void d(Typeface typeface) {
        if (!this.f9784c) {
            this.f9783b.a(typeface);
        }
    }

    @Override // e3.e
    public void a(int i6) {
        d(this.f9782a);
    }

    @Override // e3.e
    public void b(Typeface typeface, boolean z6) {
        d(typeface);
    }

    public void c() {
        this.f9784c = true;
    }
}
