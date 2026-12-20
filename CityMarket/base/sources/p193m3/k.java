package p193m3;

import W3.a;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultEmarsysDependencies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/emarsys/di/DefaultEmarsysDependencies;", "", "config", "Lcom/emarsys/config/EmarsysConfig;", "testComponent", "Lcom/emarsys/di/DefaultEmarsysComponent;", "<init>", "(Lcom/emarsys/config/EmarsysConfig;Lcom/emarsys/di/DefaultEmarsysComponent;)V", "component", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f33366a;

    public k(@NotNull p192m2.k config, @Nullable j emarsysComponent) {
        Intrinsics.checkNotNullParameter(config, "config");
        emarsysComponent = emarsysComponent == null ? new j(config) : emarsysComponent;
        this.f33366a = emarsysComponent;
        Intrinsics.checkNotNullParameter(emarsysComponent, "emarsysComponent");
        l.f33367c.getClass();
        l.a.f33369b = emarsysComponent;
        a.f8827b.getClass();
        a.C0119a.f8829b = emarsysComponent;
        p401z4.a.f38248d.getClass();
        p401z4.a.C0509a.f38250b = emarsysComponent;
        G2.a.f2408a.getClass();
        G2.a.C0032a.f2410b = emarsysComponent;
        ((j) m.a()).f33307f.f3391a.a(new RunnableC2457z(8, this, config));
    }

    public /* synthetic */ k(p192m2.k kVar, j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, (i10 & 2) != 0 ? null : jVar);
    }
}
