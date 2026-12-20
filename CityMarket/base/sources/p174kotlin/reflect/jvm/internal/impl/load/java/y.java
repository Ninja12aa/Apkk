package p174kotlin.reflect.jvm.internal.impl.load.java;

import androidx.camera.camera2.pipe.internal.j;
import kotlin.KotlinVersion;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f31702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final c[] f31703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final J f31704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final z f31705d;

    static {
        c cVar = new c("org.jspecify.nullness");
        c cVar2 = new c("org.jspecify.annotations");
        f31702a = cVar2;
        c cVar3 = new c("io.reactivex.rxjava3.annotations");
        c cVar4 = new c("org.checkerframework.checker.nullness.compatqual");
        String str = cVar3.f32390a.f32394a;
        f31703b = new c[]{new c(j.l(str, ".Nullable")), new c(j.l(str, ".NonNull"))};
        c cVar5 = new c("org.jetbrains.annotations");
        z.f31706d.getClass();
        z zVar = z.f31707e;
        Pair pair = new Pair(cVar5, zVar);
        Pair pair2 = new Pair(new c("androidx.annotation"), zVar);
        Pair pair3 = new Pair(new c("android.support.annotation"), zVar);
        Pair pair4 = new Pair(new c("android.annotation"), zVar);
        Pair pair5 = new Pair(new c("com.android.annotations"), zVar);
        Pair pair6 = new Pair(new c("org.eclipse.jdt.annotation"), zVar);
        Pair pair7 = new Pair(new c("org.checkerframework.checker.nullness.qual"), zVar);
        Pair pair8 = new Pair(cVar4, zVar);
        Pair pair9 = new Pair(new c("javax.annotation"), zVar);
        Pair pair10 = new Pair(new c("edu.umd.cs.findbugs.annotations"), zVar);
        Pair pair11 = new Pair(new c("io.reactivex.annotations"), zVar);
        c cVar6 = new c("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Pair pair12 = new Pair(cVar6, new z(reportLevel, null, null, 4, null));
        Pair pair13 = new Pair(new c("androidx.annotation.RecentlyNonNull"), new z(reportLevel, null, null, 4, null));
        Pair pair14 = new Pair(new c("lombok"), zVar);
        KotlinVersion kotlinVersion = new KotlinVersion(2, 1);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        f31704c = new J(I.h(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(cVar, new z(reportLevel, kotlinVersion, reportLevel2)), new Pair(cVar2, new z(reportLevel, new KotlinVersion(2, 1), reportLevel2)), new Pair(cVar3, new z(reportLevel, new KotlinVersion(1, 8), reportLevel2))));
        f31705d = new z(reportLevel, null, null, 4, null);
    }
}
