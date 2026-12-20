package a4;

import android.graphics.drawable.Drawable;
import g4.k;

/* loaded from: classes.dex */
public class e extends g {

    /* renamed from: a, reason: collision with root package name */
    private final k f491a;

    public e(k kVar) {
        this.f491a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y3.k0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(Drawable drawable) {
        if (drawable != null) {
            this.f491a.setImageDrawable(drawable);
        }
    }
}
