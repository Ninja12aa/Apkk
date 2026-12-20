package Bd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3370h;
import p394yd.InterfaceC3371i;
import p394yd.f0;
import p394yd.g0;

/* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class Y extends a0 implements f0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final a f723l = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.types.P f728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final f0 f729k;

    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class b extends Y {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final /* synthetic */ int f730n = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @NotNull
        public final SynchronizedLazyImpl f731m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a containingDeclaration, @Nullable f0 f0Var, int i10, @NotNull p409zd.g annotations, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull p174kotlin.reflect.jvm.internal.impl.types.P outType, boolean z10, boolean z11, boolean z12, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p10, @NotNull p394yd.T source, @NotNull Function0<? extends List<? extends g0>> destructuringVariables) {
            super(containingDeclaration, f0Var, i10, annotations, name, outType, z10, z11, z12, p10, source);
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(destructuringVariables, "destructuringVariables");
            this.f731m = kotlin.m.b(destructuringVariables);
        }

        @Override // Bd.Y, p394yd.f0
        @NotNull
        public final f0 U(@NotNull p174kotlin.reflect.jvm.internal.impl.builtins.functions.d newOwner, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f newName, int i10) {
            Intrinsics.checkNotNullParameter(newOwner, "newOwner");
            Intrinsics.checkNotNullParameter(newName, "newName");
            p409zd.g annotations = getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
            p174kotlin.reflect.jvm.internal.impl.types.P type = getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            boolean zU0 = u0();
            yd.T.a NO_SOURCE = p394yd.T.f38018a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            Z z10 = new Z(this);
            return new b(newOwner, null, i10, annotations, newName, type, zU0, this.f726h, this.f727i, this.f728j, NO_SOURCE, z10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a containingDeclaration, @Nullable f0 f0Var, int i10, @NotNull p409zd.g annotations, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull p174kotlin.reflect.jvm.internal.impl.types.P outType, boolean z10, boolean z11, boolean z12, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p10, @NotNull p394yd.T source) {
        super(containingDeclaration, annotations, name, outType, source);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outType, "outType");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f724f = i10;
        this.f725g = z10;
        this.f726h = z11;
        this.f727i = z12;
        this.f728j = p10;
        this.f729k = f0Var == null ? this : f0Var;
    }

    @Override // p394yd.f0
    @NotNull
    public f0 U(@NotNull p174kotlin.reflect.jvm.internal.impl.builtins.functions.d newOwner, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f newName, int i10) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newName, "newName");
        p409zd.g annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        p174kotlin.reflect.jvm.internal.impl.types.P type = getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        boolean zU0 = u0();
        yd.T.a NO_SOURCE = p394yd.T.f38018a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return new Y(newOwner, null, i10, annotations, newName, type, zU0, this.f726h, this.f727i, this.f728j, NO_SOURCE);
    }

    @Override // p394yd.g0
    public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.resolve.constants.g X() {
        return null;
    }

    @Override // p394yd.f0
    public final boolean Z() {
        return this.f727i;
    }

    @Override // Bd.a0, Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final f0 G0() {
        f0 f0Var = this.f729k;
        return f0Var == this ? this : f0Var.G0();
    }

    @Override // Bd.a0, p394yd.g0, p394yd.V
    public final g0 b(TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.f32733a.f()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // Bd.a0, p394yd.g0, p394yd.V
    public final InterfaceC3370h b(TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.f32733a.f()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p394yd.f0
    public final boolean c0() {
        return this.f726h;
    }

    @Override // Bd.AbstractC0548p, p394yd.InterfaceC3369g
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.a e() {
        InterfaceC3369g interfaceC3369gE = super.e();
        Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (p174kotlin.reflect.jvm.internal.impl.descriptors.a) interfaceC3369gE;
    }

    @Override // p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        C3376n.i LOCAL = C3376n.f38047f;
        Intrinsics.checkNotNullExpressionValue(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // p394yd.f0
    public final int i() {
        return this.f724f;
    }

    @Override // p394yd.g0
    public final boolean j0() {
        return false;
    }

    @Override // p394yd.f0
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.types.P k0() {
        return this.f728j;
    }

    @Override // Bd.a0, p174kotlin.reflect.jvm.internal.impl.descriptors.a, p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final Collection<f0> q() {
        Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.a> collectionQ = e().q();
        Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
        Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.a> collection = collectionQ;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((p174kotlin.reflect.jvm.internal.impl.descriptors.a) it.next()).h().get(this.f724f));
        }
        return arrayList;
    }

    @Override // p394yd.f0
    public final boolean u0() {
        return this.f725g && ((CallableMemberDescriptor) e()).f().isReal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(@NotNull InterfaceC3371i<R, D> visitor, D d10) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        StringBuilder builder = (StringBuilder) d10;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i10 = p174kotlin.reflect.jvm.internal.impl.renderer.t.f32555g;
        p174kotlin.reflect.jvm.internal.impl.renderer.t.this.f0(this, true, builder, true);
        return (R) Unit.f31176a;
    }
}
