package p174kotlin.reflect.jvm.internal.impl.renderer;

import Td.i;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.ReversedList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p394yd.C;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.Y;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassifierNamePolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3029a {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class C0407a implements InterfaceC3029a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0407a f32529a = new C0407a();

        private C0407a() {
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.renderer.InterfaceC3029a
        @NotNull
        public final String a(@NotNull InterfaceC3366d classifier, @NotNull t renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            if (classifier instanceof Y) {
                f name = ((Y) classifier).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return renderer.O(name, false);
            }
            d dVarG = i.g(classifier);
            Intrinsics.checkNotNullExpressionValue(dVarG, "getFqName(...)");
            return renderer.G(dVarG);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.a$b */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class b implements InterfaceC3029a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f32530a = new b();

        private b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, yd.d] */
        /* JADX WARN: Type inference failed for: r2v1, types: [yd.g] */
        /* JADX WARN: Type inference failed for: r2v2, types: [yd.g] */
        @Override // p174kotlin.reflect.jvm.internal.impl.renderer.InterfaceC3029a
        @NotNull
        public final String a(@NotNull InterfaceC3366d classifier, @NotNull t renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            if (classifier instanceof Y) {
                f name = ((Y) classifier).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return renderer.O(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(classifier.getName());
                classifier = classifier.e();
            } while (classifier instanceof InterfaceC3364b);
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            return B.b(new ReversedList(arrayList));
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.a$c */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class c implements InterfaceC3029a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f32531a = new c();

        private c() {
        }

        public static String b(InterfaceC3366d interfaceC3366d) {
            String strB;
            f name = interfaceC3366d.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String strA = B.a(name);
            if (interfaceC3366d instanceof Y) {
                return strA;
            }
            InterfaceC3369g interfaceC3369gE = interfaceC3366d.e();
            Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
            if (interfaceC3369gE instanceof InterfaceC3364b) {
                strB = b((InterfaceC3366d) interfaceC3369gE);
            } else if (interfaceC3369gE instanceof C) {
                d dVar = ((C) interfaceC3369gE).d().f32390a;
                Intrinsics.checkNotNullParameter(dVar, "<this>");
                dVar.getClass();
                strB = B.b(d.e(dVar));
            } else {
                strB = null;
            }
            if (strB == null || strB.equals("")) {
                return strA;
            }
            return strB + '.' + strA;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.renderer.InterfaceC3029a
        @NotNull
        public final String a(@NotNull InterfaceC3366d classifier, @NotNull t renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            return b(classifier);
        }
    }

    @NotNull
    String a(@NotNull InterfaceC3366d interfaceC3366d, @NotNull t tVar);
}
