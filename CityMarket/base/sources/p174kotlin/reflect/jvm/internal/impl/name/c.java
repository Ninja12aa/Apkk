package p174kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: FqName.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f32388c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final c f32389d = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f32390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public transient c f32391b;

    /* JADX INFO: compiled from: FqName.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static c a(@NotNull f shortName) {
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            d.f32392e.getClass();
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            String strC = shortName.c();
            Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
            return new c(new d(strC, c.f32389d.f32390a, shortName, null));
        }
    }

    public c(@NotNull String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f32390a = new d(fqName, this);
    }

    public c(@NotNull d fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f32390a = fqName;
    }

    private c(d dVar, c cVar) {
        this.f32390a = dVar;
        this.f32391b = cVar;
    }

    @NotNull
    public final c a(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c(this.f32390a.a(name), this);
    }

    @NotNull
    public final c b() {
        c cVar = this.f32391b;
        if (cVar != null) {
            return cVar;
        }
        d dVar = this.f32390a;
        if (dVar.c()) {
            throw new IllegalStateException("root");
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
        c cVar2 = new c(dVar2);
        this.f32391b = cVar2;
        return cVar2;
    }

    public final boolean c(@NotNull f segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        d dVar = this.f32390a;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (dVar.c()) {
            return false;
        }
        String str = dVar.f32394a;
        int iE = StringsKt.E(str, '.', 0, false, 6);
        if (iE == -1) {
            iE = str.length();
        }
        int i10 = iE;
        String strC = segment.c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        return i10 == strC.length() && n.l(dVar.f32394a, 0, false, strC, 0, i10);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return Intrinsics.a(this.f32390a, ((c) obj).f32390a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f32390a.f32394a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.f32390a.toString();
    }
}
