package P0;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LP0/P;", "T", "LP0/w0;", "Ljava/io/File;", Constants.FILE, "LP0/n0;", "serializer", "LP0/V;", "coordinator", "Lkotlin/Function0;", "", "onClose", "<init>", "(Ljava/io/File;LP0/n0;LP0/V;Lkotlin/jvm/functions/Function0;)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class P<T> implements w0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final File f5639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final n0<T> f5640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final V f5641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f5642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f5643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Ce.d f5644f;

    public P(@NotNull File file, @NotNull n0<T> serializer, @NotNull V coordinator, @NotNull Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.f5639a = file;
        this.f5640b = serializer;
        this.f5641c = coordinator;
        this.f5642d = onClose;
        this.f5643e = new AtomicBoolean(false);
        this.f5644f = Ce.e.a();
    }

    @Override // P0.w0
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final V getF5641c() {
        return this.f5641c;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00df A[Catch: all -> 0x010f, IOException -> 0x0111, TRY_ENTER, TryCatch #2 {IOException -> 0x0111, blocks: (B:44:0x00df, B:46:0x00e5, B:49:0x00ee, B:50:0x010e, B:58:0x011c, B:65:0x0129, B:64:0x0126), top: B:79:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011c A[Catch: all -> 0x010f, IOException -> 0x0111, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x0111, blocks: (B:44:0x00df, B:46:0x00e5, B:49:0x00ee, B:50:0x010e, B:58:0x011c, B:65:0x0129, B:64:0x0126), top: B:79:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // P0.w0
    @Nullable
    public final Object c(@NotNull G g10, @NotNull p077ed.c cVar) throws IOException {
        O o10;
        File file;
        P<T> p10;
        Ce.a aVar;
        Function2 function2;
        S s10;
        Throwable th;
        S s11;
        File file2;
        P<T> p11;
        if (cVar instanceof O) {
            o10 = (O) cVar;
            int i10 = o10.f5638g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o10.f5638g = i10 - Integer.MIN_VALUE;
            } else {
                o10 = new O(this, cVar);
            }
        } else {
            o10 = new O(this, cVar);
        }
        Object obj = o10.f5636e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = o10.f5638g;
        try {
            try {
                try {
                    try {
                        if (i11 == 0) {
                            kotlin.q.b(obj);
                            if (this.f5643e.get()) {
                                throw new IllegalStateException("StorageConnection has already been disposed.");
                            }
                            File file3 = this.f5639a;
                            File parentFile = file3.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    throw new IOException("Unable to create parent directories of " + file3);
                                }
                            }
                            Ce.d dVar = this.f5644f;
                            o10.f5632a = this;
                            o10.f5633b = g10;
                            o10.f5634c = dVar;
                            o10.f5638g = 1;
                            if (dVar.a(o10, null) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            p10 = this;
                            aVar = dVar;
                            function2 = g10;
                        } else {
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                s11 = o10.f5635d;
                                File file4 = (File) o10.f5634c;
                                aVar = (Ce.a) o10.f5633b;
                                p11 = o10.f5632a;
                                try {
                                    kotlin.q.b(obj);
                                    file2 = file4;
                                    Unit unit = Unit.f31176a;
                                    try {
                                        s11.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists() && !I.a(file2, p11.f5639a)) {
                                        throw new IOException("Unable to rename " + file2 + " to " + p11.f5639a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                    Unit unit2 = Unit.f31176a;
                                    aVar.b(null);
                                    return Unit.f31176a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        s11.close();
                                    } catch (Throwable th4) {
                                        kotlin.e.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            Ce.a aVar2 = (Ce.a) o10.f5634c;
                            Function2 function3 = (Function2) o10.f5633b;
                            p10 = o10.f5632a;
                            kotlin.q.b(obj);
                            aVar = aVar2;
                            function2 = function3;
                        }
                        o10.f5632a = p10;
                        o10.f5633b = aVar;
                        o10.f5634c = file;
                        o10.f5635d = s10;
                        o10.f5638g = 2;
                        if (function2.invoke(s10, o10) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        file2 = file;
                        p11 = p10;
                        s11 = s10;
                        Unit unit3 = Unit.f31176a;
                        s11.close();
                        th = null;
                        if (th == null) {
                            throw th;
                        }
                        if (file2.exists()) {
                            throw new IOException("Unable to rename " + file2 + " to " + p11.f5639a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                        }
                        Unit unit4 = Unit.f31176a;
                        aVar.b(null);
                        return Unit.f31176a;
                    } catch (Throwable th5) {
                        th = th5;
                        s11 = s10;
                        s11.close();
                        throw th;
                    }
                    s10 = new S(file, p10.f5640b);
                } catch (IOException e10) {
                    e = e10;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(p10.f5639a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                aVar.b(null);
                throw th6;
            }
        } catch (IOException e11) {
            e = e11;
            file = coroutineSingletons;
        }
    }

    @Override // P0.InterfaceC0983c
    public final void close() {
        this.f5643e.set(true);
        this.f5642d.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a A[Catch: all -> 0x007b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x007b, blocks: (B:33:0x007a, B:42:0x008b, B:41:0x0088, B:38:0x0083), top: B:52:0x0020, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [P0.P] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [P0.N, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [P0.P] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [P0.P] */
    /* JADX WARN: Type inference failed for: r9v0, types: [P0.x0] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // P0.w0
    @Nullable
    public final Object e(@NotNull x0 x0Var, @NotNull p077ed.c cVar) throws Throwable {
        ?? n10;
        K k10;
        Throwable th;
        ?? r10;
        ?? r11;
        if (cVar instanceof N) {
            N n11 = (N) cVar;
            int i10 = n11.f5631f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n11.f5631f = i10 - Integer.MIN_VALUE;
                n10 = n11;
            } else {
                n10 = new N(this, cVar);
            }
        } else {
            n10 = new N(this, cVar);
        }
        Object obj = n10.f5629d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = n10.f5631f;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x0Var = n10.f5628c;
                k10 = n10.f5627b;
                n10 = n10.f5626a;
                try {
                    kotlin.q.b(obj);
                    r10 = n10;
                    r11 = x0Var;
                    try {
                        k10.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r11 != 0) {
                        r10.f5644f.b(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        k10.close();
                    } catch (Throwable th4) {
                        kotlin.e.a(th, th4);
                    }
                    throw th;
                }
            }
            kotlin.q.b(obj);
            if (this.f5643e.get()) {
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            boolean zF = this.f5644f.f(null);
            try {
                K k11 = new K(this.f5639a, this.f5640b);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zF);
                    n10.f5626a = this;
                    n10.f5627b = k11;
                    n10.f5628c = zF;
                    n10.f5631f = 1;
                    Object objA = x0Var.a(k11, boolValueOf, n10);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    r10 = this;
                    k10 = k11;
                    obj = objA;
                    r11 = zF;
                    k10.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r11 != 0) {
                        r10.f5644f.b(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    n10 = this;
                    k10 = k11;
                    th = th5;
                    x0Var = zF;
                    k10.close();
                    throw th;
                }
            } catch (Throwable th6) {
                n10 = this;
                th = th6;
                x0Var = zF;
                if (x0Var != 0) {
                    n10.f5644f.b(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (x0Var != 0) {
                n10.f5644f.b(null);
            }
            throw th;
        }
    }
}
