package Zd;

import androidx.datastore.preferences.protobuf.C1443e;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f10381c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10382d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f10385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f10386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f10387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f10388j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f10389k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final d f10390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final d f10391m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final d f10392n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final d f10393o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final d f10394p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final ArrayList f10395q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final ArrayList f10396r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<c> f10397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10398b;

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: Zd.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MemberScope.kt */
        public static final class C0144a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f10399a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public final String f10400b;

            public C0144a(int i10, @NotNull String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.f10399a = i10;
                this.f10400b = name;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a.C0144a c0144a;
        a.C0144a c0144a2;
        int i10 = 1 << 1;
        int i11 = i10 << 1;
        f10383e = i10;
        int i12 = i10 << 2;
        f10384f = i11;
        int i13 = i10 << 3;
        f10385g = i12;
        int i14 = i10 << 4;
        f10386h = i13;
        f10387i = i14;
        int i15 = (i10 << 5) - 1;
        f10388j = i15;
        int i16 = 1 | i10 | i11;
        f10389k = i16;
        f10390l = new d(i15, null, 2, null);
        f10391m = new d(i13 | i14, null, 2, null);
        new d(1, null, 2, null);
        new d(i10, null, 2, null);
        new d(i11, null, 2, null);
        f10392n = new d(i16, null, 2, null);
        new d(i12, null, 2, null);
        f10393o = new d(i13, null, 2, null);
        f10394p = new d(i14, null, 2, null);
        new d(i10 | i13 | i14, null, 2, null);
        Field[] fields = d.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                String name = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                c0144a2 = new a.C0144a(dVar.f10398b, name);
            } else {
                c0144a2 = null;
            }
            if (c0144a2 != null) {
                arrayList2.add(c0144a2);
            }
        }
        f10395q = arrayList2;
        Field[] fields2 = d.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics.a(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                c0144a = new a.C0144a(iIntValue, name2);
            } else {
                c0144a = null;
            }
            if (c0144a != null) {
                arrayList5.add(c0144a);
            }
        }
        f10396r = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(int i10, @NotNull List<? extends c> excludes) {
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        this.f10397a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((c) it.next()).a();
        }
        this.f10398b = i10;
    }

    public d(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? EmptyList.f31207a : list);
    }

    public final boolean a(int i10) {
        return (i10 & this.f10398b) != 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        d dVar = (d) obj;
        return Intrinsics.a(this.f10397a, dVar.f10397a) && this.f10398b == dVar.f10398b;
    }

    public final int hashCode() {
        return (this.f10397a.hashCode() * 31) + this.f10398b;
    }

    @NotNull
    public final String toString() {
        Object next;
        Iterator it = f10395q.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C0144a) next).f10399a != this.f10398b);
        a.C0144a c0144a = (a.C0144a) next;
        String strN = c0144a != null ? c0144a.f10400b : null;
        if (strN == null) {
            ArrayList<a.C0144a> arrayList = f10396r;
            ArrayList arrayList2 = new ArrayList();
            for (a.C0144a c0144a2 : arrayList) {
                String str = a(c0144a2.f10399a) ? c0144a2.f10400b : null;
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            strN = CollectionsKt.N(arrayList2, " | ", null, null, 0, null, 62);
        }
        StringBuilder sbQ = C1443e.q("DescriptorKindFilter(", strN, ", ");
        sbQ.append(this.f10397a);
        sbQ.append(')');
        return sbQ.toString();
    }
}
