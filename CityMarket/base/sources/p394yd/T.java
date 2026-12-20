package p394yd;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SourceElement.java */
/* JADX INFO: loaded from: classes3.dex */
public interface T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f38018a = new a();

    /* JADX INFO: compiled from: SourceElement.java */
    public static class a implements T {
        @Override // p394yd.T
        @NotNull
        public final U.a a() {
            U.a aVar = U.f38019a;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1.getContainingFile must not return null");
        }

        public final String toString() {
            return "NO_SOURCE";
        }
    }

    @NotNull
    U.a a();
}
