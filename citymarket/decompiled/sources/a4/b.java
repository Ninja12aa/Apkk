package a4;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import x3.n;

/* loaded from: classes.dex */
public class b extends g {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.app.a f485a;

    /* renamed from: b, reason: collision with root package name */
    private final Activity f486b;

    public b(Activity activity, androidx.appcompat.app.a aVar) {
        this.f485a = aVar;
        this.f486b = activity;
    }

    private static boolean e() {
        return n.f() == 3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y3.k0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(Drawable drawable) {
        if (e() && this.f486b.isTaskRoot()) {
            return;
        }
        this.f485a.E(drawable);
    }
}
