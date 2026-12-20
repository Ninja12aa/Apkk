package androidx.work;

import android.net.Uri;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Constraints.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015B]\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/work/c;", "", "Landroidx/work/NetworkType;", "requiredNetworkType", "", "requiresCharging", "requiresDeviceIdle", "requiresBatteryNotLow", "requiresStorageNotLow", "", "contentTriggerUpdateDelayMillis", "contentTriggerMaxDelayMillis", "", "Landroidx/work/c$c;", "contentUriTriggers", "<init>", "(Landroidx/work/NetworkType;ZZZZJJLjava/util/Set;)V", "other", "(Landroidx/work/c;)V", "a", "b", "c", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final c f16060i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final NetworkType f16061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f16064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f16065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f16067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Set<C0203c> f16068h;

    /* JADX INFO: compiled from: Constraints.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/c$a;", "", "<init>", "()V", "Landroidx/work/c;", "constraints", "(Landroidx/work/c;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f16069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public NetworkType f16071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f16072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f16073e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f16074f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f16075g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final LinkedHashSet f16076h;

        public a() {
            this.f16071c = NetworkType.NOT_REQUIRED;
            this.f16074f = -1L;
            this.f16075g = -1L;
            this.f16076h = new LinkedHashSet();
        }

        public a(@NotNull c constraints) {
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            this.f16071c = NetworkType.NOT_REQUIRED;
            this.f16074f = -1L;
            this.f16075g = -1L;
            this.f16076h = new LinkedHashSet();
            this.f16069a = constraints.f16062b;
            this.f16070b = constraints.f16063c;
            this.f16071c = constraints.f16061a;
            this.f16072d = constraints.f16064d;
            this.f16073e = constraints.f16065e;
            this.f16074f = constraints.f16066f;
            this.f16075g = constraints.f16067g;
            this.f16076h = CollectionsKt.k0(constraints.f16068h);
        }
    }

    /* JADX INFO: compiled from: Constraints.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/c$b;", "", "<init>", "()V", "Landroidx/work/c;", "NONE", "Landroidx/work/c;", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.work.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Constraints.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/c$c;", "", "Landroid/net/Uri;", "uri", "", "isTriggeredForDescendants", "<init>", "(Landroid/net/Uri;Z)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class C0203c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Uri f16077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16078b;

        public C0203c(@NotNull Uri uri, boolean z10) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f16077a = uri;
            this.f16078b = z10;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!C0203c.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            C0203c c0203c = (C0203c) obj;
            return Intrinsics.a(this.f16077a, c0203c.f16077a) && this.f16078b == c0203c.f16078b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f16078b) + (this.f16077a.hashCode() * 31);
        }
    }

    static {
        new b(null);
        f16060i = new c(null, false, false, false, false, 0L, 0L, null, C2606t1.f25309c, null);
    }

    public c() {
        this(null, false, false, false, false, 0L, 0L, null, C2606t1.f25309c, null);
    }

    public c(@NotNull NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, @NotNull Set<C0203c> contentUriTriggers) {
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.f16061a = requiredNetworkType;
        this.f16062b = z10;
        this.f16063c = z11;
        this.f16064d = z12;
        this.f16065e = z13;
        this.f16066f = j10;
        this.f16067g = j11;
        this.f16068h = contentUriTriggers;
    }

    public c(NetworkType networkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? NetworkType.NOT_REQUIRED : networkType, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) == 0 ? z13 : false, (i10 & 32) != 0 ? -1L : j10, (i10 & 64) == 0 ? j11 : -1L, (i10 & 128) != 0 ? EmptySet.f31178a : set);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(@NotNull c other) {
        Intrinsics.checkNotNullParameter(other, "other");
        boolean z10 = other.f16062b;
        boolean z11 = other.f16063c;
        this(other.f16061a, z10, z11, other.f16064d, other.f16065e, other.f16066f, other.f16067g, other.f16068h);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !c.class.equals(obj.getClass())) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f16062b == cVar.f16062b && this.f16063c == cVar.f16063c && this.f16064d == cVar.f16064d && this.f16065e == cVar.f16065e && this.f16066f == cVar.f16066f && this.f16067g == cVar.f16067g && this.f16061a == cVar.f16061a) {
            return Intrinsics.a(this.f16068h, cVar.f16068h);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.f16061a.hashCode() * 31) + (this.f16062b ? 1 : 0)) * 31) + (this.f16063c ? 1 : 0)) * 31) + (this.f16064d ? 1 : 0)) * 31) + (this.f16065e ? 1 : 0)) * 31;
        long j10 = this.f16066f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f16067g;
        return this.f16068h.hashCode() + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
    }
}
