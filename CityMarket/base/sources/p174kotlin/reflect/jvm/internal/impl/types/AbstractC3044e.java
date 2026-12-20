package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p093fe.f;
import p093fe.i;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p174kotlin.reflect.jvm.internal.impl.types.checker.q;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3044e extends Y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final q f32788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final f f32790d;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.e$a */
    /* JADX INFO: compiled from: StubTypes.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public AbstractC3044e(@NotNull q originalTypeVariable, boolean z10) {
        Intrinsics.checkNotNullParameter(originalTypeVariable, "originalTypeVariable");
        this.f32788b = originalTypeVariable;
        this.f32789c = z10;
        this.f32790d = i.b(ErrorScopeKind.STUB_TYPE_SCOPE, originalTypeVariable.toString());
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final List<w0> K0() {
        return EmptyList.f31207a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final o0 L0() {
        o0.f32825b.getClass();
        return o0.f32826c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return this.f32789c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final P O0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    /* JADX INFO: renamed from: R0 */
    public final F0 O0(g kotlinTypeRefiner) {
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
        return z10 == this.f32789c ? this : V0(z10);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return this;
    }

    @NotNull
    public abstract i0 V0(boolean z10);

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public l s() {
        return this.f32790d;
    }
}
