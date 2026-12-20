package p253q;

import K0.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import p142j.a;

/* JADX INFO: renamed from: q.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatPopupWindow.java */
/* JADX INFO: loaded from: classes.dex */
public class C3173s extends PopupWindow {
    public C3173s(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet, i10, 0);
    }

    public C3173s(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    public final void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        d0 d0VarG = d0.g(context, attributeSet, a.f30506t, i10, i11);
        TypedArray typedArray = d0VarG.f34760b;
        if (typedArray.hasValue(2)) {
            g.c(this, typedArray.getBoolean(2, false));
        }
        setBackgroundDrawable(d0VarG.b(0));
        d0VarG.h();
    }
}
