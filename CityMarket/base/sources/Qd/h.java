package Qd;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement;
import p174kotlin.reflect.jvm.internal.impl.metadata.l;

/* JADX INFO: compiled from: VersionRequirement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f6409b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final h f6410c = new h(EmptyList.f31207a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<ProtoBuf$VersionRequirement> f6411a;

    /* JADX INFO: compiled from: VersionRequirement.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static h a(@NotNull l table) {
            Intrinsics.checkNotNullParameter(table, "table");
            if (table.f32376b.size() == 0) {
                return h.f6410c;
            }
            List<ProtoBuf$VersionRequirement> list = table.f32376b;
            Intrinsics.checkNotNullExpressionValue(list, "getRequirementList(...)");
            return new h(list, null);
        }
    }

    private h(List<ProtoBuf$VersionRequirement> list) {
        this.f6411a = list;
    }

    public /* synthetic */ h(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }
}
