package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class o extends ImageButton {

    /* renamed from: b, reason: collision with root package name */
    private int f9759b;

    public o(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f9759b = getVisibility();
    }

    public final void b(int i6, boolean z6) {
        super.setVisibility(i6);
        if (z6) {
            this.f9759b = i6;
        }
    }

    public final int getUserSetVisibility() {
        return this.f9759b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i6) {
        b(i6, true);
    }
}
