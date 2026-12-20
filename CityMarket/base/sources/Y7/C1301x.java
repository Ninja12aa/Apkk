package Y7;

import A.C0520e;
import A.C0521f;
import android.content.Context;
import android.os.Process;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProcessDataManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LY7/x;", "LY7/w;", "Landroid/content/Context;", "appContext", "LY7/W;", "uuidGenerator", "<init>", "(Landroid/content/Context;LY7/W;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1301x implements InterfaceC1300w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f10085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f10086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f10088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f10089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10090f;

    public C1301x(@NotNull Context appContext, @NotNull W uuidGenerator) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.f10085a = appContext;
        this.f10086b = kotlin.m.b(new Ie.V(this, 2));
        this.f10087c = Process.myPid();
        this.f10088d = kotlin.m.b(new C0520e(uuidGenerator, 8));
        this.f10089e = kotlin.m.b(new C0521f(this, 5));
    }

    @Override // Y7.InterfaceC1300w
    public final void a() {
        this.f10090f = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Y7.InterfaceC1300w
    public final boolean b(@NotNull Map<String, C1299v> processDataMap) {
        Intrinsics.checkNotNullParameter(processDataMap, "processDataMap");
        if (this.f10090f) {
            return false;
        }
        A.f9908a.getClass();
        ArrayList<z> arrayListA = A.a(this.f10085a);
        ArrayList<Pair> arrayList = new ArrayList();
        for (z zVar : arrayListA) {
            C1299v c1299v = processDataMap.get(zVar.f10093a);
            Pair pair = c1299v != null ? new Pair(zVar, c1299v) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        if (!arrayList.isEmpty()) {
            for (Pair pair2 : arrayList) {
                z zVar2 = (z) pair2.f31174a;
                C1299v c1299v2 = (C1299v) pair2.f31175b;
                boolean zA = Intrinsics.a(c(), zVar2.f10093a);
                int i10 = zVar2.f10094b;
                if (zA) {
                    if (i10 == c1299v2.f10082a && Intrinsics.a(g(), c1299v2.f10083b)) {
                        return false;
                    }
                } else if (i10 == c1299v2.f10082a) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // Y7.InterfaceC1300w
    @NotNull
    public final String c() {
        return (String) this.f10086b.getValue();
    }

    @Override // Y7.InterfaceC1300w
    public final boolean d(@NotNull Map<String, C1299v> processDataMap) {
        Intrinsics.checkNotNullParameter(processDataMap, "processDataMap");
        C1299v c1299v = processDataMap.get(c());
        if (c1299v != null && c1299v.f10082a == this.f10087c) {
            return !Intrinsics.a(c1299v.f10083b, g());
        }
        return true;
    }

    @Override // Y7.InterfaceC1300w
    @NotNull
    public final Map<String, C1299v> e() {
        return f(p174kotlin.collections.I.f());
    }

    @Override // Y7.InterfaceC1300w
    @NotNull
    public final Map<String, C1299v> f(@Nullable Map<String, C1299v> map) {
        if (map != null) {
            LinkedHashMap linkedHashMapQ = p174kotlin.collections.I.q(map);
            linkedHashMapQ.put(c(), new C1299v(Process.myPid(), g()));
            Map<String, C1299v> mapO = p174kotlin.collections.I.o(linkedHashMapQ);
            if (mapO != null) {
                return mapO;
            }
        }
        return p174kotlin.collections.H.d(new Pair(c(), new C1299v(Process.myPid(), g())));
    }

    @NotNull
    public final String g() {
        Object value = this.f10088d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }
}
