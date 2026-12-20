package p046ce;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p394yd.InterfaceC3364b;

/* JADX INFO: renamed from: ce.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ErrorReporter.java */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1522v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16842a = new a();

    /* JADX INFO: renamed from: ce.v$a */
    /* JADX INFO: compiled from: ErrorReporter.java */
    public static class a implements InterfaceC1522v {
        public static /* synthetic */ void c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i10 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p046ce.InterfaceC1522v
        public final void a(@NotNull InterfaceC3364b interfaceC3364b, @NotNull ArrayList arrayList) {
            if (interfaceC3364b != null) {
                return;
            }
            c(0);
            throw null;
        }

        @Override // p046ce.InterfaceC1522v
        public final void b(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor != null) {
                return;
            }
            c(2);
            throw null;
        }
    }

    void a(@NotNull InterfaceC3364b interfaceC3364b, @NotNull ArrayList arrayList);

    void b(@NotNull CallableMemberDescriptor callableMemberDescriptor);
}
