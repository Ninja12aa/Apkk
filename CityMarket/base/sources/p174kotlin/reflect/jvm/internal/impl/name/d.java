package p174kotlin.reflect.jvm.internal.impl.name;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: FqNameUnsafe.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f32392e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final f f32393f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f32394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public transient c f32395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public transient d f32396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public transient f f32397d;

    /* JADX INFO: compiled from: FqNameUnsafe.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        f fVarL = f.l("<root>");
        Intrinsics.checkNotNullExpressionValue(fVarL, "special(...)");
        f32393f = fVarL;
        Intrinsics.checkNotNullExpressionValue(Pattern.compile("\\."), "compile(...)");
    }

    public d(@NotNull String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f32394a = fqName;
    }

    public d(@NotNull String fqName, @NotNull c safe) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(safe, "safe");
        this.f32394a = fqName;
        this.f32395b = safe;
    }

    private d(String str, d dVar, f fVar) {
        this.f32394a = str;
        this.f32396c = dVar;
        this.f32397d = fVar;
    }

    public /* synthetic */ d(String str, d dVar, f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, dVar, fVar);
    }

    public static final List<f> e(d dVar) {
        if (dVar.c()) {
            return new ArrayList();
        }
        d dVar2 = dVar.f32396c;
        if (dVar2 == null) {
            if (dVar.c()) {
                throw new IllegalStateException("root");
            }
            dVar.b();
            dVar2 = dVar.f32396c;
            Intrinsics.c(dVar2);
        }
        List<f> listE = e(dVar2);
        listE.add(dVar.f());
        return listE;
    }

    @NotNull
    public final d a(@NotNull f name) {
        String strC;
        Intrinsics.checkNotNullParameter(name, "name");
        if (c()) {
            strC = name.c();
        } else {
            strC = this.f32394a + '.' + name.c();
        }
        Intrinsics.c(strC);
        return new d(strC, this, name);
    }

    public final void b() {
        String str = this.f32394a;
        int length = str.length() - 1;
        boolean z10 = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z10) {
                break;
            }
            if (cCharAt == '`') {
                z10 = !z10;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        if (length < 0) {
            this.f32397d = f.f(str);
            this.f32396c = c.f32389d.f32390a;
            return;
        }
        String strSubstring = str.substring(length + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        this.f32397d = f.f(strSubstring);
        String strSubstring2 = str.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        this.f32396c = new d(strSubstring2);
    }

    public final boolean c() {
        return this.f32394a.length() == 0;
    }

    public final boolean d() {
        return this.f32395b != null || StringsKt.E(this.f32394a, '<', 0, false, 6) < 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Intrinsics.a(this.f32394a, ((d) obj).f32394a);
        }
        return false;
    }

    @NotNull
    public final f f() {
        f fVar = this.f32397d;
        if (fVar != null) {
            return fVar;
        }
        if (c()) {
            throw new IllegalStateException("root");
        }
        b();
        f fVar2 = this.f32397d;
        Intrinsics.c(fVar2);
        return fVar2;
    }

    @NotNull
    public final c g() {
        c cVar = this.f32395b;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f32395b = cVar2;
        return cVar2;
    }

    public final int hashCode() {
        return this.f32394a.hashCode();
    }

    @NotNull
    public final String toString() {
        if (!c()) {
            return this.f32394a;
        }
        String strC = f32393f.c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        return strC;
    }
}
