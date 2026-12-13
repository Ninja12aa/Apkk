package i4;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class h implements InterfaceC0813c {

    /* renamed from: a, reason: collision with root package name */
    public final float f12506a;

    public h(float f9) {
        this.f12506a = f9;
    }

    @Override // i4.InterfaceC0813c
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f12506a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f12506a == ((h) obj).f12506a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f12506a)});
    }
}
