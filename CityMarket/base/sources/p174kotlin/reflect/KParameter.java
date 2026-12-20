package p174kotlin.reflect;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.reflect.jvm.internal.S0;

/* JADX INFO: compiled from: KParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface KParameter extends a {

    /* JADX INFO: compiled from: KParameter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/KParameter$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "INSTANCE", "CONTEXT", "EXTENSION_RECEIVER", "VALUE", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Kind {
        INSTANCE,
        CONTEXT,
        EXTENSION_RECEIVER,
        VALUE;

        private static final /* synthetic */ a $ENTRIES = b.a(values());

        @NotNull
        public static a<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    boolean b();

    @NotNull
    Kind f();

    @Nullable
    String getName();

    @NotNull
    S0 getType();

    int i();

    boolean m();
}
