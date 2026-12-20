package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3023d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3024e<Object, Object> f31735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap<A, List<Object>> f31736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f31737c;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.d$a */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public final class a extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C3023d f31738d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3023d c3023d, A signature) {
            super(c3023d, signature);
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.f31738d = c3023d;
        }

        public final x.a c(int i10, p174kotlin.reflect.jvm.internal.impl.name.b classId, Dd.b source) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(source, "source");
            A.f31711b.getClass();
            A aE = A.a.e(this.f31739a, i10);
            C3023d c3023d = this.f31738d;
            List<Object> arrayList = c3023d.f31736b.get(aE);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c3023d.f31736b.put(aE, arrayList);
            }
            return c3023d.f31735a.s(classId, source, arrayList);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.d$b */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public class b implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final A f31739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<Object> f31740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C3023d f31741c;

        public b(C3023d c3023d, A signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.f31741c = c3023d;
            this.f31739a = signature;
            this.f31740b = new ArrayList<>();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.c
        public final void a() {
            ArrayList<Object> arrayList = this.f31740b;
            if (arrayList.isEmpty()) {
                return;
            }
            this.f31741c.f31736b.put(this.f31739a, arrayList);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.c
        public final x.a b(p174kotlin.reflect.jvm.internal.impl.name.b classId, Dd.b source) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(source, "source");
            return this.f31741c.f31735a.s(classId, source, this.f31740b);
        }
    }

    public C3023d(AbstractC3024e<Object, Object> abstractC3024e, HashMap<A, List<Object>> map, x xVar, HashMap<A, Object> map2, HashMap<A, Object> map3) {
        this.f31735a = abstractC3024e;
        this.f31736b = map;
        this.f31737c = xVar;
    }

    public final a a(f name, String desc) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        A.a aVar = A.f31711b;
        String strC = name.c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        aVar.getClass();
        return new a(this, A.a.d(strC, desc));
    }
}
