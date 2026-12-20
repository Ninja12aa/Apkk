package P0;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LP0/K;", "T", "LP0/k0;", "Ljava/io/File;", Constants.FILE, "LP0/n0;", "serializer", "<init>", "(Ljava/io/File;LP0/n0;)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class K<T> implements k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final File f5615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final n0<T> f5616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f5617c;

    public K(@NotNull File file, @NotNull n0<T> serializer) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f5615a = file;
        this.f5616b = serializer;
        this.f5617c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [P0.K] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [P0.K, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [P0.K] */
    public static Object f(K k10, p077ed.c cVar) {
        J j10;
        Throwable th;
        Closeable closeable;
        FileInputStream fileInputStream;
        Throwable th2;
        if (cVar instanceof J) {
            j10 = (J) cVar;
            int i10 = j10.f5614e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                j10.f5614e = i10 - Integer.MIN_VALUE;
            } else {
                j10 = new J(k10, cVar);
            }
        } else {
            j10 = new J(k10, cVar);
        }
        Object obj = j10.f5612c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r10 = j10.f5614e;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    fileInputStream = j10.f5611b;
                    r10 = (K) j10.f5610a;
                    try {
                        kotlin.q.b(obj);
                        p156jd.c.a(fileInputStream, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            p156jd.c.a(fileInputStream, th2);
                            throw th4;
                        }
                    }
                }
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) j10.f5610a;
                try {
                    kotlin.q.b(obj);
                    p156jd.c.a(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        p156jd.c.a(closeable, th);
                        throw th6;
                    }
                }
            }
            kotlin.q.b(obj);
            if (k10.f5617c.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(k10.f5615a);
                try {
                    n0<T> n0Var = k10.f5616b;
                    j10.f5610a = k10;
                    j10.f5611b = fileInputStream2;
                    j10.f5614e = 1;
                    Object objB = n0Var.b(fileInputStream2);
                    if (objB == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    fileInputStream = fileInputStream2;
                    obj = objB;
                    p156jd.c.a(fileInputStream, null);
                    return obj;
                } catch (Throwable th7) {
                    r10 = k10;
                    fileInputStream = fileInputStream2;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                boolean zExists = k10.f5615a.exists();
                n0<T> n0Var2 = k10.f5616b;
                if (!zExists) {
                    return n0Var2.a();
                }
                FileInputStream fileInputStream3 = new FileInputStream(k10.f5615a);
                try {
                    j10.f5610a = fileInputStream3;
                    j10.f5611b = null;
                    j10.f5614e = 2;
                    Object objB2 = n0Var2.b(fileInputStream3);
                    if (objB2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objB2;
                    closeable = fileInputStream3;
                    p156jd.c.a(closeable, null);
                    return obj;
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream3;
                    throw th;
                }
            }
        } catch (FileNotFoundException unused2) {
            k10 = r10;
        }
    }

    @Override // P0.InterfaceC0983c
    public final void close() {
        this.f5617c.set(true);
    }

    @Override // P0.k0
    @Nullable
    public final Object d(@NotNull x0 x0Var) {
        return f(this, x0Var);
    }
}
