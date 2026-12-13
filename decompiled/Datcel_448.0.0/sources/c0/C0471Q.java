package c0;

import java.io.File;

/* renamed from: c0.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0471Q extends kotlin.jvm.internal.l implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public static final C0471Q f9563a = new C0471Q(1);

    @Override // I7.l
    public final Object invoke(Object obj) {
        File it = (File) obj;
        kotlin.jvm.internal.k.f(it, "it");
        String absolutePath = it.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.k.e(absolutePath, "file.canonicalFile.absolutePath");
        return new C0493g0(absolutePath);
    }
}
