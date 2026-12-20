package p395ye;

import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import org.jetbrains.annotations.NotNull;
import p252pe.p;
import p252pe.t;
import p316te.D;
import p332ue.b;

/* JADX INFO: renamed from: ye.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3392e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Collection<D> f38086a;

    static {
        try {
            f38086a = t.m(p.a(Arrays.asList(new b()).iterator()));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
