package p409zd;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyIterator;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface g extends Iterable<c>, p219nd.a {

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    @NotNull
    public static final a f38359k3 = a.f38360a;

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f38360a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0515a f38361b = new C0515a();

        /* JADX INFO: renamed from: zd.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Annotations.kt */
        public static final class C0515a implements g {
            @Override // p409zd.g
            public final boolean M0(c cVar) {
                return b.b(this, cVar);
            }

            @Override // p409zd.g
            public final c a(c fqName) {
                Intrinsics.checkNotNullParameter(fqName, "fqName");
                return null;
            }

            @Override // p409zd.g
            public final boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public final Iterator<c> iterator() {
                EmptyList.f31207a.getClass();
                return EmptyIterator.f31206a;
            }

            public final String toString() {
                return "EMPTY";
            }
        }

        private a() {
        }

        @NotNull
        public static g a(@NotNull List annotations) {
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            return annotations.isEmpty() ? f38361b : new h(annotations);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class b {
        @Nullable
        public static c a(@NotNull g gVar, @NotNull c fqName) {
            c next;
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Iterator<c> it = gVar.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.a(next.d(), fqName)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public static boolean b(@NotNull g gVar, @NotNull c fqName) {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            return gVar.a(fqName) != null;
        }
    }

    boolean M0(@NotNull c cVar);

    @Nullable
    c a(@NotNull c cVar);

    boolean isEmpty();
}
