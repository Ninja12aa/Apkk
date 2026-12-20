package p174kotlin.reflect.jvm.internal.impl.builtins.functions;

import org.jetbrains.annotations.NotNull;
import p092fd.b;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FunctionClassKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum FunctionClassKind {
    Function,
    SuspendFunction,
    KFunction,
    KSuspendFunction,
    UNKNOWN;

    private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: FunctionClassKind.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
