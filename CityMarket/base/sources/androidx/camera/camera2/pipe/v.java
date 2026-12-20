package androidx.camera.camera2.pipe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StreamGraph.kt */
/* JADX INFO: loaded from: classes.dex */
public interface v {
    @Nullable
    default k a(int i10) {
        Object next;
        Iterator<T> it = f().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((k) next).f13289a == i10) {
                return (k) next;
            }
        }
        next = null;
        return (k) next;
    }

    @NotNull
    ArrayList b();

    @NotNull
    List<p> c();

    @Nullable
    default s e(int i10) {
        Object next;
        Iterator it = b().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((s) next).p() == i10) {
                return (s) next;
            }
        }
        next = null;
        return (s) next;
    }

    @NotNull
    List<k> f();
}
