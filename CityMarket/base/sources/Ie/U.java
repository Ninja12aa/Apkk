package Ie;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginExceptions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Ee.b[] f3280a = new Ee.b[0];

    public static final void a(int i10, int i11, @NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(descriptor.k(i13));
            }
            i12 >>>= 1;
        }
        throw new Ee.c(arrayList, descriptor.getF3283a());
    }
}
