package p107gc;

import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class C2787o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J2 f28361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b5 f28362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b5 f28363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b5 f28364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b5 f28365e;

    public C2787o2(J2 j10, b5 b5Var, b5 b5Var2, b5 b5Var3, b5 b5Var4) {
        this.f28361a = j10;
        this.f28362b = b5Var;
        this.f28363c = b5Var2;
        if (b5Var3 == null) {
            throw new IllegalArgumentException("The cipher text must not be null");
        }
        this.f28364d = b5Var3;
        this.f28365e = b5Var4;
    }
}
