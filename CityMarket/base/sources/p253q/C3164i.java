package p253q;

import E0.L;
import K0.b;
import K0.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import p334v0.a;

/* JADX INFO: renamed from: q.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C3164i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CompoundButton f34782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f34783b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f34784c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34785d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34786e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34787f;

    public C3164i(@NonNull CompoundButton compoundButton) {
        this.f34782a = compoundButton;
    }

    public final void a() {
        CompoundButton compoundButton = this.f34782a;
        Drawable drawableA = c.a(compoundButton);
        if (drawableA != null) {
            if (this.f34785d || this.f34786e) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f34785d) {
                    a.C0478a.h(drawableMutate, this.f34783b);
                }
                if (this.f34786e) {
                    a.C0478a.i(drawableMutate, this.f34784c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = this.f34782a;
        Context context = compoundButton.getContext();
        int[] iArr = p142j.a.f30499m;
        d0 d0VarG = d0.g(context, attributeSet, iArr, i10, 0);
        TypedArray typedArray = d0VarG.f34760b;
        L.m(compoundButton, compoundButton.getContext(), iArr, attributeSet, d0VarG.f34760b, i10);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(p175l.a.a(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(p175l.a.a(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(p175l.a.a(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                b.c(compoundButton, d0VarG.a(2));
            }
            if (typedArray.hasValue(3)) {
                b.d(compoundButton, J.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            d0VarG.h();
        }
    }
}
