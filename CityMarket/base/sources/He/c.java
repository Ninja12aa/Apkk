package He;

import Ie.Y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Decoding.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2909a = 0;

    /* JADX INFO: compiled from: Decoding.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LHe/c$a;", "", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f2910a = 0;

        static {
            new a();
        }

        private a() {
        }
    }

    static {
        int i10 = a.f2910a;
    }

    @NotNull
    Le.c b();

    void c(@NotNull Ge.f fVar);

    <T> T d(@NotNull Ge.f fVar, int i10, @NotNull Ee.a<? extends T> aVar, @Nullable T t10);

    char e(@NotNull Y y10, int i10);

    @Nullable
    <T> T g(@NotNull Ge.f fVar, int i10, @NotNull Ee.a<? extends T> aVar, @Nullable T t10);

    byte i(@NotNull Y y10, int i10);

    boolean j(@NotNull Y y10, int i10);

    @NotNull
    e k(@NotNull Y y10, int i10);

    int l(@NotNull Ge.f fVar);

    double m(@NotNull Y y10, int i10);

    long q(@NotNull Ge.f fVar, int i10);

    short s(@NotNull Y y10, int i10);

    float t(@NotNull Y y10, int i10);

    @NotNull
    String x(@NotNull Ge.f fVar, int i10);

    int z(@NotNull Ge.f fVar, int i10);
}
