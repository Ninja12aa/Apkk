package C0;

import java.io.File;

/* loaded from: classes.dex */
public final class W extends kotlin.jvm.internal.m implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public static final W f590S = new W(1);

    @Override // R4.l
    public final Object invoke(Object obj) {
        File it = (File) obj;
        kotlin.jvm.internal.l.f(it, "it");
        String absolutePath = it.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.l.e(absolutePath, "file.canonicalFile.absolutePath");
        return new A0(absolutePath);
    }
}
