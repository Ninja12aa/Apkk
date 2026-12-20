package p173ke;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface f {

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a {
        @Nullable
        public static String a(@NotNull f fVar, @NotNull JavaMethodDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            if (fVar.a(functionDescriptor)) {
                return null;
            }
            return fVar.getDescription();
        }
    }

    boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor);

    @Nullable
    String b(@NotNull JavaMethodDescriptor javaMethodDescriptor);

    @NotNull
    String getDescription();
}
