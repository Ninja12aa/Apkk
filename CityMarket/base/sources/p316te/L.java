package p316te;

import Ae.b;
import org.jetbrains.annotations.NotNull;
import p395ye.D;
import p395ye.s;
import p395ye.t;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final O f36259a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String property;
        O o10;
        int i10 = D.f38070a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            b bVar = X.f36277a;
            C0 c10 = s.f38119a;
            o10 = ((c10.d1() instanceof t) || !(c10 instanceof O)) ? K.f36255j : (O) c10;
        } else {
            o10 = K.f36255j;
        }
        f36259a = o10;
    }
}
