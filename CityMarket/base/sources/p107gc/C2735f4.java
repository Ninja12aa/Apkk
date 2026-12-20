package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2735f4 implements InterfaceC2766l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2825v f28237a;

    public C2735f4(C2825v c2825v) {
        this.f28237a = c2825v;
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() {
        return new Z3(this.f28237a.c());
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
