package x1;

import java.util.List;

/* loaded from: classes.dex */
public final class C implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ I4.m f12405S;

    public C(I4.m mVar) {
        this.f12405S = mVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        List granted = (List) obj;
        kotlin.jvm.internal.l.f(granted, "granted");
        kotlin.jvm.internal.l.f((List) obj2, "<unused var>");
        this.f12405S.resumeWith(granted);
        return F4.p.f1660a;
    }
}
