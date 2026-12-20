package p173ke;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p219nd.a;

/* JADX INFO: renamed from: ke.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2973a<K, V> implements Iterable<V>, a {

    /* JADX INFO: renamed from: ke.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static abstract class AbstractC0384a<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31106a;

        public AbstractC0384a(int i10) {
            this.f31106a = i10;
        }
    }

    @NotNull
    public abstract c<V> b();

    @NotNull
    public abstract o0.a c();

    public final boolean isEmpty() {
        return b().b() == 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<V> iterator() {
        return b().iterator();
    }
}
