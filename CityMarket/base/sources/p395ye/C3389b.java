package p395ye;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ye.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3389b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C f38082a = new C("CLOSED");

    @NotNull
    public static final <S extends z<S>> Object a(@NotNull S s10, long j10, @NotNull Function2<? super Long, ? super S, ? extends S> function2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (s10.f38128c >= j10 && !s10.d()) {
                return s10;
            }
            Object obj = AbstractC3390c.f38083a.get(s10);
            C c10 = f38082a;
            if (obj == c10) {
                return c10;
            }
            S sInvoke = (S) ((AbstractC3390c) obj);
            if (sInvoke == null) {
                sInvoke = function2.invoke(Long.valueOf(s10.f38128c + 1), s10);
                do {
                    atomicReferenceFieldUpdater = AbstractC3390c.f38083a;
                    if (atomicReferenceFieldUpdater.compareAndSet(s10, null, sInvoke)) {
                        if (s10.d()) {
                            s10.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(s10) == null);
            }
            s10 = (Object) sInvoke;
        }
    }
}
