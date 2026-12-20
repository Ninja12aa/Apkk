package a4;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.genexus.android.core.controls.w;
import p3.j;

/* loaded from: classes.dex */
public class f extends g {

    /* renamed from: a, reason: collision with root package name */
    private final View f492a;

    /* renamed from: b, reason: collision with root package name */
    private final j f493b;

    public f(View view, j jVar) {
        this.f492a = view;
        this.f493b = jVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y3.k0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(Drawable drawable) {
        if (drawable != null) {
            if (this.f493b != null) {
                w wVar = new w();
                wVar.c(this.f492a.getContext(), this.f493b, false, null, null);
                wVar.a(drawable);
                drawable = wVar;
            }
            this.f492a.setBackground(drawable);
        }
    }
}
