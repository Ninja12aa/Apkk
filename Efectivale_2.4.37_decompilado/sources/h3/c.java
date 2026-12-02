package h3;

import android.graphics.RectF;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {
    public abstract void a(e eVar, float f6, float f7, float f8);

    public void b(e eVar, float f6, float f7, RectF rectF, CornerSize cornerSize) {
        a(eVar, f6, f7, cornerSize.a(rectF));
    }
}
