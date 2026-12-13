package c5;

import e5.s;

/* renamed from: c5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0537f implements Q4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f9843a;

    public C0537f(s sVar) {
        this.f9843a = sVar;
    }

    @Override // Q4.f
    public final void a(boolean z8) {
        s sVar = this.f9843a;
        if (z8) {
            sVar.c("app_in_background");
        } else {
            sVar.h("app_in_background");
        }
    }
}
