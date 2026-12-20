package a4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.appcompat.app.a;
import p3.j;

/* loaded from: classes.dex */
public class d extends g {

    /* renamed from: a, reason: collision with root package name */
    private final Context f488a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.app.a f489b;

    /* renamed from: c, reason: collision with root package name */
    private final j f490c;

    public d(Context context, androidx.appcompat.app.a aVar, j jVar) {
        this.f488a = context;
        this.f489b = aVar;
        this.f490c = jVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y3.k0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(Drawable drawable) {
        androidx.appcompat.app.a aVar;
        int i10;
        if (drawable == null) {
            aVar = this.f489b;
            i10 = 8;
        } else {
            ImageView imageView = new ImageView(this.f488a);
            imageView.setImageDrawable(drawable);
            imageView.setAdjustViewBounds(true);
            a.C0010a c0010a = new a.C0010a(-2, -2);
            String k10 = this.f490c.k("application_bar_alignment");
            c0010a.f1029a = k10.equalsIgnoreCase("right") ? 8388629 : (k10.equalsIgnoreCase("center-space") || k10.equalsIgnoreCase("center-screen")) ? 17 : 8388627;
            this.f489b.v(imageView, c0010a);
            aVar = this.f489b;
            i10 = 16;
        }
        aVar.y(i10, 24);
    }
}
