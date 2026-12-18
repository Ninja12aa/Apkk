package h3;

import android.graphics.RectF;
import com.google.android.material.shape.CornerSize;
import java.util.Arrays;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b implements CornerSize {

    /* renamed from: a, reason: collision with root package name */
    private final CornerSize f11951a;

    /* renamed from: b, reason: collision with root package name */
    private final float f11952b;

    public b(float f6, CornerSize cornerSize) {
        while (cornerSize instanceof b) {
            cornerSize = ((b) cornerSize).f11951a;
            f6 += ((b) cornerSize).f11952b;
        }
        this.f11951a = cornerSize;
        this.f11952b = f6;
    }

    @Override // com.google.android.material.shape.CornerSize
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f11951a.a(rectF) + this.f11952b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f11951a.equals(bVar.f11951a) && this.f11952b == bVar.f11952b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11951a, Float.valueOf(this.f11952b)});
    }
}
