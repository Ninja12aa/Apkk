package Ea;

import com.huawei.hms.android.SystemUtils;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CrashRetention.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LEa/a;", "entry", "", "invoke", "(LEa/a;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class b extends Lambda implements Function1<a, CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f1690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1691b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, long j10) {
        super(1);
        this.f1690a = dVar;
        this.f1691b = j10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final CharSequence invoke(a aVar) {
        a entry = aVar;
        Intrinsics.checkNotNullParameter(entry, "entry");
        c.f1692a.getClass();
        Long lA = c.a(entry, this.f1690a);
        return "name=" + entry.f1687a + " bytes=" + entry.f1689c + " ageMs=" + (lA != null ? Long.valueOf(this.f1691b - lA.longValue()) : SystemUtils.UNKNOWN);
    }
}
