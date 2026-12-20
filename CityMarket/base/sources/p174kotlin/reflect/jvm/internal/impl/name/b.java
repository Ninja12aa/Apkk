package p174kotlin.reflect.jvm.internal.impl.name;

import com.medallia.digital.mobilesdk.W0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: ClassId.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f32384d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f32385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f32386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32387c;

    /* JADX INFO: compiled from: ClassId.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static b a(@NotNull String string, boolean z10) {
            String strO;
            Intrinsics.checkNotNullParameter(string, "string");
            int iE = StringsKt.E(string, '`', 0, false, 6);
            if (iE == -1) {
                iE = string.length();
            }
            int iH = StringsKt.H(iE, 4, string, W0.f24417c);
            String str = "";
            if (iH == -1) {
                strO = n.o(string, "`", "");
            } else {
                String strSubstring = string.substring(0, iH);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strN = n.n(strSubstring, '/', '.');
                String strSubstring2 = string.substring(iH + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                strO = n.o(strSubstring2, "`", "");
                str = strN;
            }
            return new b(new c(str), new c(strO), z10);
        }

        @NotNull
        public static b b(@NotNull c topLevelFqName) {
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            return new b(topLevelFqName.b(), topLevelFqName.f32390a.f());
        }
    }

    public b(@NotNull c packageFqName, @NotNull c relativeClassName, boolean z10) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        this.f32385a = packageFqName;
        this.f32386b = relativeClassName;
        this.f32387c = z10;
        relativeClassName.f32390a.c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull c packageFqName, @NotNull f topLevelName) {
        this(packageFqName, c.a.a(topLevelName), false);
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
        c.f32388c.getClass();
    }

    public static final String c(c cVar) {
        String str = cVar.f32390a.f32394a;
        return StringsKt.C(str, '/') ? Dc.a.j('`', "`", str) : str;
    }

    @NotNull
    public final c a() {
        c cVar = this.f32385a;
        boolean zC = cVar.f32390a.c();
        c cVar2 = this.f32386b;
        if (zC) {
            return cVar2;
        }
        return new c(cVar.f32390a.f32394a + '.' + cVar2.f32390a.f32394a);
    }

    @NotNull
    public final String b() {
        c cVar = this.f32385a;
        boolean zC = cVar.f32390a.c();
        c cVar2 = this.f32386b;
        if (zC) {
            return c(cVar2);
        }
        return n.n(cVar.f32390a.f32394a, '.', '/') + W0.f24417c + c(cVar2);
    }

    @NotNull
    public final b d(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new b(this.f32385a, this.f32386b.a(name), this.f32387c);
    }

    @Nullable
    public final b e() {
        c cVarB = this.f32386b.b();
        if (cVarB.f32390a.c()) {
            return null;
        }
        return new b(this.f32385a, cVarB, this.f32387c);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f32385a, bVar.f32385a) && Intrinsics.a(this.f32386b, bVar.f32386b) && this.f32387c == bVar.f32387c;
    }

    @NotNull
    public final f f() {
        return this.f32386b.f32390a.f();
    }

    public final boolean g() {
        return !this.f32386b.b().f32390a.c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f32387c) + ((this.f32386b.hashCode() + (this.f32385a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        if (!this.f32385a.f32390a.c()) {
            return b();
        }
        return W0.f24417c + b();
    }
}
