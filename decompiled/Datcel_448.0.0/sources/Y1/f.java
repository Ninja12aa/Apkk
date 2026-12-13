package Y1;

import I7.l;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class f extends AbstractC1032b {

    /* renamed from: g, reason: collision with root package name */
    public final Object f7827g;

    /* renamed from: h, reason: collision with root package name */
    public final int f7828h;

    /* renamed from: i, reason: collision with root package name */
    public final a f7829i;

    public f(Object value, int i9, a aVar) {
        k.f(value, "value");
        h.e.m(i9, "verificationMode");
        this.f7827g = value;
        this.f7828h = i9;
        this.f7829i = aVar;
    }

    @Override // o4.AbstractC1032b
    public final AbstractC1032b S(String str, l lVar) {
        Object obj = this.f7827g;
        return ((Boolean) lVar.invoke(obj)).booleanValue() ? this : new e(obj, str, this.f7829i, this.f7828h);
    }

    @Override // o4.AbstractC1032b
    public final Object c() {
        return this.f7827g;
    }
}
