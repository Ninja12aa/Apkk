package com.google.android.material.internal;

import U.L;
import U3.e;
import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import c4.C0520a;
import q.C1145x;

/* loaded from: classes.dex */
public class CheckableImageButton extends C1145x implements Checkable {

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f10451t = {R.attr.state_checked};

    /* renamed from: d, reason: collision with root package name */
    public boolean f10452d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10453e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10454f;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.linn.datcel.R.attr.imageButtonStyle);
        this.f10453e = true;
        this.f10454f = true;
        L.m(this, new e(this, 1));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f10452d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        return this.f10452d ? View.mergeDrawableStates(super.onCreateDrawableState(i9 + 1), f10451t) : super.onCreateDrawableState(i9);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0520a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0520a c0520a = (C0520a) parcelable;
        super.onRestoreInstanceState(c0520a.f8251a);
        setChecked(c0520a.f9748c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0520a c0520a = new C0520a(super.onSaveInstanceState());
        c0520a.f9748c = this.f10452d;
        return c0520a;
    }

    public void setCheckable(boolean z8) {
        if (this.f10453e != z8) {
            this.f10453e = z8;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z8) {
        if (!this.f10453e || this.f10452d == z8) {
            return;
        }
        this.f10452d = z8;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z8) {
        this.f10454f = z8;
    }

    @Override // android.view.View
    public void setPressed(boolean z8) {
        if (this.f10454f) {
            super.setPressed(z8);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f10452d);
    }
}
