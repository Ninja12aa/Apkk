package p173ke;

import java.util.Arrays;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.text.Regex;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final f f31115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Regex f31116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Collection<f> f31117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function1<e, String> f31118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final f[] f31119e;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f31120a = new a();

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((e) obj, "<this>");
            return null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f31121a = new b();

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((e) obj, "<this>");
            return null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f31122a = new c();

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((e) obj, "<this>");
            return null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Collection<f> nameList, @NotNull f[] checks, @NotNull Function1<? super e, String> additionalChecks) {
        this((f) null, (Regex) null, nameList, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.checkNotNullParameter(nameList, "nameList");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ h(Collection collection, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Collection<f>) collection, fVarArr, (Function1<? super e, String>) ((i10 & 4) != 0 ? c.f31122a : function1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h(f fVar, Regex regex, Collection<f> collection, Function1<? super e, String> function1, f... fVarArr) {
        this.f31115a = fVar;
        this.f31116b = regex;
        this.f31117c = collection;
        this.f31118d = function1;
        this.f31119e = fVarArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull f name, @NotNull f[] checks, @NotNull Function1<? super e, String> additionalChecks) {
        this(name, (Regex) null, (Collection<f>) null, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ h(f fVar, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, fVarArr, (Function1<? super e, String>) ((i10 & 4) != 0 ? a.f31120a : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Regex regex, @NotNull f[] checks, @NotNull Function1<? super e, String> additionalChecks) {
        this((f) null, regex, (Collection<f>) null, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ h(Regex regex, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(regex, fVarArr, (Function1<? super e, String>) ((i10 & 4) != 0 ? b.f31121a : function1));
    }
}
