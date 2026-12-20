package U9;

import com.onesignal.features.FeatureFlag;
import java.util.ArrayList;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FeatureManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class h extends Lambda implements Function0<List<? extends String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f8361a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar) {
        super(0);
        this.f8361a = gVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p174kotlin.jvm.functions.Function0
    public final List<? extends String> invoke() {
        ?? r10 = this.f8361a.f8357b;
        p092fd.a<FeatureFlag> entries = FeatureFlag.getEntries();
        ArrayList arrayList = new ArrayList();
        for (FeatureFlag featureFlag : entries) {
            String key = Intrinsics.a(r10.get(featureFlag), Boolean.TRUE) ? featureFlag.getKey() : null;
            if (key != null) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }
}
