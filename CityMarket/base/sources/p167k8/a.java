package p167k8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k8.a.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p072e8.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointQuadTree.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010#\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0003\u0018\u0000 (*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0002'(B\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB)\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\u000fJ\u0013\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J%\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0015H\u0002J\u0013\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0002\u0010\u001fJ%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\u0015J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010$\u001a\u00020\u0005J\u001e\u0010\"\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/google/maps/android/quadtree/PointQuadTree;", "T", "Lcom/google/maps/android/quadtree/PointQuadTree$Item;", "", "mBounds", "Lcom/google/maps/android/geometry/Bounds;", "mDepth", "", "<init>", "(Lcom/google/maps/android/geometry/Bounds;I)V", "minX", "", "maxX", "minY", "maxY", "(DDDD)V", "mItems", "", "mChildren", "", "add", "", "item", "(Lcom/google/maps/android/quadtree/PointQuadTree$Item;)V", "insert", "x", "y", "(DDLcom/google/maps/android/quadtree/PointQuadTree$Item;)V", "split", "remove", "", "(Lcom/google/maps/android/quadtree/PointQuadTree$Item;)Z", "(DDLcom/google/maps/android/quadtree/PointQuadTree$Item;)Z", "clear", "search", "", "searchBounds", "results", "", "Item", "Companion", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a<T extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p119h8.a f31071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public LinkedHashSet f31073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public ArrayList f31074d;

    /* JADX INFO: renamed from: k8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PointQuadTree.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/google/maps/android/quadtree/PointQuadTree$Companion;", "", "<init>", "()V", "MAX_ELEMENTS", "", "MAX_DEPTH", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class C0383a {
        private C0383a() {
        }

        public /* synthetic */ C0383a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PointQuadTree.kt */
    public interface b {
        @NotNull
        /* JADX INFO: renamed from: a */
        p119h8.b getF28807b();
    }

    static {
        new C0383a(null);
    }

    public a(double d10, double d11, double d12, double d13) {
        this(new p119h8.a(d10, d11, d12, d13), 0, 2, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull p119h8.a mBounds) {
        this(mBounds, 0, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(mBounds, "mBounds");
    }

    public a(@NotNull p119h8.a mBounds, int i10) {
        Intrinsics.checkNotNullParameter(mBounds, "mBounds");
        this.f31071a = mBounds;
        this.f31072b = i10;
    }

    public /* synthetic */ a(p119h8.a aVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i11 & 2) != 0 ? 0 : i10);
    }

    public final void a(double d10, double d11, T t10) {
        int i10;
        ArrayList arrayList = this.f31074d;
        p119h8.a aVar = this.f31071a;
        if (arrayList != null) {
            double d12 = aVar.f28702f;
            double d13 = aVar.f28701e;
            if (d11 < d12) {
                if (d10 < d13) {
                    ((a) arrayList.get(0)).a(d10, d11, t10);
                    return;
                } else {
                    ((a) arrayList.get(1)).a(d10, d11, t10);
                    return;
                }
            }
            if (d10 < d13) {
                ((a) arrayList.get(2)).a(d10, d11, t10);
                return;
            } else {
                ((a) arrayList.get(3)).a(d10, d11, t10);
                return;
            }
        }
        if (this.f31073c == null) {
            this.f31073c = new LinkedHashSet();
        }
        LinkedHashSet linkedHashSet = this.f31073c;
        Intrinsics.c(linkedHashSet);
        linkedHashSet.add(t10);
        LinkedHashSet linkedHashSet2 = this.f31073c;
        Intrinsics.c(linkedHashSet2);
        if (linkedHashSet2.size() <= 50 || (i10 = this.f31072b) >= 40) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(4);
        this.f31074d = arrayList2;
        int i11 = i10 + 1;
        arrayList2.add(new a(new p119h8.a(aVar.f28697a, aVar.f28701e, aVar.f28699c, aVar.f28702f), i11));
        ArrayList arrayList3 = this.f31074d;
        Intrinsics.c(arrayList3);
        arrayList3.add(new a(new p119h8.a(aVar.f28701e, aVar.f28698b, aVar.f28699c, aVar.f28702f), i11));
        ArrayList arrayList4 = this.f31074d;
        Intrinsics.c(arrayList4);
        arrayList4.add(new a(new p119h8.a(aVar.f28697a, aVar.f28701e, aVar.f28702f, aVar.f28700d), i11));
        ArrayList arrayList5 = this.f31074d;
        Intrinsics.c(arrayList5);
        arrayList5.add(new a(new p119h8.a(aVar.f28701e, aVar.f28698b, aVar.f28702f, aVar.f28700d), i11));
        LinkedHashSet<b> linkedHashSet3 = this.f31073c;
        this.f31073c = null;
        if (linkedHashSet3 != null) {
            for (b bVar : linkedHashSet3) {
                a(bVar.getF28807b().f28703a, bVar.getF28807b().f28704b, bVar);
            }
        }
    }

    public final void b(@NotNull c.a item) {
        Intrinsics.checkNotNullParameter(item, "item");
        p151j8.a aVar = item.f26819b;
        if (this.f31071a.a(aVar.f28703a, aVar.f28704b)) {
            c(aVar.f28703a, aVar.f28704b, item);
        }
    }

    public final boolean c(double d10, double d11, c.a aVar) {
        ArrayList arrayList = this.f31074d;
        if (arrayList == null) {
            LinkedHashSet linkedHashSet = this.f31073c;
            if (linkedHashSet == null) {
                return false;
            }
            return linkedHashSet.remove(aVar);
        }
        p119h8.a aVar2 = this.f31071a;
        double d12 = aVar2.f28702f;
        double d13 = aVar2.f28701e;
        if (d11 < d12) {
            return d10 < d13 ? ((a) arrayList.get(0)).c(d10, d11, aVar) : ((a) arrayList.get(1)).c(d10, d11, aVar);
        }
        return d10 < d13 ? ((a) arrayList.get(2)).c(d10, d11, aVar) : ((a) arrayList.get(3)).c(d10, d11, aVar);
    }

    @NotNull
    public final ArrayList d(@NotNull p119h8.a searchBounds) {
        Intrinsics.checkNotNullParameter(searchBounds, "searchBounds");
        ArrayList arrayList = new ArrayList();
        e(searchBounds, arrayList);
        return arrayList;
    }

    public final void e(p119h8.a aVar, ArrayList arrayList) {
        p119h8.a bounds = this.f31071a;
        if (bounds.b(aVar)) {
            ArrayList arrayList2 = this.f31074d;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).e(aVar, arrayList);
                }
                return;
            }
            if (this.f31073c != null) {
                Intrinsics.checkNotNullParameter(bounds, "bounds");
                if (bounds.f28697a >= aVar.f28697a && bounds.f28698b <= aVar.f28698b && bounds.f28699c >= aVar.f28699c && bounds.f28700d <= aVar.f28700d) {
                    LinkedHashSet linkedHashSet = this.f31073c;
                    Intrinsics.c(linkedHashSet);
                    arrayList.addAll(linkedHashSet);
                    return;
                }
                LinkedHashSet<b> linkedHashSet2 = this.f31073c;
                Intrinsics.c(linkedHashSet2);
                for (b bVar : linkedHashSet2) {
                    p119h8.b point = bVar.getF28807b();
                    Intrinsics.checkNotNullParameter(point, "point");
                    if (aVar.a(point.f28703a, point.f28704b)) {
                        arrayList.add(bVar);
                    }
                }
            }
        }
    }
}
