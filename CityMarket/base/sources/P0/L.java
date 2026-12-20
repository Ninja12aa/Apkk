package P0;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\rB9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LP0/L;", "T", "LP0/v0;", "LP0/n0;", "serializer", "Lkotlin/Function1;", "Ljava/io/File;", "LP0/V;", "coordinatorProducer", "Lkotlin/Function0;", "produceFile", "<init>", "(LP0/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "b", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class L<T> implements v0<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final b f5618d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f5619e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Object f5620f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final n0<T> f5621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<File, V> f5622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function0<File> f5623c;

    /* JADX INFO: compiled from: FileStorage.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ljava/io/File;", "it", "LP0/V;", "invoke", "(Ljava/io/File;)LP0/V;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<File, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5624a = new a();

        public a() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final V invoke(File file) {
            File file2 = file;
            Intrinsics.checkNotNullParameter(file2, "it");
            Intrinsics.checkNotNullParameter(file2, "file");
            String filePath = file2.getCanonicalFile().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(filePath, "file.canonicalFile.absolutePath");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return new t0(filePath);
        }
    }

    /* JADX INFO: compiled from: FileStorage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LP0/L$b;", "", "<init>", "()V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public L(@NotNull n0<T> serializer, @NotNull Function1<? super File, ? extends V> coordinatorProducer, @NotNull Function0<? extends File> produceFile) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinatorProducer, "coordinatorProducer");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        this.f5621a = serializer;
        this.f5622b = coordinatorProducer;
        this.f5623c = produceFile;
    }

    public /* synthetic */ L(n0 n0Var, Function1 function1, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n0Var, (i10 & 2) != 0 ? a.f5624a : function1, function0);
    }

    @Override // P0.v0
    @NotNull
    public final P a() throws IOException {
        File file = this.f5623c.invoke().getCanonicalFile();
        synchronized (f5620f) {
            String path = file.getAbsolutePath();
            LinkedHashSet linkedHashSet = f5619e;
            if (linkedHashSet.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            Intrinsics.checkNotNullExpressionValue(path, "path");
            linkedHashSet.add(path);
        }
        Intrinsics.checkNotNullExpressionValue(file, "file");
        return new P(file, this.f5621a, this.f5622b.invoke(file), new M(file));
    }
}
