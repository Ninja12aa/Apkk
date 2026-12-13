package i4;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: i4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0812b implements InterfaceC0813c {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0813c f12464a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12465b;

    public C0812b(float f9, InterfaceC0813c interfaceC0813c) {
        while (interfaceC0813c instanceof C0812b) {
            interfaceC0813c = ((C0812b) interfaceC0813c).f12464a;
            f9 += ((C0812b) interfaceC0813c).f12465b;
        }
        this.f12464a = interfaceC0813c;
        this.f12465b = f9;
    }

    @Override // i4.InterfaceC0813c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f12464a.a(rectF) + this.f12465b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0812b)) {
            return false;
        }
        C0812b c0812b = (C0812b) obj;
        return this.f12464a.equals(c0812b.f12464a) && this.f12465b == c0812b.f12465b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12464a, Float.valueOf(this.f12465b)});
    }
}
