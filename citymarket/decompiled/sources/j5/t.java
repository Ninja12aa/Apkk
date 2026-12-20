package j5;

import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.genexus.android.core.controls.k1;
import u3.g0;

/* loaded from: classes.dex */
public final class t implements k1 {

    /* renamed from: a, reason: collision with root package name */
    private final int f29697a;

    public t(int i10) {
        this.f29697a = i10;
    }

    @Override // com.genexus.android.core.controls.k1
    public View a(Context context, k1.a aVar) {
        aa.k.f(context, "context");
        aa.k.f(aVar, "onFinishListener");
        ImageView imageView = new ImageView(context);
        try {
            e2.g j10 = e2.g.j(context, this.f29697a);
            aa.k.e(j10, "getFromResource(context, resourceId)");
            PictureDrawable pictureDrawable = new PictureDrawable(j10.n());
            imageView.setLayerType(1, null);
            imageView.setImageDrawable(pictureDrawable);
        } catch (e2.j e10) {
            g0.f34465j.w(e10);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        aVar.onFinish();
        return imageView;
    }
}
