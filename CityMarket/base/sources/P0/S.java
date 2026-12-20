package P0;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileOutputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LP0/S;", "T", "LP0/K;", "LP0/B0;", "Ljava/io/File;", Constants.FILE, "LP0/n0;", "serializer", "<init>", "(Ljava/io/File;LP0/n0;)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class S<T> extends K<T> implements B0<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(@NotNull File file, @NotNull n0<T> serializer) {
        super(file, serializer);
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // P0.B0
    @Nullable
    public final Object a(Object obj, @NotNull p077ed.c cVar) {
        Q q10;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (cVar instanceof Q) {
            q10 = (Q) cVar;
            int i10 = q10.f5649e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                q10.f5649e = i10 - Integer.MIN_VALUE;
            } else {
                q10 = new Q(this, cVar);
            }
        } else {
            q10 = new Q(this, cVar);
        }
        Object obj2 = q10.f5647c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = q10.f5649e;
        if (i11 == 0) {
            kotlin.q.b(obj2);
            if (this.f5617c.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.f5615a);
            try {
                n0<T> n0Var = this.f5616b;
                z0 z0Var = new z0(fileOutputStream3);
                q10.f5645a = fileOutputStream3;
                q10.f5646b = fileOutputStream3;
                q10.f5649e = 1;
                if (n0Var.c(obj, z0Var) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream2 = q10.f5646b;
            fileOutputStream = q10.f5645a;
            try {
                kotlin.q.b(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    p156jd.c.a(fileOutputStream, th);
                    throw th3;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        Unit unit = Unit.f31176a;
        p156jd.c.a(fileOutputStream, null);
        return Unit.f31176a;
    }
}
