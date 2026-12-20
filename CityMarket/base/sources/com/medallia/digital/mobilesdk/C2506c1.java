package com.medallia.digital.mobilesdk;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2506c1 extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<Q> f24594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AbstractC2500b1 f24595b;

    /* JADX WARN: Multi-variable type inference failed */
    public C2506c1(@NotNull List<? extends Q> nodes, @NotNull AbstractC2500b1 operator) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.f24594a = nodes;
        this.f24595b = operator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C2506c1 a(C2506c1 c2506c1, List list, AbstractC2500b1 abstractC2500b1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = c2506c1.f24594a;
        }
        if ((i10 & 2) != 0) {
            abstractC2500b1 = c2506c1.f24595b;
        }
        return c2506c1.a(list, abstractC2500b1);
    }

    @NotNull
    public final C2506c1 a(@NotNull List<? extends Q> nodes, @NotNull AbstractC2500b1 operator) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(operator, "operator");
        return new C2506c1(nodes, operator);
    }

    @NotNull
    public final List<Q> a() {
        return this.f24594a;
    }

    @Override // com.medallia.digital.mobilesdk.Q
    public void a(@NotNull F2 visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.a(this);
    }

    @NotNull
    public final AbstractC2500b1 b() {
        return this.f24595b;
    }

    @NotNull
    public final List<Q> c() {
        return this.f24594a;
    }

    @NotNull
    public final AbstractC2500b1 d() {
        return this.f24595b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2506c1)) {
            return false;
        }
        C2506c1 c2506c1 = (C2506c1) obj;
        return Intrinsics.a(this.f24594a, c2506c1.f24594a) && Intrinsics.a(this.f24595b, c2506c1.f24595b);
    }

    public int hashCode() {
        return this.f24595b.hashCode() + (this.f24594a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "GroupRuleNode(nodes=" + this.f24594a + ", operator=" + this.f24595b + ")";
    }
}
