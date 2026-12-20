package p220ne;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DFS.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: Add missing generic type declarations: [N] */
    /* JADX INFO: compiled from: DFS.java */
    public static class a<N> extends AbstractC0428b<N, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f33733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean[] f33734b;

        public a(Function1 function1, boolean[] zArr) {
            this.f33733a = function1;
            this.f33734b = zArr;
        }

        @Override // ne.b.d
        public final Object a() {
            return Boolean.valueOf(this.f33734b[0]);
        }

        @Override // p220ne.b.AbstractC0428b, ne.b.d
        public final boolean c(N n10) {
            boolean zBooleanValue = ((Boolean) this.f33733a.invoke(n10)).booleanValue();
            boolean[] zArr = this.f33734b;
            if (zBooleanValue) {
                zArr[0] = true;
            }
            return !zArr[0];
        }
    }

    /* JADX INFO: renamed from: ne.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DFS.java */
    public static abstract class AbstractC0428b<N, R> implements d<N, R> {
        @Override // ne.b.d
        public void b(N n10) {
        }

        @Override // ne.b.d
        public boolean c(N n10) {
            return true;
        }
    }

    /* JADX INFO: compiled from: DFS.java */
    public interface c<N> {
        @NotNull
        Iterable<? extends N> a(N n10);
    }

    /* JADX INFO: compiled from: DFS.java */
    public interface d<N, R> {
        R a();

        void b(N n10);

        boolean c(N n10);
    }

    /* JADX INFO: compiled from: DFS.java */
    public static class e<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<N> f33735a;

        public e() {
            this(new HashSet());
        }

        public e(@NotNull Set<N> set) {
            if (set == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'visited' of kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet.<init> must not be null");
            }
            this.f33735a = set;
        }
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i10) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static Object b(@NotNull Collection collection, @NotNull c cVar, @NotNull AbstractC0428b abstractC0428b) {
        if (collection == null) {
            a(4);
            throw null;
        }
        if (cVar == null) {
            a(5);
            throw null;
        }
        e eVar = new e();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c(it.next(), cVar, eVar, abstractC0428b);
        }
        return abstractC0428b.a();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static void c(@NotNull Object obj, @NotNull c cVar, @NotNull e eVar, @NotNull AbstractC0428b abstractC0428b) {
        if (obj == null) {
            a(22);
            throw null;
        }
        if (cVar == null) {
            a(23);
            throw null;
        }
        if (eVar.f33735a.add((N) obj) && abstractC0428b.c(obj)) {
            Iterator it = cVar.a(obj).iterator();
            while (it.hasNext()) {
                c(it.next(), cVar, eVar, abstractC0428b);
            }
            abstractC0428b.b(obj);
        }
    }

    public static <N> Boolean d(@NotNull Collection<N> collection, @NotNull c<N> cVar, @NotNull Function1<N, Boolean> function1) {
        if (collection == null) {
            a(7);
            throw null;
        }
        if (cVar == null) {
            a(8);
            throw null;
        }
        if (function1 != null) {
            return (Boolean) b(collection, cVar, new a(function1, new boolean[1]));
        }
        a(9);
        throw null;
    }
}
