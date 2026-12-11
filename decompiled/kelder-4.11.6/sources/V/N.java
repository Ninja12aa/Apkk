package V;

import D.InterfaceC0105s0;
import X2.AbstractC0294o;

/* loaded from: classes.dex */
public final class N implements InterfaceC0105s0 {

    /* renamed from: a, reason: collision with root package name */
    public D.C f3295a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3296b;

    @Override // D.InterfaceC0105s0
    public final void a(Object obj) {
        v0.e.g(AbstractC0294o.b(), "SourceStreamRequirementObserver can be updated from main thread only");
        boolean equals = Boolean.TRUE.equals((Boolean) obj);
        if (this.f3296b == equals) {
            return;
        }
        this.f3296b = equals;
        D.C c6 = this.f3295a;
        if (c6 == null) {
            B5.a.b("VideoCapture", "SourceStreamRequirementObserver#isSourceStreamRequired: Received new data despite being closed already");
        } else if (equals) {
            c6.m();
        } else {
            c6.c();
        }
    }

    public final void b() {
        v0.e.g(AbstractC0294o.b(), "SourceStreamRequirementObserver can be closed from main thread only");
        B5.a.b("VideoCapture", "SourceStreamRequirementObserver#close: mIsSourceStreamRequired = " + this.f3296b);
        D.C c6 = this.f3295a;
        if (c6 == null) {
            B5.a.b("VideoCapture", "SourceStreamRequirementObserver#close: Already closed!");
            return;
        }
        if (this.f3296b) {
            this.f3296b = false;
            if (c6 != null) {
                c6.c();
            } else {
                B5.a.b("VideoCapture", "SourceStreamRequirementObserver#isSourceStreamRequired: Received new data despite being closed already");
            }
        }
        this.f3295a = null;
    }

    @Override // D.InterfaceC0105s0
    public final void onError(Throwable th) {
        B5.a.i("VideoCapture", "SourceStreamRequirementObserver#onError", th);
    }
}
