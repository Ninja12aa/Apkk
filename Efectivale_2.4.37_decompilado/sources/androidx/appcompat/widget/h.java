package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final CheckedTextView f1508a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f1509b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1510c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1511d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1512e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1513f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(CheckedTextView checkedTextView) {
        this.f1508a = checkedTextView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        Drawable a7 = androidx.core.widget.b.a(this.f1508a);
        if (a7 != null) {
            if (this.f1511d || this.f1512e) {
                Drawable mutate = androidx.core.graphics.drawable.a.r(a7).mutate();
                if (this.f1511d) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f1509b);
                }
                if (this.f1512e) {
                    androidx.core.graphics.drawable.a.p(mutate, this.f1510c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f1508a.getDrawableState());
                }
                this.f1508a.setCheckMarkDrawable(mutate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        return this.f1509b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode c() {
        return this.f1510c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005f A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:9:0x0057, B:11:0x005f, B:12:0x0068, B:14:0x0070, B:21:0x003c, B:23:0x0044, B:25:0x004a), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:9:0x0057, B:11:0x005f, B:12:0x0068, B:14:0x0070, B:21:0x003c, B:23:0x0044, B:25:0x004a), top: B:2:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(AttributeSet attributeSet, int i6) {
        int n6;
        int i7;
        int i8;
        int n7;
        Context context = this.f1508a.getContext();
        int[] iArr = c.j.P0;
        p0 v6 = p0.v(context, attributeSet, iArr, i6, 0);
        CheckedTextView checkedTextView = this.f1508a;
        ViewCompat.n0(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, v6.r(), i6, 0);
        try {
            int i9 = c.j.R0;
            if (v6.s(i9) && (n7 = v6.n(i9, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f1508a;
                    checkedTextView2.setCheckMarkDrawable(d.a.b(checkedTextView2.getContext(), n7));
                } catch (Resources.NotFoundException unused) {
                }
                i7 = c.j.S0;
                if (v6.s(i7)) {
                    androidx.core.widget.b.b(this.f1508a, v6.c(i7));
                }
                i8 = c.j.T0;
                if (v6.s(i8)) {
                    androidx.core.widget.b.c(this.f1508a, c0.d(v6.k(i8, -1), null));
                }
                v6.w();
            }
            int i10 = c.j.Q0;
            if (v6.s(i10) && (n6 = v6.n(i10, 0)) != 0) {
                CheckedTextView checkedTextView3 = this.f1508a;
                checkedTextView3.setCheckMarkDrawable(d.a.b(checkedTextView3.getContext(), n6));
            }
            i7 = c.j.S0;
            if (v6.s(i7)) {
            }
            i8 = c.j.T0;
            if (v6.s(i8)) {
            }
            v6.w();
        } catch (Throwable th) {
            v6.w();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        if (this.f1513f) {
            this.f1513f = false;
        } else {
            this.f1513f = true;
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(ColorStateList colorStateList) {
        this.f1509b = colorStateList;
        this.f1511d = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(PorterDuff.Mode mode) {
        this.f1510c = mode;
        this.f1512e = true;
        a();
    }
}
