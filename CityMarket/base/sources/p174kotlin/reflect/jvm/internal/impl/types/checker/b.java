package p174kotlin.reflect.jvm.internal.impl.types.checker;

import Kd.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p125he.c;
import p125he.e;
import p125he.f;
import p125he.g;
import p125he.h;
import p125he.j;
import p125he.k;
import p125he.l;
import p125he.m;
import p125he.n;
import p141ie.d;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3044e;
import p174kotlin.reflect.jvm.internal.impl.types.C;
import p174kotlin.reflect.jvm.internal.impl.types.C3038b0;
import p174kotlin.reflect.jvm.internal.impl.types.C3040c0;
import p174kotlin.reflect.jvm.internal.impl.types.C3064w;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.G;
import p174kotlin.reflect.jvm.internal.impl.types.O;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.i0;
import p174kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import p174kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.r0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p378xd.p;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.r;

/* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface b extends l, n {

    /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
    public static final class a {
        public static boolean A(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof p0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
            }
            InterfaceC3366d interfaceC3366dQ = ((p0) receiver).q();
            InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
            if (interfaceC3364b == null) {
                return false;
            }
            Intrinsics.checkNotNullParameter(interfaceC3364b, "<this>");
            return (interfaceC3364b.l() != Modality.FINAL || interfaceC3364b.f() == ClassKind.ENUM_CLASS || interfaceC3364b.f() == ClassKind.ENUM_ENTRY || interfaceC3364b.f() == ClassKind.ANNOTATION_CLASS) ? false : true;
        }

        public static boolean B(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                return ((p0) receiver).r();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean C(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                return A.d((P) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean D(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                InterfaceC3366d interfaceC3366dQ = ((p0) receiver).q();
                InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
                return (interfaceC3364b != null ? interfaceC3364b.z0() : null) instanceof r;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean E(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                return receiver instanceof IntegerLiteralTypeConstructor;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean F(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                return receiver instanceof O;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean G(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return (receiver instanceof Y) && ((Y) receiver).N0();
        }

        public static boolean H(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                return p378xd.j.I((p0) receiver, p.a.f37492c);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean I(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                return D0.g((P) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean J(@NotNull g receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                return p378xd.j.H((P) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean K(@NotNull p125he.b receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).f32763g;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean L(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                return receiver instanceof i;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean M(@NotNull p125he.i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof w0) {
                return ((w0) receiver).c();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean N(@NotNull f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof Y) {
                P p10 = (P) receiver;
                Intrinsics.checkNotNullParameter(p10, "<this>");
                return (p10 instanceof AbstractC3044e) || ((p10 instanceof C3064w) && (((C3064w) p10).f32850b instanceof AbstractC3044e));
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean O(@NotNull f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof Y) {
                P p10 = (P) receiver;
                Intrinsics.checkNotNullParameter(p10, "<this>");
                return (p10 instanceof i0) || ((p10 instanceof C3064w) && (((C3064w) p10).f32850b instanceof i0));
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static Y P(@NotNull c receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof G) {
                return ((G) receiver).f32697b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @Nullable
        public static F0 Q(@NotNull p125he.b receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).f32760d;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static F0 R(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof F0) {
                return C3040c0.a((F0) receiver, false);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static Y S(@NotNull C3064w receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return receiver.f32850b;
        }

        public static int T(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                return ((p0) receiver).getParameters().size();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static Set U(@NotNull b bVar, @NotNull f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            p0 p0VarD = bVar.d(receiver);
            if (p0VarD instanceof IntegerLiteralTypeConstructor) {
                return ((IntegerLiteralTypeConstructor) p0VarD).f32635c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static w0 V(@NotNull Ud.b receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof n) {
                return ((n) receiver).f32769a;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static c W(@NotNull b bVar, @NotNull f type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (type instanceof Y) {
                r0.a aVar = r0.f32832b;
                P kotlinType = (P) type;
                aVar.getClass();
                Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
                return new c(bVar, aVar.a(kotlinType.M0(), kotlinType.K0()).c());
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(type);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, type.getClass(), sb2).toString());
        }

        @NotNull
        public static Collection X(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                Collection<P> collectionN = ((p0) receiver).n();
                Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
                return collectionN;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static p0 Y(@NotNull f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof Y) {
                return ((Y) receiver).M0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static n Z(@NotNull p125he.b receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).f32759c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean a(@NotNull j c10, @NotNull j c11) {
            Intrinsics.checkNotNullParameter(c10, "c1");
            Intrinsics.checkNotNullParameter(c11, "c2");
            if (!(c10 instanceof p0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(c10);
                sb2.append(", ");
                throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, c10.getClass(), sb2).toString());
            }
            if (c11 instanceof p0) {
                return Intrinsics.a(c10, c11);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(c11);
            sb3.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, c11.getClass(), sb3).toString());
        }

        @NotNull
        public static Y a0(@NotNull c receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof G) {
                return ((G) receiver).f32698c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static int b(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                return ((P) receiver).K0().size();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static e b0(@NotNull b bVar, @NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof f) {
                return bVar.D((f) receiver);
            }
            if (!(receiver instanceof c)) {
                throw new IllegalStateException("sealed");
            }
            c cVar = (c) receiver;
            return bVar.j(bVar.D(bVar.X(cVar)), bVar.D(bVar.k0(cVar)));
        }

        @NotNull
        public static h c(@NotNull f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof Y) {
                return (h) receiver;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static Y c0(@NotNull f receiver, boolean z10) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof Y) {
                return ((Y) receiver).Q0(z10);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @Nullable
        public static p125he.b d(@NotNull b bVar, @NotNull g receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof Y) {
                if (receiver instanceof C3038b0) {
                    return bVar.M(((C3038b0) receiver).f32748b);
                }
                if (receiver instanceof i) {
                    return (i) receiver;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @Nullable
        public static C3064w e(@NotNull f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof Y) {
                if (receiver instanceof C3064w) {
                    return (C3064w) receiver;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @Nullable
        public static C f(@NotNull G receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof C) {
                return (C) receiver;
            }
            return null;
        }

        @Nullable
        public static G g(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                F0 f0P0 = ((P) receiver).P0();
                if (f0P0 instanceof G) {
                    return (G) f0P0;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @Nullable
        public static Y h(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                F0 f0P0 = ((P) receiver).P0();
                if (f0P0 instanceof Y) {
                    return (Y) f0P0;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static y0 i(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                return d.a((P) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Code duplicated, block: B:6:0x002d  */
        @Nullable
        public static Y j(@NotNull f type, @NotNull CaptureStatus status) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(status, "status");
            if (!(type instanceof Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(type);
                sb2.append(", ");
                throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, type.getClass(), sb2).toString());
            }
            Y type2 = (Y) type;
            Intrinsics.checkNotNullParameter(type2, "type");
            Intrinsics.checkNotNullParameter(status, "status");
            if (type2.K0().size() != type2.M0().getParameters().size()) {
                arrayList = null;
            } else {
                List<w0> listK0 = type2.K0();
                List<w0> list = listK0;
                if ((list instanceof Collection) && list.isEmpty()) {
                    arrayList = null;
                } else {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((w0) it.next()).a() != Variance.INVARIANT) {
                            List<p394yd.Y> parameters = type2.M0().getParameters();
                            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                            ArrayList<Pair> arrayListN0 = CollectionsKt.n0(list, parameters);
                            arrayList = new ArrayList(q.m(arrayListN0, 10));
                            for (Pair pair : arrayListN0) {
                                w0 w0VarA = (w0) pair.f31174a;
                                p394yd.Y y10 = (p394yd.Y) pair.f31175b;
                                if (w0VarA.a() != Variance.INVARIANT) {
                                    F0 f0P0 = (w0VarA.c() || w0VarA.a() != Variance.IN_VARIANCE) ? null : w0VarA.getType().P0();
                                    Intrinsics.c(y10);
                                    w0VarA = d.a(new i(status, f0P0, w0VarA, y10));
                                }
                                arrayList.add(w0VarA);
                            }
                            TypeSubstitutor typeSubstitutorC = r0.f32832b.a(type2.M0(), arrayList).c();
                            int size = listK0.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                w0 w0Var = listK0.get(i10);
                                w0 w0Var2 = (w0) arrayList.get(i10);
                                if (w0Var.a() != Variance.INVARIANT) {
                                    List<P> upperBounds = type2.M0().getParameters().get(i10).getUpperBounds();
                                    Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                                    ArrayList supertypes = new ArrayList();
                                    Iterator<T> it2 = upperBounds.iterator();
                                    while (it2.hasNext()) {
                                        supertypes.add(f.a.f32755a.a(typeSubstitutorC.h(Variance.INVARIANT, (P) it2.next()).P0()));
                                    }
                                    if (!w0Var.c() && w0Var.a() == Variance.OUT_VARIANCE) {
                                        supertypes.add(f.a.f32755a.a(w0Var.getType().P0()));
                                    }
                                    P type3 = w0Var2.getType();
                                    Intrinsics.d(type3, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                                    n nVar = ((i) type3).f32759c;
                                    nVar.getClass();
                                    Intrinsics.checkNotNullParameter(supertypes, "supertypes");
                                    nVar.f32770b = new l(supertypes);
                                }
                            }
                        }
                    }
                    arrayList = null;
                }
            }
            if (arrayList != null) {
                return T.e(type2.L0(), type2.M0(), arrayList, type2.N0(), null);
            }
            return null;
        }

        @NotNull
        public static CaptureStatus k(@NotNull p125he.b receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).f32758b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static F0 l(@NotNull b bVar, @NotNull g lowerBound, @NotNull g upperBound) {
            Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
            Intrinsics.checkNotNullParameter(upperBound, "upperBound");
            if (!(lowerBound instanceof Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(bVar);
                sb2.append(", ");
                throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, bVar.getClass(), sb2).toString());
            }
            if (upperBound instanceof Y) {
                return T.b((Y) lowerBound, (Y) upperBound);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(bVar);
            sb3.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, bVar.getClass(), sb3).toString());
        }

        @NotNull
        public static p125he.i m(@NotNull e receiver, int i10) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                return ((P) receiver).K0().get(i10);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static List n(@NotNull e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof P) {
                return ((P) receiver).K0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static k o(@NotNull j receiver, int i10) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                p394yd.Y y10 = ((p0) receiver).getParameters().get(i10);
                Intrinsics.checkNotNullExpressionValue(y10, "get(...)");
                return y10;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static List p(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                List<p394yd.Y> parameters = ((p0) receiver).getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                return parameters;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @Nullable
        public static F0 q(@NotNull b bVar, @NotNull p125he.i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (bVar.f0(receiver)) {
                return null;
            }
            if (receiver instanceof w0) {
                return ((w0) receiver).getType().P0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @Nullable
        public static p394yd.Y r(@NotNull p125he.p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof q) {
                return ((q) receiver).a();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @Nullable
        public static p394yd.Y s(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                InterfaceC3366d interfaceC3366dQ = ((p0) receiver).q();
                if (interfaceC3366dQ instanceof p394yd.Y) {
                    return (p394yd.Y) interfaceC3366dQ;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static TypeVariance t(@NotNull p125he.i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof w0) {
                Variance varianceA = ((w0) receiver).a();
                Intrinsics.checkNotNullExpressionValue(varianceA, "getProjectionKind(...)");
                return m.a(varianceA);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        @NotNull
        public static TypeVariance u(@NotNull k receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p394yd.Y) {
                Variance varianceO = ((p394yd.Y) receiver).o();
                Intrinsics.checkNotNullExpressionValue(varianceO, "getVariance(...)");
                return m.a(varianceO);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean v(@NotNull P receiver, @NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            if (receiver != null) {
                return receiver.getAnnotations().M0(fqName);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean w(@NotNull k receiver, @Nullable j jVar) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof p394yd.Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
            }
            p394yd.Y y10 = (p394yd.Y) receiver;
            if (jVar == null ? true : jVar instanceof p0) {
                return d.h(y10, (p0) jVar, 4);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(y10);
            sb3.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, y10.getClass(), sb3).toString());
        }

        public static boolean x(@NotNull f a10, @NotNull f b10) {
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(b10, "b");
            if (!(a10 instanceof Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(a10);
                sb2.append(", ");
                throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, a10.getClass(), sb2).toString());
            }
            if (b10 instanceof Y) {
                return ((Y) a10).K0() == ((Y) b10).K0();
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(b10);
            sb3.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, b10.getClass(), sb3).toString());
        }

        public static boolean y(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                return p378xd.j.I((p0) receiver, p.a.f37490b);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }

        public static boolean z(@NotNull j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof p0) {
                return ((p0) receiver).q() instanceof InterfaceC3364b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb2).toString());
        }
    }

    @NotNull
    Y D(@NotNull f fVar);

    @Nullable
    Y S(@NotNull P p10);

    @NotNull
    Y X(@NotNull c cVar);

    @NotNull
    F0 j(@NotNull g gVar, @NotNull g gVar2);

    @NotNull
    Y k0(@NotNull c cVar);
}
