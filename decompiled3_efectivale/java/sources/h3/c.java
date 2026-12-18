package h3;

import android.graphics.RectF;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class c {
    public abstract void a(e eVar, float f6, float f7, float f8);

    public void b(e eVar, float f6, float f7, RectF rectF, CornerSize cornerSize) {
        a(eVar, f6, f7, cornerSize.a(rectF));
    }
}
