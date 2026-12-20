package p385y4;

import com.medallia.digital.mobilesdk.S0;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: RecommendationFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0017\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001d\u001e\u001fB1\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\b\u0010\tB)\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u000bJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\"\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006 "}, d2 = {"Lcom/emarsys/predict/api/model/RecommendationFilter;", "", S0.f24292a, "", "field", "comparison", "expectations", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "expectation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getField", "setField", "getComparison", "setComparison", "getExpectations", "()Ljava/util/List;", "setExpectations", "(Ljava/util/List;)V", "equals", "", "other", "hashCode", "", "Companion", "Exclude", "Include", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f37827e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<String> f37831d;

    /* JADX INFO: compiled from: RecommendationFilter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/predict/api/model/RecommendationFilter$Companion;", "", "<init>", "()V", "IS", "", "IN", "HAS", "OVERLAPS", "include", "Lcom/emarsys/predict/api/model/RecommendationFilter$Include;", "field", "exclude", "Lcom/emarsys/predict/api/model/RecommendationFilter$Exclude;", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RecommendationFilter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000f\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/emarsys/predict/api/model/RecommendationFilter$Exclude;", "", "field", "", "<init>", "(Ljava/lang/String;)V", "getField", "()Ljava/lang/String;", "isValue", "Lcom/emarsys/predict/api/model/RecommendationFilter;", "value", "inValues", "values", "", "hasValue", "overlapsValues", "Companion", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f37832b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f37833a;

        /* JADX INFO: compiled from: RecommendationFilter.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/emarsys/predict/api/model/RecommendationFilter$Exclude$Companion;", "", "<init>", "()V", "TYPE", "", "exclude", "Lcom/emarsys/predict/api/model/RecommendationFilter$Exclude;", "field", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private b(String str) {
            this.f37833a = str;
        }

        public /* synthetic */ b(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }
    }

    /* JADX INFO: compiled from: RecommendationFilter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000f\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/emarsys/predict/api/model/RecommendationFilter$Include;", "", "field", "", "<init>", "(Ljava/lang/String;)V", "getField", "()Ljava/lang/String;", "isValue", "Lcom/emarsys/predict/api/model/RecommendationFilter;", "value", "inValues", "values", "", "hasValue", "overlapsValues", "Companion", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f37834b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f37835a;

        /* JADX INFO: compiled from: RecommendationFilter.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/emarsys/predict/api/model/RecommendationFilter$Include$Companion;", "", "<init>", "()V", "TYPE", "", "include", "Lcom/emarsys/predict/api/model/RecommendationFilter$Include;", "field", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private c(String str) {
            this.f37835a = str;
        }

        public /* synthetic */ c(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }
    }

    public d(@NotNull String type, @NotNull String field, @NotNull String comparison, @NotNull String expectation) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(comparison, "comparison");
        Intrinsics.checkNotNullParameter(expectation, "expectation");
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.f37828a = type;
        Intrinsics.checkNotNullParameter(field, "<set-?>");
        this.f37829b = field;
        Intrinsics.checkNotNullParameter(comparison, "<set-?>");
        this.f37830c = comparison;
        List<String> listC = C2979o.c(expectation);
        Intrinsics.checkNotNullParameter(listC, "<set-?>");
        this.f37831d = listC;
    }

    public d(@NotNull String type, @NotNull String field, @NotNull String comparison, @NotNull List<String> expectations) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(comparison, "comparison");
        Intrinsics.checkNotNullParameter(expectations, "expectations");
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.f37828a = type;
        Intrinsics.checkNotNullParameter(field, "<set-?>");
        this.f37829b = field;
        Intrinsics.checkNotNullParameter(comparison, "<set-?>");
        this.f37830c = comparison;
        Intrinsics.checkNotNullParameter(expectations, "<set-?>");
        this.f37831d = expectations;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!getClass().equals(other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.d(other, "null cannot be cast to non-null type com.emarsys.predict.api.model.RecommendationFilter");
        d dVar = (d) other;
        String str = this.f37828a;
        if (str == null) {
            Intrinsics.l(S0.f24292a);
            throw null;
        }
        String str2 = dVar.f37828a;
        if (str2 == null) {
            Intrinsics.l(S0.f24292a);
            throw null;
        }
        if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.f37829b;
        if (str3 == null) {
            Intrinsics.l("field");
            throw null;
        }
        String str4 = dVar.f37829b;
        if (str4 == null) {
            Intrinsics.l("field");
            throw null;
        }
        if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.f37830c;
        if (str5 == null) {
            Intrinsics.l("comparison");
            throw null;
        }
        String str6 = dVar.f37830c;
        if (str6 == null) {
            Intrinsics.l("comparison");
            throw null;
        }
        if (!str5.equals(str6)) {
            return false;
        }
        List<String> list = this.f37831d;
        if (list == null) {
            Intrinsics.l("expectations");
            throw null;
        }
        List<String> list2 = dVar.f37831d;
        if (list2 != null) {
            return list.equals(list2);
        }
        Intrinsics.l("expectations");
        throw null;
    }

    public final int hashCode() {
        String str = this.f37828a;
        if (str == null) {
            Intrinsics.l(S0.f24292a);
            throw null;
        }
        int iHashCode = str.hashCode() * 31;
        String str2 = this.f37829b;
        if (str2 == null) {
            Intrinsics.l("field");
            throw null;
        }
        int iA = i.a(iHashCode, 31, str2);
        String str3 = this.f37830c;
        if (str3 == null) {
            Intrinsics.l("comparison");
            throw null;
        }
        int iA2 = i.a(iA, 31, str3);
        List<String> list = this.f37831d;
        if (list != null) {
            return list.hashCode() + iA2;
        }
        Intrinsics.l("expectations");
        throw null;
    }
}
