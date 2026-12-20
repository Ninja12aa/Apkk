package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2742h implements InterfaceC2766l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2825v f28244a;

    public C2742h(C2825v c2825v) {
        this.f28244a = c2825v;
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() {
        return new C2706b(this.f28244a.c());
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        try {
            return a();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
