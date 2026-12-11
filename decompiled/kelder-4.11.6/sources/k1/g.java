package k1;

import X2.AbstractC0334u4;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class g extends AbstractC0334u4 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10470a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10471b;

    /* renamed from: c, reason: collision with root package name */
    public final a f10472c;

    public g(Object value, int i5, a aVar) {
        l.f(value, "value");
        android.support.v4.media.session.a.p(i5, "verificationMode");
        this.f10470a = value;
        this.f10471b = i5;
        this.f10472c = aVar;
    }

    @Override // X2.AbstractC0334u4
    public final Object a() {
        return this.f10470a;
    }

    @Override // X2.AbstractC0334u4
    public final AbstractC0334u4 c(R4.l lVar, String str) {
        Object obj = this.f10470a;
        return ((Boolean) lVar.invoke(obj)).booleanValue() ? this : new f(obj, str, this.f10472c, this.f10471b);
    }
}
