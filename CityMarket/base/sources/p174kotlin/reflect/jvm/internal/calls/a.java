package p174kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;
import p347vd.g;

/* JADX INFO: compiled from: Caller.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface a<M extends Member> {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Caller.kt */
    public static final class C0386a {
        public static <M extends Member> void a(@NotNull a<? extends M> aVar, @NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            if (g.a(aVar) == args.length) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("Callable expects ");
            sb2.append(g.a(aVar));
            sb2.append(" arguments, but ");
            throw new IllegalArgumentException(h.g(sb2, args.length, " were provided."));
        }
    }

    @NotNull
    List<Type> a();

    M b();

    boolean c();

    @Nullable
    Object call(@NotNull Object[] objArr);

    @NotNull
    Type getReturnType();
}
