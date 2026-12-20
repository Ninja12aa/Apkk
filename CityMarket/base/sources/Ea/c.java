package Ea;

import B.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: CrashRetention.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LEa/c;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f1692a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final d f1693b = new d(0, 0, 0, 0, null, 31, null);

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f1694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f1695b;

        public a(long j10, d dVar) {
            this.f1694a = j10;
            this.f1695b = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int i10;
            Ea.a aVar = (Ea.a) t11;
            c.f1692a.getClass();
            d dVar = this.f1695b;
            Long lA = c.a(aVar, dVar);
            int i11 = 3;
            long j10 = this.f1694a;
            if (lA == null || lA.longValue() - j10 <= dVar.f1702a) {
                Long lA2 = c.a(aVar, dVar);
                if (lA2 == null || j10 - lA2.longValue() <= dVar.f1702a) {
                    i10 = c.a(aVar, dVar) == null ? 2 : 3;
                } else {
                    i10 = 1;
                }
            } else {
                i10 = 0;
            }
            Integer numValueOf = Integer.valueOf(i10);
            Ea.a aVar2 = (Ea.a) t10;
            Long lA3 = c.a(aVar2, dVar);
            if (lA3 == null || lA3.longValue() - j10 <= dVar.f1702a) {
                Long lA4 = c.a(aVar2, dVar);
                if (lA4 != null && j10 - lA4.longValue() > dVar.f1702a) {
                    i11 = 1;
                } else if (c.a(aVar2, dVar) == null) {
                    i11 = 2;
                }
            } else {
                i11 = 0;
            }
            return p029bd.a.a(numValueOf, Integer.valueOf(i11));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f1697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f1698c;

        public b(Comparator comparator, d dVar, long j10) {
            this.f1696a = comparator;
            this.f1697b = dVar;
            this.f1698c = j10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f1696a.compare(t10, t11);
            if (iCompare != 0) {
                return iCompare;
            }
            c.f1692a.getClass();
            d dVar = this.f1697b;
            Long lA = c.a((Ea.a) t11, dVar);
            long j10 = this.f1698c;
            long jValueOf = lA != null ? Long.valueOf(p174kotlin.ranges.b.b(lA.longValue(), j10)) : Long.MIN_VALUE;
            Long lA2 = c.a((Ea.a) t10, dVar);
            return p029bd.a.a(jValueOf, lA2 != null ? Long.valueOf(p174kotlin.ranges.b.b(lA2.longValue(), j10)) : Long.MIN_VALUE);
        }
    }

    /* JADX INFO: renamed from: Ea.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class C0024c<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f1700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f1701c;

        public C0024c(Comparator comparator, d dVar, long j10) {
            this.f1699a = comparator;
            this.f1700b = dVar;
            this.f1701c = j10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f1699a.compare(t10, t11);
            if (iCompare != 0) {
                return iCompare;
            }
            c cVar = c.f1692a;
            String str = ((Ea.a) t11).f1687a;
            cVar.getClass();
            d dVar = this.f1700b;
            Long lE = c.e(str, dVar);
            long j10 = this.f1701c;
            long jValueOf = lE != null ? Long.valueOf(p174kotlin.ranges.b.b(lE.longValue(), j10)) : Long.MIN_VALUE;
            Long lE2 = c.e(((Ea.a) t10).f1687a, dVar);
            return p029bd.a.a(jValueOf, lE2 != null ? Long.valueOf(p174kotlin.ranges.b.b(lE2.longValue(), j10)) : Long.MIN_VALUE);
        }
    }

    private c() {
    }

    @Nullable
    public static Long a(@NotNull Ea.a entry, @NotNull d policy) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(policy, "policy");
        Long l9 = entry.f1688b;
        if (l9 != null) {
            if (l9.longValue() <= 0) {
                l9 = null;
            }
            if (l9 != null) {
                return l9;
            }
        }
        return e(entry.f1687a, policy);
    }

    @NotNull
    public static String b(@NotNull String label, @NotNull String path, @NotNull List entries, long j10, @NotNull d policy) {
        String str;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(policy, "policy");
        if (entries.isEmpty()) {
            return androidx.camera.camera2.pipe.internal.j.n("OneSignal: Crash storage inventory [", label, "] (", path, "): empty");
        }
        List list = entries;
        int i10 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = ((Ea.a) it.next()).f1687a;
                f1692a.getClass();
                if (c(str2, policy) && (i10 = i10 + 1) < 0) {
                    p.k();
                    throw null;
                }
            }
        }
        int size = entries.size() - i10;
        String strN = CollectionsKt.N(CollectionsKt.f0(list, 20), "; ", null, null, 0, new Ea.b(policy, j10), 30);
        if (entries.size() > 20) {
            str = " …(+" + (entries.size() - 20) + " more)";
        } else {
            str = "";
        }
        StringBuilder sbM = l.m("OneSignal: Crash storage inventory [", label, "] (", path, "): total=");
        sbM.append(entries.size());
        sbM.append(" otlp=");
        sbM.append(i10);
        sbM.append(" legacy=");
        sbM.append(size);
        sbM.append(" [");
        sbM.append(strN);
        sbM.append(']');
        sbM.append(str);
        return sbM.toString();
    }

    public static boolean c(@NotNull String name, @NotNull d policy) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(policy, "policy");
        return n.i(name, policy.f1706e, false);
    }

    public static boolean d(@NotNull List entries, @NotNull Set keepNames, @NotNull d policy) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(keepNames, "keepNames");
        Intrinsics.checkNotNullParameter(policy, "policy");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            String str = ((Ea.a) obj).f1687a;
            f1692a.getClass();
            if (c(str, policy)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!keepNames.contains(((Ea.a) obj2).f1687a)) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        long jMin = 0;
        while (it.hasNext()) {
            jMin += Math.min(((Ea.a) it.next()).f1689c, policy.f1705d);
        }
        return arrayList.size() <= policy.f1703b && jMin <= policy.f1704c;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    public static Long e(String str, d dVar) {
        Long lW;
        if (c(str, dVar)) {
            lW = StringsKt.W(StringsKt.T(str, '-'));
            return lW != null ? null : null;
        }
        if (n.i(str, dVar.f1706e + ".tmp", false)) {
            lW = StringsKt.W(StringsKt.T(str, '-'));
            if (lW != null || lW.longValue() <= 0) {
            }
        } else {
            lW = StringsKt.W(str);
            if (lW == null || lW.longValue() <= 0) {
                return null;
            }
        }
        return lW;
    }

    @NotNull
    public static List f(@NotNull List entries, long j10, @NotNull Set keepNames, @NotNull d policy) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(keepNames, "keepNames");
        Intrinsics.checkNotNullParameter(policy, "policy");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            String str = ((Ea.a) obj).f1687a;
            f1692a.getClass();
            if (c(str, policy)) {
                arrayList.add(obj);
            }
        }
        List<Ea.a> listE0 = CollectionsKt.e0(arrayList, new C0024c(new b(new a(j10, policy), policy, j10), policy, j10));
        HashSet hashSet = new HashSet();
        for (Ea.a aVar : listE0) {
            if (keepNames.contains(aVar.f1687a)) {
                hashSet.add(aVar.f1687a);
            }
        }
        long jMin = 0;
        for (Ea.a aVar2 : listE0) {
            if (!hashSet.contains(aVar2.f1687a)) {
                if (hashSet.size() >= policy.f1703b) {
                    break;
                }
                long j11 = aVar2.f1689c;
                long j12 = policy.f1705d;
                if (Math.min(j11, j12) + jMin <= policy.f1704c) {
                    hashSet.add(aVar2.f1687a);
                    jMin += Math.min(j11, j12);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listE0) {
            if (!hashSet.contains(((Ea.a) obj2).f1687a)) {
                arrayList2.add(obj2);
            }
        }
        return CollectionsKt.X(arrayList2);
    }

    @NotNull
    public static ArrayList g(@NotNull List entries, long j10, long j11, @NotNull d policy) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(policy, "policy");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            Ea.a aVar = (Ea.a) obj;
            f1692a.getClass();
            Long lA = a(aVar, policy);
            if (!c(aVar.f1687a, policy) && lA != null && j10 - lA.longValue() >= j11) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
