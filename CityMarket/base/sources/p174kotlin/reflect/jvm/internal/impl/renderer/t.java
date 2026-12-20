package p174kotlin.reflect.jvm.internal.impl.renderer;

import Bd.C0543k;
import Bd.C0552u;
import Bd.E;
import Bd.N;
import Bd.O;
import Bd.P;
import Td.i;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.CollectionsKt___CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.name.h;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3031a;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3032b;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.s;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.C3035a;
import p174kotlin.reflect.jvm.internal.impl.types.C3064w;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.G;
import p174kotlin.reflect.jvm.internal.impl.types.G0;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.i0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.text.CharsKt;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p378xd.p;
import p394yd.AbstractC3377o;
import p394yd.B;
import p394yd.C;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3367e;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.InterfaceC3372j;
import p394yd.InterfaceC3383v;
import p394yd.InterfaceC3385x;
import p394yd.J;
import p394yd.L;
import p394yd.M;
import p394yd.X;
import p394yd.Y;
import p394yd.c0;
import p394yd.f0;
import p394yd.g0;
import p409zd.c;

/* JADX INFO: compiled from: DescriptorRendererImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends m implements u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f32555g = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final y f32556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f32557f;

    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public final class a implements InterfaceC3371i<Unit, StringBuilder> {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
        public /* synthetic */ class C0409a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32559a;

            static {
                int[] iArr = new int[PropertyAccessorRenderingPolicy.values().length];
                try {
                    iArr[PropertyAccessorRenderingPolicy.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f32559a = iArr;
            }
        }

        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0055  */
        @Override // p394yd.InterfaceC3371i
        public final Object a(C0543k constructorDescriptor, Object obj) {
            boolean z10;
            p174kotlin.reflect.jvm.internal.impl.descriptors.b bVarR;
            StringBuilder builder = (StringBuilder) obj;
            Intrinsics.checkNotNullParameter(constructorDescriptor, "constructorDescriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            int i10 = t.f32555g;
            t tVar = t.this;
            tVar.getClass();
            tVar.y(builder, constructorDescriptor, null);
            y yVar = tVar.f32556e;
            yVar.getClass();
            j<?>[] jVarArr = y.f32565Y;
            if (((Boolean) yVar.f32604o.a(yVar, jVarArr[13])).booleanValue() || constructorDescriptor.C().l() != Modality.SEALED) {
                AbstractC3377o visibility = constructorDescriptor.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                if (tVar.h0(visibility, builder)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            tVar.J(builder, constructorDescriptor);
            boolean zBooleanValue = ((Boolean) yVar.f32581P.a(yVar, jVarArr[40])).booleanValue();
            boolean z11 = constructorDescriptor.f768E;
            boolean z12 = zBooleanValue || !z11 || z10;
            if (z12) {
                builder.append(tVar.I("constructor"));
            }
            InterfaceC3364b interfaceC3364bU0 = constructorDescriptor.e();
            Intrinsics.checkNotNullExpressionValue(interfaceC3364bU0, "getContainingDeclaration(...)");
            if (((Boolean) yVar.f32566A.a(yVar, jVarArr[25])).booleanValue()) {
                if (z12) {
                    builder.append(" ");
                }
                tVar.P(interfaceC3364bU0, builder, true);
                List<Y> typeParameters = constructorDescriptor.getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                tVar.c0(typeParameters, builder, false);
            }
            List<f0> listH = constructorDescriptor.h();
            Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
            tVar.g0(listH, constructorDescriptor.G(), builder);
            if (((Boolean) yVar.f32606q.a(yVar, jVarArr[15])).booleanValue() && !z11 && interfaceC3364bU0 != null && (bVarR = interfaceC3364bU0.R()) != null) {
                List<f0> listH2 = bVarR.h();
                Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listH2) {
                    f0 f0Var = (f0) obj2;
                    if (!f0Var.u0() && f0Var.k0() == null) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    builder.append(" : ");
                    builder.append(tVar.I("this"));
                    builder.append(CollectionsKt.N(arrayList, ", ", "(", ")", 0, q.f32552a, 24));
                }
            }
            if (((Boolean) yVar.f32566A.a(yVar, y.f32565Y[25])).booleanValue()) {
                List<Y> typeParameters2 = constructorDescriptor.getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
                tVar.i0(typeParameters2, builder);
            }
            return Unit.f31176a;
        }

        @Override // p394yd.InterfaceC3371i
        public final Object b(N descriptor, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            t.n(t.this, descriptor, builder);
            return Unit.f31176a;
        }

        @Override // p394yd.InterfaceC3371i
        public final Object c(P descriptor, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            h(descriptor, builder, "setter");
            return Unit.f31176a;
        }

        @Override // p394yd.InterfaceC3371i
        public final /* bridge */ /* synthetic */ Unit d(e eVar, StringBuilder sb2) {
            g(eVar, sb2);
            return Unit.f31176a;
        }

        @Override // p394yd.InterfaceC3371i
        public final Object e(O descriptor, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            h(descriptor, builder, "getter");
            return Unit.f31176a;
        }

        public final Object f(E classifier, StringBuilder builder) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.b bVarR;
            String str;
            Intrinsics.checkNotNullParameter(classifier, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            int i10 = t.f32555g;
            t tVar = t.this;
            tVar.getClass();
            boolean z10 = classifier.f() == ClassKind.ENUM_ENTRY;
            if (!tVar.r()) {
                List<p394yd.P> listH0 = classifier.H0();
                Intrinsics.checkNotNullExpressionValue(listH0, "getContextReceivers(...)");
                tVar.B(listH0, builder);
                tVar.y(builder, classifier, null);
                if (!z10) {
                    AbstractC3377o visibility = classifier.getVisibility();
                    Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                    tVar.h0(visibility, builder);
                }
                if ((classifier.f() != ClassKind.INTERFACE || classifier.l() != Modality.ABSTRACT) && (!classifier.f().isSingleton() || classifier.l() != Modality.FINAL)) {
                    Modality modalityL = classifier.l();
                    Intrinsics.checkNotNullExpressionValue(modalityL, "getModality(...)");
                    tVar.L(modalityL, builder, t.v(classifier));
                }
                tVar.K(classifier, builder);
                tVar.N(builder, tVar.q().contains(DescriptorRendererModifier.INNER) && classifier.M(), "inner");
                tVar.N(builder, tVar.q().contains(DescriptorRendererModifier.DATA) && classifier.I0(), "data");
                tVar.N(builder, tVar.q().contains(DescriptorRendererModifier.INLINE) && classifier.isInline(), "inline");
                tVar.N(builder, tVar.q().contains(DescriptorRendererModifier.VALUE) && classifier.n(), "value");
                tVar.N(builder, tVar.q().contains(DescriptorRendererModifier.FUN) && classifier.D(), "fun");
                m.f32543a.getClass();
                Intrinsics.checkNotNullParameter(classifier, "classifier");
                if (classifier instanceof X) {
                    str = "typealias";
                } else if (classifier.z()) {
                    str = "companion object";
                } else {
                    switch (m.a.C0408a.f32547a[classifier.f().ordinal()]) {
                        case 1:
                            str = Constants.CLASS;
                            break;
                        case 2:
                            str = "interface";
                            break;
                        case 3:
                            str = "enum class";
                            break;
                        case 4:
                            str = "object";
                            break;
                        case 5:
                            str = "annotation class";
                            break;
                        case 6:
                            str = "enum entry";
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                builder.append(tVar.I(str));
            }
            boolean zL = i.l(classifier);
            y yVar = tVar.f32556e;
            if (zL) {
                if (((Boolean) yVar.f32572G.a(yVar, y.f32565Y[31])).booleanValue()) {
                    if (tVar.r()) {
                        builder.append("companion object");
                    }
                    t.W(builder);
                    InterfaceC3369g interfaceC3369gE = classifier.e();
                    if (interfaceC3369gE != null) {
                        builder.append("of ");
                        f name = interfaceC3369gE.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        builder.append(tVar.O(name, false));
                    }
                }
                if (tVar.u() || !Intrinsics.a(classifier.getName(), h.f32405c)) {
                    if (!tVar.r()) {
                        t.W(builder);
                    }
                    f name2 = classifier.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    builder.append(tVar.O(name2, true));
                }
            } else {
                if (!tVar.r()) {
                    t.W(builder);
                }
                tVar.P(classifier, builder, true);
            }
            if (!z10) {
                List<Y> listV = classifier.v();
                Intrinsics.checkNotNullExpressionValue(listV, "getDeclaredTypeParameters(...)");
                tVar.c0(listV, builder, false);
                tVar.z(classifier, builder);
                if (!classifier.f().isSingleton() && ((Boolean) yVar.f32598i.a(yVar, y.f32565Y[7])).booleanValue() && (bVarR = classifier.R()) != null) {
                    builder.append(" ");
                    tVar.y(builder, bVarR, null);
                    AbstractC3377o visibility2 = bVarR.getVisibility();
                    Intrinsics.checkNotNullExpressionValue(visibility2, "getVisibility(...)");
                    tVar.h0(visibility2, builder);
                    builder.append(tVar.I("constructor"));
                    List<f0> listH = bVarR.h();
                    Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                    tVar.g0(listH, bVarR.G(), builder);
                }
                if (!((Boolean) yVar.f32613x.a(yVar, y.f32565Y[22])).booleanValue() && !p378xd.j.F(classifier.u())) {
                    Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionN = classifier.k().n();
                    Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
                    if (!collectionN.isEmpty() && (collectionN.size() != 1 || !p378xd.j.y(collectionN.iterator().next()))) {
                        t.W(builder);
                        builder.append(": ");
                        CollectionsKt___CollectionsKt.x(collectionN, builder, ", ", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : new r(tVar));
                    }
                }
                tVar.i0(listV, builder);
            }
            return Unit.f31176a;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:56:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:58:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:59:0x01bd  */
        public final void g(@NotNull e descriptor, @NotNull StringBuilder builder) {
            String strX;
            boolean z10;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            int i10 = t.f32555g;
            t tVar = t.this;
            boolean zR = tVar.r();
            y yVar = tVar.f32556e;
            if (!zR) {
                x xVar = yVar.f32596g;
                j<?>[] jVarArr = y.f32565Y;
                if (!((Boolean) xVar.a(yVar, jVarArr[5])).booleanValue()) {
                    List<p394yd.P> listR0 = descriptor.r0();
                    Intrinsics.checkNotNullExpressionValue(listR0, "getContextReceiverParameters(...)");
                    tVar.B(listR0, builder);
                    tVar.y(builder, descriptor, null);
                    AbstractC3377o visibility = descriptor.getVisibility();
                    Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                    tVar.h0(visibility, builder);
                    tVar.M(builder, descriptor);
                    if (((Boolean) yVar.f32585T.a(yVar, jVarArr[44])).booleanValue()) {
                        tVar.K(descriptor, builder);
                    }
                    tVar.S(builder, descriptor);
                    if (((Boolean) yVar.f32585T.a(yVar, jVarArr[44])).booleanValue()) {
                        boolean z11 = false;
                        if (descriptor.isOperator()) {
                            Collection<? extends CallableMemberDescriptor> collectionQ = descriptor.q();
                            Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
                            Collection<? extends CallableMemberDescriptor> collection = collectionQ;
                            if (!collection.isEmpty()) {
                                Iterator<T> it = collection.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((e) it.next()).isOperator()) {
                                            if (!((Boolean) yVar.f32580O.a(yVar, y.f32565Y[39])).booleanValue()) {
                                                z10 = false;
                                            }
                                        }
                                    }
                                }
                            }
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (descriptor.isInfix()) {
                            Collection<? extends CallableMemberDescriptor> collectionQ2 = descriptor.q();
                            Intrinsics.checkNotNullExpressionValue(collectionQ2, "getOverriddenDescriptors(...)");
                            Collection<? extends CallableMemberDescriptor> collection2 = collectionQ2;
                            if (!collection2.isEmpty()) {
                                Iterator<T> it2 = collection2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((e) it2.next()).isInfix()) {
                                            if (!((Boolean) yVar.f32580O.a(yVar, y.f32565Y[39])).booleanValue()) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    z11 = true;
                                    break;
                                }
                            }
                            z11 = true;
                            break;
                        }
                        tVar.N(builder, descriptor.P(), "tailrec");
                        tVar.N(builder, descriptor.isSuspend(), "suspend");
                        tVar.N(builder, descriptor.isInline(), "inline");
                        tVar.N(builder, z11, "infix");
                        tVar.N(builder, z10, "operator");
                    } else {
                        tVar.N(builder, descriptor.isSuspend(), "suspend");
                    }
                    tVar.J(builder, descriptor);
                    if (tVar.u()) {
                        if (descriptor.w0()) {
                            builder.append("/*isHiddenToOvercomeSignatureClash*/ ");
                        }
                        if (descriptor.C0()) {
                            builder.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                        }
                    }
                }
                builder.append(tVar.I("fun"));
                builder.append(" ");
                List<Y> typeParameters = descriptor.getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                tVar.c0(typeParameters, builder, true);
                tVar.U(builder, descriptor);
            }
            tVar.P(descriptor, builder, true);
            List<f0> listH = descriptor.h();
            Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
            tVar.g0(listH, descriptor.G(), builder);
            tVar.V(builder, descriptor);
            p174kotlin.reflect.jvm.internal.impl.types.P returnType = descriptor.getReturnType();
            x xVar2 = yVar.f32601l;
            j<?>[] jVarArr2 = y.f32565Y;
            if (!((Boolean) xVar2.a(yVar, jVarArr2[10])).booleanValue()) {
                if (((Boolean) yVar.f32600k.a(yVar, jVarArr2[9])).booleanValue() || returnType == null) {
                    builder.append(": ");
                    if (returnType == null) {
                        strX = "[NULL]";
                    } else {
                        strX = tVar.X(returnType);
                    }
                    builder.append(strX);
                } else {
                    f fVar = p378xd.j.f37423e;
                    if (!p378xd.j.E(returnType, p.a.f37496e)) {
                        builder.append(": ");
                        if (returnType == null) {
                            strX = "[NULL]";
                        } else {
                            strX = tVar.X(returnType);
                        }
                        builder.append(strX);
                    }
                }
            }
            List<Y> typeParameters2 = descriptor.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
            tVar.i0(typeParameters2, builder);
        }

        public final void h(p174kotlin.reflect.jvm.internal.impl.descriptors.f fVar, StringBuilder sb2, String str) {
            t tVar = t.this;
            y yVar = tVar.f32556e;
            int i10 = C0409a.f32559a[((PropertyAccessorRenderingPolicy) yVar.f32573H.a(yVar, y.f32565Y[32])).ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    g(fVar, sb2);
                    return;
                } else {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
            }
            tVar.K(fVar, sb2);
            sb2.append(str.concat(" for "));
            M mB0 = fVar.B0();
            Intrinsics.checkNotNullExpressionValue(mB0, "getCorrespondingProperty(...)");
            t.n(tVar, mB0, sb2);
        }
    }

    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32561b;

        static {
            int[] iArr = new int[RenderingFormat.values().length];
            try {
                iArr[RenderingFormat.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderingFormat.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32560a = iArr;
            int[] iArr2 = new int[ParameterNameRenderingPolicy.values().length];
            try {
                iArr2[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f32561b = iArr2;
        }
    }

    public t(@NotNull y options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.f32556e = options;
        boolean z10 = options.f32590a;
        this.f32557f = m.b(new n(this));
    }

    public static void W(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    public static boolean j0(p174kotlin.reflect.jvm.internal.impl.types.P p10) {
        if (p378xd.i.h(p10)) {
            List<w0> listK0 = p10.K0();
            if (!(listK0 instanceof Collection) || !listK0.isEmpty()) {
                Iterator<T> it = listK0.iterator();
                while (it.hasNext()) {
                    if (((w0) it.next()).c()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final void n(t tVar, M m10, StringBuilder sb2) {
        if (!tVar.r()) {
            y yVar = tVar.f32556e;
            x xVar = yVar.f32596g;
            j<?>[] jVarArr = y.f32565Y;
            if (!((Boolean) xVar.a(yVar, jVarArr[5])).booleanValue()) {
                List<p394yd.P> listR0 = m10.r0();
                Intrinsics.checkNotNullExpressionValue(listR0, "getContextReceiverParameters(...)");
                tVar.B(listR0, sb2);
                if (tVar.q().contains(DescriptorRendererModifier.ANNOTATIONS)) {
                    tVar.y(sb2, m10, null);
                    C0552u c0552uQ0 = m10.q0();
                    if (c0552uQ0 != null) {
                        tVar.y(sb2, c0552uQ0, AnnotationUseSiteTarget.FIELD);
                    }
                    C0552u c0552uM0 = m10.m0();
                    if (c0552uM0 != null) {
                        tVar.y(sb2, c0552uM0, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
                    }
                    if (((PropertyAccessorRenderingPolicy) yVar.f32573H.a(yVar, jVarArr[32])) == PropertyAccessorRenderingPolicy.NONE) {
                        O oC = m10.c();
                        if (oC != null) {
                            tVar.y(sb2, oC, AnnotationUseSiteTarget.PROPERTY_GETTER);
                        }
                        p394yd.O oG = m10.g();
                        if (oG != null) {
                            tVar.y(sb2, oG, AnnotationUseSiteTarget.PROPERTY_SETTER);
                            List<f0> listH = oG.h();
                            Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                            f0 f0Var = (f0) CollectionsKt.Z(listH);
                            Intrinsics.c(f0Var);
                            tVar.y(sb2, f0Var, AnnotationUseSiteTarget.SETTER_PARAMETER);
                        }
                    }
                }
                AbstractC3377o visibility = m10.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                tVar.h0(visibility, sb2);
                tVar.N(sb2, tVar.q().contains(DescriptorRendererModifier.CONST) && m10.A(), "const");
                tVar.K(m10, sb2);
                tVar.M(sb2, m10);
                tVar.S(sb2, m10);
                tVar.N(sb2, tVar.q().contains(DescriptorRendererModifier.LATEINIT) && m10.s0(), "lateinit");
                tVar.J(sb2, m10);
            }
            tVar.e0(m10, sb2, false);
            List<Y> typeParameters = m10.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            tVar.c0(typeParameters, sb2, true);
            tVar.U(sb2, m10);
        }
        tVar.P(m10, sb2, true);
        sb2.append(": ");
        p174kotlin.reflect.jvm.internal.impl.types.P type = m10.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb2.append(tVar.X(type));
        tVar.V(sb2, m10);
        tVar.H(m10, sb2);
        List<Y> typeParameters2 = m10.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
        tVar.i0(typeParameters2, sb2);
    }

    public static Modality v(InterfaceC3383v interfaceC3383v) {
        if (interfaceC3383v instanceof InterfaceC3364b) {
            return ((InterfaceC3364b) interfaceC3383v).f() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        InterfaceC3369g interfaceC3369gE = interfaceC3383v.e();
        InterfaceC3364b interfaceC3364b = interfaceC3369gE instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369gE : null;
        if (interfaceC3364b != null && (interfaceC3383v instanceof CallableMemberDescriptor)) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) interfaceC3383v;
            Collection<? extends CallableMemberDescriptor> collectionQ = callableMemberDescriptor.q();
            Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
            if (!collectionQ.isEmpty() && interfaceC3364b.l() != Modality.FINAL) {
                return Modality.OPEN;
            }
            if (interfaceC3364b.f() != ClassKind.INTERFACE || Intrinsics.a(callableMemberDescriptor.getVisibility(), C3376n.f38042a)) {
                return Modality.FINAL;
            }
            Modality modalityL = callableMemberDescriptor.l();
            Modality modality = Modality.ABSTRACT;
            return modalityL == modality ? modality : Modality.OPEN;
        }
        return Modality.FINAL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String A(g<?> gVar) {
        y yVar = this.f32556e;
        Function1 function1 = (Function1) yVar.f32611v.a(yVar, y.f32565Y[20]);
        if (function1 != null) {
            return (String) function1.invoke(gVar);
        }
        if (gVar instanceof C3032b) {
            Iterable iterable = (Iterable) ((C3032b) gVar).f32642a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strA = A((g) it.next());
                if (strA != null) {
                    arrayList.add(strA);
                }
            }
            return CollectionsKt.N(arrayList, ", ", "{", "}", 0, null, 56);
        }
        if (gVar instanceof C3031a) {
            return StringsKt.L(x((c) ((C3031a) gVar).f32642a, null), "@");
        }
        if (!(gVar instanceof s)) {
            return gVar.toString();
        }
        s.b bVar = (s.b) ((s) gVar).f32642a;
        if (bVar instanceof s.b.a) {
            return ((s.b.a) bVar).f32652a + "::class";
        }
        if (!(bVar instanceof s.b.C0410b)) {
            throw new NoWhenBranchMatchedException();
        }
        s.b.C0410b c0410b = (s.b.C0410b) bVar;
        String strJ = c0410b.f32653a.f32640a.a().f32390a.f32394a;
        int i10 = c0410b.f32653a.f32641b;
        for (int i11 = 0; i11 < i10; i11++) {
            strJ = Dc.a.j('>', "kotlin.Array<", strJ);
        }
        return androidx.camera.camera2.pipe.internal.j.l(strJ, "::class");
    }

    public final void B(List<? extends p394yd.P> list, StringBuilder sb2) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        int i10 = 0;
        for (p394yd.P p10 : list) {
            int i11 = i10 + 1;
            y(sb2, p10, AnnotationUseSiteTarget.RECEIVER);
            p174kotlin.reflect.jvm.internal.impl.types.P type = p10.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(F(type));
            if (i10 == p174kotlin.collections.p.f(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    public final void C(StringBuilder sb2, p174kotlin.reflect.jvm.internal.impl.types.Y type) {
        y(sb2, type, null);
        C3064w c3064w = type instanceof C3064w ? (C3064w) type : null;
        p174kotlin.reflect.jvm.internal.impl.types.Y y10 = c3064w != null ? c3064w.f32850b : null;
        if (A.d(type)) {
            Intrinsics.checkNotNullParameter(type, "type");
            boolean z10 = type instanceof p093fe.g;
            boolean z11 = z10 && ((p093fe.g) type).f27411d.isUnresolved();
            y yVar = this.f32556e;
            if (z11 && ((Boolean) yVar.f32587V.a(yVar, y.f32565Y[47])).booleanValue()) {
                p093fe.i.f27419a.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(type, "type");
                if (z10) {
                    ((p093fe.g) type).f27411d.isUnresolved();
                }
                p0 p0VarM0 = type.M0();
                Intrinsics.d(p0VarM0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(D(((p093fe.h) p0VarM0).f27417b[0]));
            } else {
                if (!z10 || ((Boolean) yVar.f32589X.a(yVar, y.f32565Y[49])).booleanValue()) {
                    sb2.append(type.M0().toString());
                } else {
                    sb2.append(((p093fe.g) type).f27415h);
                }
                sb2.append(Y(type.K0()));
            }
        } else if (type instanceof i0) {
            sb2.append(((i0) type).f32788b.toString());
        } else if (y10 instanceof i0) {
            sb2.append(((i0) y10).f32788b.toString());
        } else {
            p0 p0VarM1 = type.M0();
            Intrinsics.checkNotNullParameter(type, "<this>");
            InterfaceC3366d interfaceC3366dQ = type.M0().q();
            L lA = c0.a(type, interfaceC3366dQ instanceof InterfaceC3367e ? (InterfaceC3367e) interfaceC3366dQ : null, 0);
            if (lA == null) {
                sb2.append(Z(p0VarM1));
                sb2.append(Y(type.K0()));
            } else {
                T(sb2, lA);
            }
            Unit unit = Unit.f31176a;
        }
        if (type.N0()) {
            sb2.append("?");
        }
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (type instanceof C3064w) {
            sb2.append(" & Any");
        }
    }

    public final String D(String str) {
        int i10 = b.f32560a[s().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 == 2) {
            return android.support.v4.media.session.c.k("<font color=red><b>", str, "</b></font>");
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String E(@NotNull String lowerRendered, @NotNull String upperRendered, @NotNull p378xd.j builtIns) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        if (B.d(lowerRendered, upperRendered)) {
            return n.q(upperRendered, "(", false) ? android.support.v4.media.session.c.k("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        InterfaceC3029a interfaceC3029aP = p();
        builtIns.getClass();
        InterfaceC3364b interfaceC3364bJ = builtIns.j(p.a.f37465D);
        Intrinsics.checkNotNullExpressionValue(interfaceC3364bJ, "getCollection(...)");
        String strU = StringsKt.U(interfaceC3029aP.a(interfaceC3364bJ, this), "Collection");
        String strC = B.c(lowerRendered, androidx.camera.camera2.pipe.internal.j.l(strU, "Mutable"), upperRendered, strU, androidx.camera.camera2.pipe.internal.j.l(strU, "(Mutable)"));
        if (strC != null) {
            return strC;
        }
        String strC2 = B.c(lowerRendered, androidx.camera.camera2.pipe.internal.j.l(strU, "MutableMap.MutableEntry"), upperRendered, androidx.camera.camera2.pipe.internal.j.l(strU, "Map.Entry"), androidx.camera.camera2.pipe.internal.j.l(strU, "(Mutable)Map.(Mutable)Entry"));
        if (strC2 != null) {
            return strC2;
        }
        InterfaceC3029a interfaceC3029aP2 = p();
        InterfaceC3364b interfaceC3364bK = builtIns.k("Array");
        Intrinsics.checkNotNullExpressionValue(interfaceC3364bK, "getArray(...)");
        String strU2 = StringsKt.U(interfaceC3029aP2.a(interfaceC3364bK, this), "Array");
        StringBuilder sbN = android.support.v4.media.session.c.n(strU2);
        sbN.append(o("Array<"));
        String string = sbN.toString();
        StringBuilder sbN2 = android.support.v4.media.session.c.n(strU2);
        sbN2.append(o("Array<out "));
        String string2 = sbN2.toString();
        StringBuilder sbN3 = android.support.v4.media.session.c.n(strU2);
        sbN3.append(o("Array<(out) "));
        String strC3 = B.c(lowerRendered, string, upperRendered, string2, sbN3.toString());
        if (strC3 != null) {
            return strC3;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    public final String F(p174kotlin.reflect.jvm.internal.impl.types.P p10) {
        String strX = X(p10);
        return ((!j0(p10) || D0.g(p10)) && !(p10 instanceof C3064w)) ? strX : Dc.a.j(')', "(", strX);
    }

    @NotNull
    public final String G(@NotNull d fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        fqName.getClass();
        return o(B.b(d.e(fqName)));
    }

    public final void H(g0 g0Var, StringBuilder sb2) {
        g<?> gVarX;
        String strA;
        y yVar = this.f32556e;
        if (!((Boolean) yVar.f32610u.a(yVar, y.f32565Y[19])).booleanValue() || (gVarX = g0Var.X()) == null || (strA = A(gVarX)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(o(strA));
    }

    public final String I(String str) {
        int i10 = b.f32560a[s().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        y yVar = this.f32556e;
        return ((Boolean) yVar.f32588W.a(yVar, y.f32565Y[48])).booleanValue() ? str : android.support.v4.media.session.c.k("<b>", str, "</b>");
    }

    public final void J(StringBuilder sb2, CallableMemberDescriptor callableMemberDescriptor) {
        if (q().contains(DescriptorRendererModifier.MEMBER_KIND) && u() && callableMemberDescriptor.f() != CallableMemberDescriptor.Kind.DECLARATION) {
            sb2.append("/*");
            sb2.append(p189le.a.c(callableMemberDescriptor.f().name()));
            sb2.append("*/ ");
        }
    }

    public final void K(InterfaceC3383v interfaceC3383v, StringBuilder sb2) {
        N(sb2, interfaceC3383v.isExternal(), "external");
        boolean z10 = false;
        N(sb2, q().contains(DescriptorRendererModifier.EXPECT) && interfaceC3383v.L(), "expect");
        if (q().contains(DescriptorRendererModifier.ACTUAL) && interfaceC3383v.F0()) {
            z10 = true;
        }
        N(sb2, z10, "actual");
    }

    public final void L(Modality modality, StringBuilder sb2, Modality modality2) {
        y yVar = this.f32556e;
        if (((Boolean) yVar.f32605p.a(yVar, y.f32565Y[14])).booleanValue() || modality != modality2) {
            N(sb2, q().contains(DescriptorRendererModifier.MODALITY), p189le.a.c(modality.name()));
        }
    }

    public final void M(StringBuilder sb2, CallableMemberDescriptor callableMemberDescriptor) {
        if (i.s(callableMemberDescriptor) && callableMemberDescriptor.l() == Modality.FINAL) {
            return;
        }
        y yVar = this.f32556e;
        if (((OverrideRenderingPolicy) yVar.f32567B.a(yVar, y.f32565Y[26])) == OverrideRenderingPolicy.RENDER_OVERRIDE && callableMemberDescriptor.l() == Modality.OPEN && !callableMemberDescriptor.q().isEmpty()) {
            return;
        }
        Modality modalityL = callableMemberDescriptor.l();
        Intrinsics.checkNotNullExpressionValue(modalityL, "getModality(...)");
        L(modalityL, sb2, v(callableMemberDescriptor));
    }

    public final void N(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(I(str));
            sb2.append(" ");
        }
    }

    @NotNull
    public final String O(@NotNull f name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strO = o(B.a(name));
        y yVar = this.f32556e;
        return (((Boolean) yVar.f32588W.a(yVar, y.f32565Y[48])).booleanValue() && s() == RenderingFormat.HTML && z10) ? android.support.v4.media.session.c.k("<b>", strO, "</b>") : strO;
    }

    public final void P(InterfaceC3369g interfaceC3369g, StringBuilder sb2, boolean z10) {
        f name = interfaceC3369g.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(O(name, z10));
    }

    public final void Q(StringBuilder sb2, p174kotlin.reflect.jvm.internal.impl.types.P p10) {
        F0 f0P0 = p10.P0();
        C3035a c3035a = f0P0 instanceof C3035a ? (C3035a) f0P0 : null;
        if (c3035a == null) {
            R(sb2, p10);
            return;
        }
        y yVar = this.f32556e;
        x xVar = yVar.f32583R;
        j<?>[] jVarArr = y.f32565Y;
        boolean zBooleanValue = ((Boolean) xVar.a(yVar, jVarArr[42])).booleanValue();
        p174kotlin.reflect.jvm.internal.impl.types.Y y10 = c3035a.f32746c;
        p174kotlin.reflect.jvm.internal.impl.types.Y y11 = c3035a.f32745b;
        if (zBooleanValue) {
            R(sb2, y11);
            if (((Boolean) yVar.f32584S.a(yVar, jVarArr[43])).booleanValue()) {
                RenderingFormat renderingFormatS = s();
                RenderingFormat renderingFormat = RenderingFormat.HTML;
                if (renderingFormatS == renderingFormat) {
                    sb2.append("<font color=\"808080\"><i>");
                }
                sb2.append(" /* ");
                sb2.append("from: ");
                R(sb2, y10);
                sb2.append(" */");
                if (s() == renderingFormat) {
                    sb2.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        R(sb2, y10);
        if (((Boolean) yVar.f32582Q.a(yVar, jVarArr[41])).booleanValue()) {
            RenderingFormat renderingFormatS2 = s();
            RenderingFormat renderingFormat2 = RenderingFormat.HTML;
            if (renderingFormatS2 == renderingFormat2) {
                sb2.append("<font color=\"808080\"><i>");
            }
            sb2.append(" /* ");
            sb2.append("= ");
            R(sb2, y11);
            sb2.append(" */");
            if (s() == renderingFormat2) {
                sb2.append("</i></font>");
            }
        }
    }

    public final void R(StringBuilder sb2, p174kotlin.reflect.jvm.internal.impl.types.P p10) {
        f fVarC;
        String strO;
        boolean z10 = p10 instanceof G0;
        y yVar = this.f32556e;
        if (z10 && yVar.n() && !((G0) p10).R0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        F0 f0P0 = p10.P0();
        if (f0P0 instanceof G) {
            sb2.append(((G) f0P0).U0(this, this));
            return;
        }
        if (!(f0P0 instanceof p174kotlin.reflect.jvm.internal.impl.types.Y)) {
            throw new NoWhenBranchMatchedException();
        }
        p174kotlin.reflect.jvm.internal.impl.types.Y y10 = (p174kotlin.reflect.jvm.internal.impl.types.Y) f0P0;
        if (y10.equals(D0.f32690b) || y10.M0() == D0.f32689a.f27409b) {
            sb2.append("???");
            return;
        }
        p0 p0VarM0 = y10.M0();
        if ((p0VarM0 instanceof p093fe.h) && ((p093fe.h) p0VarM0).f27416a == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE) {
            if (!((Boolean) yVar.f32609t.a(yVar, y.f32565Y[18])).booleanValue()) {
                sb2.append("???");
                return;
            }
            p0 p0VarM1 = y10.M0();
            Intrinsics.d(p0VarM1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(D(((p093fe.h) p0VarM1).f27417b[0]));
            return;
        }
        if (A.d(y10)) {
            C(sb2, y10);
            return;
        }
        if (!j0(y10)) {
            C(sb2, y10);
            return;
        }
        int length = sb2.length();
        ((t) this.f32557f.getValue()).y(sb2, y10, null);
        boolean z11 = sb2.length() != length;
        p174kotlin.reflect.jvm.internal.impl.types.P pF = p378xd.i.f(y10);
        List<p174kotlin.reflect.jvm.internal.impl.types.P> listD = p378xd.i.d(y10);
        boolean zI = p378xd.i.i(y10);
        boolean zN0 = y10.N0();
        boolean z12 = zN0 || (z11 && pF != null);
        if (z12) {
            if (zI) {
                sb2.insert(length, '(');
            } else {
                if (z11) {
                    Intrinsics.checkNotNullParameter(sb2, "<this>");
                    if (sb2.length() == 0) {
                        throw new NoSuchElementException("Char sequence is empty.");
                    }
                    CharsKt.b(sb2.charAt(StringsKt.D(sb2)));
                    if (sb2.charAt(StringsKt.D(sb2) - 1) != ')') {
                        sb2.insert(StringsKt.D(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        if (!listD.isEmpty()) {
            sb2.append("context(");
            Iterator<p174kotlin.reflect.jvm.internal.impl.types.P> it = listD.subList(0, p174kotlin.collections.p.f(listD)).iterator();
            while (it.hasNext()) {
                Q(sb2, it.next());
                sb2.append(", ");
            }
            Q(sb2, (p174kotlin.reflect.jvm.internal.impl.types.P) CollectionsKt.P(listD));
            sb2.append(") ");
        }
        N(sb2, zI, "suspend");
        if (pF != null) {
            boolean z13 = (j0(pF) && !pF.N0()) || p378xd.i.i(pF) || !pF.getAnnotations().isEmpty() || (pF instanceof C3064w);
            if (z13) {
                sb2.append("(");
            }
            Q(sb2, pF);
            if (z13) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        Intrinsics.checkNotNullParameter(y10, "<this>");
        if (!p378xd.i.h(y10) || y10.getAnnotations().a(p.a.f37509q) == null || y10.K0().size() > 1) {
            int i10 = 0;
            for (w0 w0Var : p378xd.i.g(y10)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                if (((Boolean) yVar.f32586U.a(yVar, y.f32565Y[45])).booleanValue()) {
                    p174kotlin.reflect.jvm.internal.impl.types.P type = w0Var.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    fVarC = p378xd.i.c(type);
                } else {
                    fVarC = null;
                }
                if (fVarC != null) {
                    sb2.append(O(fVarC, false));
                    sb2.append(": ");
                }
                sb2.append(d0(w0Var));
                i10 = i11;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        int i12 = b.f32560a[s().ordinal()];
        if (i12 == 1) {
            strO = o("->");
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            strO = "&rarr;";
        }
        sb2.append(strO);
        sb2.append(" ");
        Intrinsics.checkNotNullParameter(y10, "<this>");
        p378xd.i.h(y10);
        p174kotlin.reflect.jvm.internal.impl.types.P type2 = ((w0) CollectionsKt.P(y10.K0())).getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        Q(sb2, type2);
        if (z12) {
            sb2.append(")");
        }
        if (zN0) {
            sb2.append("?");
        }
    }

    public final void S(StringBuilder sb2, CallableMemberDescriptor callableMemberDescriptor) {
        if (q().contains(DescriptorRendererModifier.OVERRIDE) && !callableMemberDescriptor.q().isEmpty()) {
            y yVar = this.f32556e;
            if (((OverrideRenderingPolicy) yVar.f32567B.a(yVar, y.f32565Y[26])) != OverrideRenderingPolicy.RENDER_OPEN) {
                N(sb2, true, "override");
                if (u()) {
                    sb2.append("/*");
                    sb2.append(callableMemberDescriptor.q().size());
                    sb2.append("*/ ");
                }
            }
        }
    }

    public final void T(StringBuilder sb2, L l9) {
        L l10 = l9.f38010c;
        InterfaceC3367e interfaceC3367e = l9.f38008a;
        if (l10 != null) {
            T(sb2, l10);
            sb2.append('.');
            f name = interfaceC3367e.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            sb2.append(O(name, false));
        } else {
            p0 p0VarK = interfaceC3367e.k();
            Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
            sb2.append(Z(p0VarK));
        }
        sb2.append(Y(l9.f38009b));
    }

    public final void U(StringBuilder sb2, CallableMemberDescriptor callableMemberDescriptor) {
        p394yd.P pL0 = callableMemberDescriptor.l0();
        if (pL0 != null) {
            y(sb2, pL0, AnnotationUseSiteTarget.RECEIVER);
            p174kotlin.reflect.jvm.internal.impl.types.P type = pL0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(F(type));
            sb2.append(".");
        }
    }

    public final void V(StringBuilder sb2, CallableMemberDescriptor callableMemberDescriptor) {
        p394yd.P pL0;
        y yVar = this.f32556e;
        if (((Boolean) yVar.f32571F.a(yVar, y.f32565Y[30])).booleanValue() && (pL0 = callableMemberDescriptor.l0()) != null) {
            sb2.append(" on ");
            p174kotlin.reflect.jvm.internal.impl.types.P type = pL0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(X(type));
        }
    }

    @NotNull
    public final String X(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb2 = new StringBuilder();
        y yVar = this.f32556e;
        Q(sb2, (p174kotlin.reflect.jvm.internal.impl.types.P) ((Function1) yVar.f32614y.a(yVar, y.f32565Y[23])).invoke(type));
        return sb2.toString();
    }

    @NotNull
    public final String Y(@NotNull List<? extends w0> typeArguments) {
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o("<"));
        CollectionsKt___CollectionsKt.x(typeArguments, sb2, ", ", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : new p(this));
        sb2.append(o(">"));
        return sb2.toString();
    }

    @NotNull
    public final String Z(@NotNull p0 typeConstructor) {
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        InterfaceC3366d klass = typeConstructor.q();
        if ((klass instanceof Y) || (klass instanceof InterfaceC3364b) || (klass instanceof X)) {
            Intrinsics.checkNotNullParameter(klass, "klass");
            return p093fe.i.f(klass) ? klass.k().toString() : p().a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof p174kotlin.reflect.jvm.internal.impl.types.O ? ((p174kotlin.reflect.jvm.internal.impl.types.O) typeConstructor).c(o.f32550a) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void a() {
        this.f32556e.a();
    }

    public final void a0(Y y10, StringBuilder sb2, boolean z10) {
        if (z10) {
            sb2.append(o("<"));
        }
        if (u()) {
            sb2.append("/*");
            sb2.append(y10.i());
            sb2.append("*/ ");
        }
        N(sb2, y10.F(), "reified");
        String label = y10.o().getLabel();
        boolean z11 = true;
        N(sb2, label.length() > 0, label);
        y(sb2, y10, null);
        P(y10, sb2, z10);
        int size = y10.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            p174kotlin.reflect.jvm.internal.impl.types.P next = y10.getUpperBounds().iterator().next();
            if (next == null) {
                p378xd.j.a(141);
                throw null;
            }
            if (!p378xd.j.y(next) || !next.N0()) {
                sb2.append(" : ");
                sb2.append(X(next));
            }
        } else if (z10) {
            for (p174kotlin.reflect.jvm.internal.impl.types.P p10 : y10.getUpperBounds()) {
                if (p10 == null) {
                    p378xd.j.a(141);
                    throw null;
                }
                if (!p378xd.j.y(p10) || !p10.N0()) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    sb2.append(X(p10));
                    z11 = false;
                }
            }
        }
        if (z10) {
            sb2.append(o(">"));
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void b() {
        this.f32556e.b();
    }

    public final void b0(List list, StringBuilder sb2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a0((Y) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void c() {
        this.f32556e.c();
    }

    public final void c0(List<? extends Y> list, StringBuilder sb2, boolean z10) {
        y yVar = this.f32556e;
        if (((Boolean) yVar.f32612w.a(yVar, y.f32565Y[21])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb2.append(o("<"));
        b0(list, sb2);
        sb2.append(o(">"));
        if (z10) {
            sb2.append(" ");
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void d(@NotNull Set<? extends DescriptorRendererModifier> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f32556e.d(set);
    }

    @NotNull
    public final String d0(@NotNull w0 typeProjection) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        CollectionsKt___CollectionsKt.x(C2979o.c(typeProjection), sb2, ", ", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : new p(this));
        return sb2.toString();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void e(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        Intrinsics.checkNotNullParameter(parameterNameRenderingPolicy, "<set-?>");
        this.f32556e.e(parameterNameRenderingPolicy);
    }

    public final void e0(g0 g0Var, StringBuilder sb2, boolean z10) {
        if (z10 || !(g0Var instanceof f0)) {
            sb2.append(I(g0Var.j0() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void f(@NotNull LinkedHashSet linkedHashSet) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<set-?>");
        this.f32556e.f(linkedHashSet);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    public final void f0(f0 f0Var, boolean z10, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(I("value-parameter"));
            sb2.append(" ");
        }
        if (u()) {
            sb2.append("/*");
            sb2.append(f0Var.i());
            sb2.append("*/ ");
        }
        y(sb2, f0Var, null);
        N(sb2, f0Var.c0(), "crossinline");
        N(sb2, f0Var.Z(), "noinline");
        y yVar = this.f32556e;
        x xVar = yVar.f32607r;
        j<?>[] jVarArr = y.f32565Y;
        boolean z13 = false;
        if (((Boolean) xVar.a(yVar, jVarArr[16])).booleanValue()) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.a aVarE = f0Var.e();
            p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar = aVarE instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.b ? (p174kotlin.reflect.jvm.internal.impl.descriptors.b) aVarE : null;
            if (bVar == null || !bVar.B()) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            N(sb2, ((Boolean) yVar.f32608s.a(yVar, jVarArr[17])).booleanValue(), "actual");
        }
        p174kotlin.reflect.jvm.internal.impl.types.P type = f0Var.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        p174kotlin.reflect.jvm.internal.impl.types.P pK0 = f0Var.k0();
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = pK0 == null ? type : pK0;
        N(sb2, pK0 != null, "vararg");
        if (z12 || (z11 && !r())) {
            e0(f0Var, sb2, z12);
        }
        if (z10) {
            P(f0Var, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(X(p10));
        H(f0Var, sb2);
        if (u() && pK0 != null) {
            sb2.append(" /*");
            sb2.append(X(type));
            sb2.append("*/");
        }
        if (((Function1) yVar.f32615z.a(yVar, jVarArr[24])) != null) {
            if (yVar.n() ? f0Var.u0() : Wd.e.a(f0Var)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder(" = ");
            Function1 function1 = (Function1) yVar.f32615z.a(yVar, jVarArr[24]);
            Intrinsics.c(function1);
            sb3.append((String) function1.invoke(f0Var));
            sb2.append(sb3.toString());
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void g() {
        this.f32556e.g();
    }

    public final void g0(Collection<? extends f0> collection, boolean z10, StringBuilder sb2) {
        y yVar = this.f32556e;
        int i10 = b.f32561b[((ParameterNameRenderingPolicy) yVar.f32570E.a(yVar, y.f32565Y[29])).ordinal()];
        boolean z11 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (z10) {
            }
            z11 = false;
        }
        int size = collection.size();
        t().a(sb2);
        int i11 = 0;
        for (f0 f0Var : collection) {
            t().d(f0Var, sb2);
            f0(f0Var, z11, sb2, false);
            t().c(f0Var, i11, size, sb2);
            i11++;
        }
        t().b(sb2);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void h(@NotNull InterfaceC3029a interfaceC3029a) {
        Intrinsics.checkNotNullParameter(interfaceC3029a, "<set-?>");
        this.f32556e.h(interfaceC3029a);
    }

    public final boolean h0(AbstractC3377o abstractC3377o, StringBuilder sb2) {
        if (!q().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        y yVar = this.f32556e;
        x xVar = yVar.f32603n;
        j<?>[] jVarArr = y.f32565Y;
        if (((Boolean) xVar.a(yVar, jVarArr[12])).booleanValue()) {
            abstractC3377o = abstractC3377o.d();
        }
        if (!((Boolean) yVar.f32604o.a(yVar, jVarArr[13])).booleanValue() && Intrinsics.a(abstractC3377o, C3376n.f38052k)) {
            return false;
        }
        sb2.append(I(abstractC3377o.b()));
        sb2.append(" ");
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void i(@NotNull RenderingFormat renderingFormat) {
        Intrinsics.checkNotNullParameter(renderingFormat, "<set-?>");
        this.f32556e.i(renderingFormat);
    }

    public final void i0(List<? extends Y> list, StringBuilder sb2) {
        y yVar = this.f32556e;
        if (((Boolean) yVar.f32612w.a(yVar, y.f32565Y[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        for (Y y10 : list) {
            List<p174kotlin.reflect.jvm.internal.impl.types.P> upperBounds = y10.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            for (p174kotlin.reflect.jvm.internal.impl.types.P p10 : CollectionsKt.D(upperBounds)) {
                StringBuilder sb3 = new StringBuilder();
                f name = y10.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                sb3.append(O(name, false));
                sb3.append(" : ");
                Intrinsics.c(p10);
                sb3.append(X(p10));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(I("where"));
        sb2.append(" ");
        CollectionsKt___CollectionsKt.x(arrayList, sb2, ", ", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void j() {
        this.f32556e.j();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void k() {
        this.f32556e.k();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.c> l() {
        return this.f32556e.l();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.renderer.u
    public final void m() {
        this.f32556e.m();
    }

    public final String o(String str) {
        return s().escape(str);
    }

    @NotNull
    public final InterfaceC3029a p() {
        y yVar = this.f32556e;
        return (InterfaceC3029a) yVar.f32591b.a(yVar, y.f32565Y[0]);
    }

    @NotNull
    public final Set<DescriptorRendererModifier> q() {
        y yVar = this.f32556e;
        return (Set) yVar.f32594e.a(yVar, y.f32565Y[3]);
    }

    public final boolean r() {
        y yVar = this.f32556e;
        return ((Boolean) yVar.f32595f.a(yVar, y.f32565Y[4])).booleanValue();
    }

    @NotNull
    public final RenderingFormat s() {
        y yVar = this.f32556e;
        return (RenderingFormat) yVar.f32569D.a(yVar, y.f32565Y[28]);
    }

    @NotNull
    public final m.b t() {
        y yVar = this.f32556e;
        return (m.b) yVar.f32568C.a(yVar, y.f32565Y[27]);
    }

    public final boolean u() {
        y yVar = this.f32556e;
        return ((Boolean) yVar.f32599j.a(yVar, y.f32565Y[8])).booleanValue();
    }

    @NotNull
    public final String w(@NotNull InterfaceC3369g declarationDescriptor) {
        InterfaceC3369g interfaceC3369gE;
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.x(new a(), sb2);
        y yVar = this.f32556e;
        x xVar = yVar.f32592c;
        j<?>[] jVarArr = y.f32565Y;
        if (((Boolean) xVar.a(yVar, jVarArr[1])).booleanValue() && !(declarationDescriptor instanceof C) && !(declarationDescriptor instanceof J) && (interfaceC3369gE = declarationDescriptor.e()) != null && !(interfaceC3369gE instanceof InterfaceC3385x)) {
            sb2.append(" ");
            String str = "defined in";
            Intrinsics.checkNotNullParameter("defined in", "message");
            int i10 = b.f32560a[s().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "<i>defined in</i>";
            }
            sb2.append(str);
            sb2.append(" ");
            d dVarG = i.g(interfaceC3369gE);
            Intrinsics.checkNotNullExpressionValue(dVarG, "getFqName(...)");
            sb2.append(dVarG.c() ? "root package" : G(dVarG));
            if (((Boolean) yVar.f32593d.a(yVar, jVarArr[2])).booleanValue() && (interfaceC3369gE instanceof C) && (declarationDescriptor instanceof InterfaceC3372j)) {
                ((InterfaceC3372j) declarationDescriptor).j().a().getClass();
            }
        }
        return sb2.toString();
    }

    @NotNull
    public final String x(@NotNull c annotation, @Nullable AnnotationUseSiteTarget annotationUseSiteTarget) {
        p174kotlin.reflect.jvm.internal.impl.descriptors.b bVarR;
        List<f0> listH;
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (annotationUseSiteTarget != null) {
            sb2.append(annotationUseSiteTarget.getRenderName() + ':');
        }
        p174kotlin.reflect.jvm.internal.impl.types.P type = annotation.getType();
        sb2.append(X(type));
        y yVar = this.f32556e;
        yVar.getClass();
        j<?>[] jVarArr = y.f32565Y;
        j<?> jVar = jVarArr[38];
        x xVar = yVar.f32579N;
        if (((AnnotationArgumentsRenderingPolicy) xVar.a(yVar, jVar)).getIncludeAnnotationArguments()) {
            Map<f, g<?>> mapA = annotation.a();
            List list = null;
            InterfaceC3364b interfaceC3364bD = ((Boolean) yVar.f32574I.a(yVar, jVarArr[33])).booleanValue() ? Wd.e.d(annotation) : null;
            if (interfaceC3364bD != null && (bVarR = interfaceC3364bD.R()) != null && (listH = bVarR.h()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listH) {
                    if (((f0) obj).u0()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((f0) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = EmptyList.f31207a;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!mapA.containsKey((f) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(q.m(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((f) it2.next()).c() + " = ...");
            }
            Set<Map.Entry<f, g<?>>> setEntrySet = mapA.entrySet();
            ArrayList arrayList5 = new ArrayList(q.m(setEntrySet, 10));
            Iterator<T> it3 = setEntrySet.iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                f fVar = (f) entry.getKey();
                g<?> gVar = (g) entry.getValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(fVar.c());
                sb3.append(" = ");
                sb3.append(!list.contains(fVar) ? A(gVar) : "...");
                arrayList5.add(sb3.toString());
            }
            List listD0 = CollectionsKt.d0(CollectionsKt.V(arrayList5, arrayList4));
            if (((AnnotationArgumentsRenderingPolicy) xVar.a(yVar, y.f32565Y[38])).getIncludeEmptyAnnotationArguments() || !listD0.isEmpty()) {
                CollectionsKt___CollectionsKt.x(listD0, sb2, ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) != 0 ? "" : ")", -1, "...", (124 & 64) != 0 ? null : null);
            }
        }
        if (u() && (A.d(type) || (type.M0().q() instanceof B.b))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    public final void y(StringBuilder sb2, p409zd.a aVar, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (q().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            boolean z10 = aVar instanceof p174kotlin.reflect.jvm.internal.impl.types.P;
            y yVar = this.f32556e;
            Set<p174kotlin.reflect.jvm.internal.impl.name.c> setL = z10 ? yVar.l() : (Set) yVar.f32576K.a(yVar, y.f32565Y[35]);
            Function1 function1 = (Function1) yVar.f32578M.a(yVar, y.f32565Y[37]);
            for (c cVar : aVar.getAnnotations()) {
                if (!CollectionsKt.B(setL, cVar.d()) && !Intrinsics.a(cVar.d(), p.a.f37511s) && (function1 == null || ((Boolean) function1.invoke(cVar)).booleanValue())) {
                    sb2.append(x(cVar, annotationUseSiteTarget));
                    if (((Boolean) yVar.f32575J.a(yVar, y.f32565Y[34])).booleanValue()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    public final void z(InterfaceC3367e interfaceC3367e, StringBuilder sb2) {
        List<Y> listV = interfaceC3367e.v();
        Intrinsics.checkNotNullExpressionValue(listV, "getDeclaredTypeParameters(...)");
        List<Y> parameters = interfaceC3367e.k().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (u() && interfaceC3367e.M() && parameters.size() > listV.size()) {
            sb2.append(" /*captured type parameters: ");
            b0(parameters.subList(listV.size(), parameters.size()), sb2);
            sb2.append("*/");
        }
    }
}
