package p253q;

import E0.L;
import K0.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import p142j.a;

/* JADX INFO: renamed from: q.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatImageHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C3171p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0 f34812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34813c = 0;

    public C3171p(@NonNull ImageView imageView) {
        this.f34811a = imageView;
    }

    public final void a() {
        b0 b0Var;
        ImageView imageView = this.f34811a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            J.a(drawable);
        }
        if (drawable == null || (b0Var = this.f34812b) == null) {
            return;
        }
        C3165j.e(drawable, b0Var, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i10) {
        int resourceId;
        ImageView imageView = this.f34811a;
        Context context = imageView.getContext();
        int[] iArr = a.f30492f;
        d0 d0VarG = d0.g(context, attributeSet, iArr, i10, 0);
        L.m(imageView, imageView.getContext(), iArr, attributeSet, d0VarG.f34760b, i10);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = d0VarG.f34760b;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = p175l.a.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                J.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                e.c(imageView, d0VarG.a(2));
            }
            if (typedArray.hasValue(3)) {
                e.d(imageView, J.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            d0VarG.h();
        }
    }

    public final void c(int i10) {
        ImageView imageView = this.f34811a;
        if (i10 != 0) {
            Drawable drawableA = p175l.a.a(imageView.getContext(), i10);
            if (drawableA != null) {
                J.a(drawableA);
            }
            imageView.setImageDrawable(drawableA);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
