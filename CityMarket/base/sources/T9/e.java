package T9;

import Ca.t;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.M;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;
import p316te.X;

/* JADX INFO: compiled from: FileLogStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LT9/e;", "LCa/e;", "", "rootPath", "<init>", "(Ljava/lang/String;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e implements Ca.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f7984c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f7985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ea.d f7986b;

    /* JADX INFO: compiled from: FileLogStore.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LT9/e$a;", "", "<init>", "()V", "", "MAX_NAMES_LOGGED", "I", "", "TAG", "Ljava/lang/String;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FileLogStore.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LEa/a;", "it", "", "invoke", "(LEa/a;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Ea.a, CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f7987a = new b();

        public b() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final CharSequence invoke(Ea.a aVar) {
            Ea.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            return it.f1687a;
        }
    }

    static {
        new a(null);
    }

    public e(@NotNull String rootPath) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        this.f7985a = rootPath;
        Ea.c.f1692a.getClass();
        this.f7986b = Ea.c.f1693b;
    }

    public static final t e(e eVar, File file) {
        eVar.getClass();
        try {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return new t(name, p156jd.i.a(file));
        } catch (Throwable th) {
            S9.a.i("FileLogStore: failed to read " + file.getName() + ": " + th.getMessage(), null);
            return null;
        }
    }

    public static final Set f(e eVar, List entries, long j10) {
        Long lA;
        eVar.getClass();
        Ea.c.f1692a.getClass();
        Intrinsics.checkNotNullParameter(entries, "entries");
        Ea.d policy = eVar.f7986b;
        Intrinsics.checkNotNullParameter(policy, "policy");
        ArrayList<Ea.a> arrayList = new ArrayList();
        for (Object obj : entries) {
            Ea.a aVar = (Ea.a) obj;
            String str = aVar.f1687a;
            Ea.c.f1692a.getClass();
            if (Ea.c.c(str, policy)) {
                Long lA2 = Ea.c.a(aVar, policy);
                long j11 = policy.f1702a;
                if ((lA2 != null && j10 - lA2.longValue() > j11) || ((lA = Ea.c.a(aVar, policy)) != null && lA.longValue() - j10 > j11)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return EmptySet.f31178a;
        }
        int i10 = 0;
        for (Ea.a aVar2 : arrayList) {
            if (new File(eVar.i(), aVar2.f1687a).delete()) {
                i10++;
            } else {
                S9.a.i("FileLogStore: failed to reclaim expired record " + aVar2.f1687a, null);
            }
        }
        S9.a.d("FileLogStore: reclaimed " + i10 + '/' + arrayList.size() + " expired record(s) in " + eVar.i().getPath() + ": " + CollectionsKt.N(CollectionsKt.f0(arrayList, 10), ", ", null, null, 0, i.f7994a, 30), null);
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((Ea.a) it.next()).f1687a);
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Set, kotlin.collections.B] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashSet] */
    public static final Set g(e eVar, ArrayList arrayList, long j10) {
        eVar.getClass();
        Ea.c cVar = Ea.c.f1692a;
        ?? hashSet = EmptySet.f31178a;
        cVar.getClass();
        List<Ea.a> listF = Ea.c.f(arrayList, j10, hashSet, eVar.f7986b);
        if (!listF.isEmpty()) {
            int i10 = 0;
            for (Ea.a aVar : listF) {
                if (new File(eVar.i(), aVar.f1687a).delete()) {
                    i10++;
                } else {
                    S9.a.i("FileLogStore: failed to evict over-cap record " + aVar.f1687a, null);
                }
            }
            StringBuilder sb2 = new StringBuilder("FileLogStore: evicted ");
            sb2.append(i10);
            sb2.append('/');
            sb2.append(listF.size());
            sb2.append(" over-cap record(s) in ");
            sb2.append(eVar.i().getPath());
            sb2.append(": ");
            List list = listF;
            sb2.append(CollectionsKt.N(CollectionsKt.f0(list, 10), ", ", null, null, 0, j.f7995a, 30));
            S9.a.d(sb2.toString(), null);
            hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(((Ea.a) it.next()).f1687a);
            }
        }
        return hashSet;
    }

    public static List j(File file) {
        File[] fileArrListFiles = file.listFiles();
        ArrayList arrayList = null;
        if (fileArrListFiles != null) {
            ArrayList<File> arrayList2 = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList2.add(file2);
                }
            }
            ArrayList arrayList3 = new ArrayList(p174kotlin.collections.q.m(arrayList2, 10));
            for (File file3 : arrayList2) {
                String name = file3.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                long jLastModified = file3.lastModified();
                Long lValueOf = Long.valueOf(jLastModified);
                if (jLastModified <= 0) {
                    lValueOf = null;
                }
                arrayList3.add(new Ea.a(name, lValueOf, file3.length()));
            }
            arrayList = arrayList3;
        }
        return arrayList == null ? EmptyList.f31207a : arrayList;
    }

    @Override // Ca.e
    @Nullable
    public final Object a(@NotNull String str, @NotNull Ea.h hVar) {
        Ae.b bVar = X.f36277a;
        Object objH = C3279g.h(Ae.a.f186c, new f(this, str, null), hVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    @Override // Ca.e
    @Nullable
    public final Object b(long j10, @NotNull Ea.g gVar) {
        Ae.b bVar = X.f36277a;
        return C3279g.h(Ae.a.f186c, new g(this, j10, null), gVar);
    }

    @Override // Ca.e
    public final boolean c(@NotNull byte[] bytes) {
        Ea.d dVar = this.f7986b;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        try {
            long length = bytes.length;
            long j10 = dVar.f1705d;
            String str = dVar.f1706e;
            if (length > j10) {
                Log.w("OneSignal", "FileLogStore: refusing record of " + bytes.length + " bytes, over the " + dVar.f1705d + "-byte limit");
                return false;
            }
            File fileI = i();
            if (!fileI.exists()) {
                fileI.mkdirs();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(System.currentTimeMillis());
            sb2.append('-');
            sb2.append(UUID.randomUUID());
            String string = sb2.toString();
            File file = new File(fileI, string + str);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(str + ".tmp");
            File file2 = new File(fileI, sb3.toString());
            p156jd.i.c(file2, bytes);
            if (!file2.renameTo(file)) {
                p156jd.i.c(file, bytes);
                file2.delete();
            }
            Log.i("OneSignal", "FileLogStore: saved name=" + file.getName() + " bytes=" + bytes.length + " dir=" + fileI.getPath());
            h(fileI, M.b(file.getName()));
            return true;
        } catch (Throwable th) {
            Log.w("OneSignal", "FileLogStore: save failed: " + th.getMessage());
            return false;
        }
    }

    @Override // Ca.e
    @Nullable
    public final Object d(long j10, @NotNull Ea.h hVar) {
        Ae.b bVar = X.f36277a;
        return C3279g.h(Ae.a.f186c, new h(this, j10, null), hVar);
    }

    public final void h(File file, Set<String> set) {
        Ea.d dVar = this.f7986b;
        try {
            List listJ = j(file);
            Ea.c.f1692a.getClass();
            if (Ea.c.d(listJ, set, dVar)) {
                return;
            }
            List listF = Ea.c.f(listJ, System.currentTimeMillis(), set, dVar);
            if (listF.isEmpty()) {
                return;
            }
            Iterator it = listF.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (new File(file, ((Ea.a) it.next()).f1687a).delete()) {
                    i10++;
                }
            }
            Log.i("OneSignal", "FileLogStore: evicted " + i10 + '/' + listF.size() + " over-cap record(s) in " + file.getPath() + ": " + CollectionsKt.N(CollectionsKt.f0(listF, 10), ", ", null, null, 0, b.f7987a, 30));
        } catch (Throwable th) {
            Log.w("OneSignal", "FileLogStore: cap enforcement failed: " + th.getMessage());
        }
    }

    public final File i() {
        return new File(this.f7985a);
    }
}
