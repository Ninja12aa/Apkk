package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2829v3 implements InterfaceC2823u3, InterfaceC2802r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2825v f28440b;

    public C2829v3(int i10, C2825v c2825v) {
        this.f28439a = i10;
        this.f28440b = c2825v;
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() {
        return new C2782n3(this.f28439a, this.f28440b.c());
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        try {
            return a();
        } catch (IOException e10) {
            throw new h5(e10.getMessage(), e10);
        }
    }
}
