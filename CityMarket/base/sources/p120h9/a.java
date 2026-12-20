package p120h9;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BackendException.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lh9/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "response", "retryAfterSeconds", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f28706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Integer f28707c;

    public a(int i10, @Nullable String str, @Nullable Integer num) {
        this.f28705a = i10;
        this.f28706b = str;
        this.f28707c = num;
    }

    public /* synthetic */ a(int i10, String str, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : num);
    }
}
