package Jb;

import java.math.BigDecimal;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PropertiesDeltasObject.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LJb/e;", "", "", "sessionTime", "", "sessionCount", "Ljava/math/BigDecimal;", "amountSpent", "", "LJb/g;", "purchases", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/util/List;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Long f3860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Integer f3861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final BigDecimal f3862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final List<g> f3863d;

    public e() {
        this(null, null, null, null, 15, null);
    }

    public e(@Nullable Long l9, @Nullable Integer num, @Nullable BigDecimal bigDecimal, @Nullable List<g> list) {
        this.f3860a = l9;
        this.f3861b = num;
        this.f3862c = bigDecimal;
        this.f3863d = list;
    }

    public /* synthetic */ e(Long l9, Integer num, BigDecimal bigDecimal, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l9, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : bigDecimal, (i10 & 8) != 0 ? null : list);
    }
}
