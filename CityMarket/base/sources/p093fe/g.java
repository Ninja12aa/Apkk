package p093fe;

import Zd.l;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;

/* JADX INFO: compiled from: ErrorType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends Y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p0 f27409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final l f27410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ErrorTypeKind f27411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<w0> f27412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String[] f27414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f27415h;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull p0 constructor, @NotNull l memberScope, @NotNull ErrorTypeKind kind, @NotNull List<? extends w0> arguments, boolean z10, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f27409b = constructor;
        this.f27410c = memberScope;
        this.f27411d = kind;
        this.f27412e = arguments;
        this.f27413f = z10;
        this.f27414g = formatParams;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f27415h = C1443e.m(objArrCopyOf.length, debugMessage, "format(...)", objArrCopyOf);
    }

    public g(p0 p0Var, l lVar, ErrorTypeKind errorTypeKind, List list, boolean z10, String[] strArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(p0Var, lVar, errorTypeKind, (i10 & 8) != 0 ? EmptyList.f31207a : list, (i10 & 16) != 0 ? false : z10, strArr);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final List<w0> K0() {
        return this.f27412e;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final o0 L0() {
        o0.f32825b.getClass();
        return o0.f32826c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final p0 M0() {
        return this.f27409b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return this.f27413f;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    /* JADX INFO: renamed from: O0 */
    public final P R0(p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    /* JADX INFO: renamed from: R0 */
    public final F0 O0(p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y, p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 S0(o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: T0 */
    public final Y Q0(boolean z10) {
        String[] strArr = this.f27414g;
        return new g(this.f27409b, this.f27410c, this.f27411d, this.f27412e, z10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final l s() {
        return this.f27410c;
    }
}
