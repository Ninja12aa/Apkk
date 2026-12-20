package p174kotlin.reflect.jvm.internal.impl.builtins.functions;

import androidx.camera.camera2.pipe.internal.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.text.n;

/* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f31492c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final f f31493d = new f(p.g(e.a.f31488c, e.d.f31491c, e.b.f31489c, e.c.f31490c));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<e> f31494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f31495b;

    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final e f31496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31497b;

        public b(@NotNull e kind, int i10) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.f31496a = kind;
            this.f31497b = i10;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f31496a, bVar.f31496a) && this.f31497b == bVar.f31497b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f31497b) + (this.f31496a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("KindWithArity(kind=");
            sb2.append(this.f31496a);
            sb2.append(", arity=");
            return j.o(sb2, this.f31497b, ')');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull List<? extends e> kinds) {
        Intrinsics.checkNotNullParameter(kinds, "kinds");
        this.f31494a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            c cVar = ((e) obj).f31486a;
            Object arrayList = linkedHashMap.get(cVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVar, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f31495b = linkedHashMap;
    }

    @Nullable
    public final b a(@NotNull String className, @NotNull c packageFqName) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        List<e> list = (List) this.f31495b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (e eVar : list) {
            int i10 = 0;
            if (n.q(className, eVar.f31487b, false)) {
                String strSubstring = className.substring(eVar.f31487b.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (strSubstring.length() == 0) {
                    numValueOf = null;
                    break;
                }
                int length = strSubstring.length();
                int i11 = 0;
                while (true) {
                    if (i10 >= length) {
                        numValueOf = Integer.valueOf(i11);
                        break;
                    }
                    int iCharAt = strSubstring.charAt(i10) - '0';
                    if (iCharAt < 0 || iCharAt >= 10) {
                        numValueOf = null;
                        break;
                    }
                    i11 = (i11 * 10) + iCharAt;
                    i10++;
                }
                if (numValueOf != null) {
                    return new b(eVar, numValueOf.intValue());
                }
            }
        }
        return null;
    }
}
