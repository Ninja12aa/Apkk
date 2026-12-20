package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.Y;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r0 extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f32832b = new a(null);

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static q0 b(a aVar, Map map) {
            aVar.getClass();
            Intrinsics.checkNotNullParameter(map, "map");
            return new q0(map, false);
        }

        @NotNull
        public final z0 a(@NotNull p0 typeConstructor, @NotNull List<? extends w0> arguments) {
            Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            List<Y> parameters = typeConstructor.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            Y y10 = (Y) CollectionsKt.Q(parameters);
            if (y10 == null || !y10.o0()) {
                return new K(parameters, arguments);
            }
            List<Y> parameters2 = typeConstructor.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
            List<Y> list = parameters2;
            ArrayList arrayList = new ArrayList(q.m(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Y) it.next()).k());
            }
            return b(this, I.n(CollectionsKt.n0(arrayList, arguments)));
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    @Nullable
    public final w0 e(@NotNull P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return h(key.M0());
    }

    @Nullable
    public abstract w0 h(@NotNull p0 p0Var);
}
