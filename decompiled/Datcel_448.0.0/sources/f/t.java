package f;

import O6.C0207h;

/* loaded from: classes.dex */
public final class t implements b {

    /* renamed from: a, reason: collision with root package name */
    public final C0207h f11905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f11906b;

    public t(v vVar, C0207h onBackPressedCallback) {
        kotlin.jvm.internal.k.f(onBackPressedCallback, "onBackPressedCallback");
        this.f11906b = vVar;
        this.f11905a = onBackPressedCallback;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [I7.a, kotlin.jvm.internal.i] */
    @Override // f.b
    public final void cancel() {
        v vVar = this.f11906b;
        y7.e eVar = vVar.f11909b;
        C0207h c0207h = this.f11905a;
        eVar.remove(c0207h);
        if (kotlin.jvm.internal.k.a(vVar.f11910c, c0207h)) {
            c0207h.a();
            vVar.f11910c = null;
        }
        c0207h.f5088b.remove(this);
        ?? r02 = c0207h.f5089c;
        if (r02 != 0) {
            r02.invoke();
        }
        c0207h.f5089c = null;
    }
}
