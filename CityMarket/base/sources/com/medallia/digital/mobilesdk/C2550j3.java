package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2550j3 extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final AbstractC2553k0<?> f24954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AbstractC2553k0<?> f24955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final AbstractC2556k3 f24956c;

    public C2550j3(@NotNull AbstractC2553k0<?> left, @NotNull AbstractC2553k0<?> right, @NotNull AbstractC2556k3 operator) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.f24954a = left;
        this.f24955b = right;
        this.f24956c = operator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C2550j3 a(C2550j3 c2550j3, AbstractC2553k0 abstractC2553k0, AbstractC2553k0 abstractC2553k1, AbstractC2556k3 abstractC2556k3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            abstractC2553k0 = c2550j3.f24954a;
        }
        if ((i10 & 2) != 0) {
            abstractC2553k1 = c2550j3.f24955b;
        }
        if ((i10 & 4) != 0) {
            abstractC2556k3 = c2550j3.f24956c;
        }
        return c2550j3.a(abstractC2553k0, abstractC2553k1, abstractC2556k3);
    }

    @NotNull
    public final C2550j3 a(@NotNull AbstractC2553k0<?> left, @NotNull AbstractC2553k0<?> right, @NotNull AbstractC2556k3 operator) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(operator, "operator");
        return new C2550j3(left, right, operator);
    }

    @NotNull
    public final AbstractC2553k0<?> a() {
        return this.f24954a;
    }

    @Override // com.medallia.digital.mobilesdk.Q
    public void a(@NotNull F2 visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.a(this);
    }

    @NotNull
    public final AbstractC2553k0<?> b() {
        return this.f24955b;
    }

    @NotNull
    public final AbstractC2556k3 c() {
        return this.f24956c;
    }

    @NotNull
    public final AbstractC2553k0<?> d() {
        return this.f24954a;
    }

    @NotNull
    public final AbstractC2556k3 e() {
        return this.f24956c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2550j3)) {
            return false;
        }
        C2550j3 c2550j3 = (C2550j3) obj;
        return Intrinsics.a(this.f24954a, c2550j3.f24954a) && Intrinsics.a(this.f24955b, c2550j3.f24955b) && Intrinsics.a(this.f24956c, c2550j3.f24956c);
    }

    @NotNull
    public final AbstractC2553k0<?> f() {
        return this.f24955b;
    }

    public int hashCode() {
        return this.f24956c.hashCode() + ((this.f24955b.hashCode() + (this.f24954a.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "RuleNode(left=" + this.f24954a + ", right=" + this.f24955b + ", operator=" + this.f24956c + ")";
    }
}
