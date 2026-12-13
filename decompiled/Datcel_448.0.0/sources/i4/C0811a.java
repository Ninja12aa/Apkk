package i4;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: i4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0811a implements InterfaceC0813c {

    /* renamed from: a, reason: collision with root package name */
    public final float f12463a;

    public C0811a(float f9) {
        this.f12463a = f9;
    }

    @Override // i4.InterfaceC0813c
    public final float a(RectF rectF) {
        return this.f12463a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0811a) && this.f12463a == ((C0811a) obj).f12463a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f12463a)});
    }
}
