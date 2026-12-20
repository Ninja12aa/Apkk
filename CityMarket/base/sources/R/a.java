package R;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: AsyncFunction.java */
/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface a<I, O> {
    ListenableFuture<O> apply(I i10);
}
