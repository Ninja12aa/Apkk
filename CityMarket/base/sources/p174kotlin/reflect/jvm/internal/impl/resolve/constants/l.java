package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import org.jetbrains.annotations.NotNull;
import p093fe.i;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l extends g<Unit> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f32647b = new a(null);

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class b extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f32648c;

        public b(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.f32648c = message;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
        public final P a(InterfaceC3385x module) {
            Intrinsics.checkNotNullParameter(module, "module");
            return i.c(ErrorTypeKind.ERROR_CONSTANT_VALUE, this.f32648c);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
        @NotNull
        public final String toString() {
            return this.f32648c;
        }
    }

    public l() {
        super(Unit.f31176a);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final Unit b() {
        throw new UnsupportedOperationException();
    }
}
