package J5;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v5 extends LazyInstanceMap {
    private v5() {
    }

    public /* synthetic */ v5(u5 u5Var) {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        AbstractC0745i5 abstractC0745i5 = (AbstractC0745i5) obj;
        MlKitContext mlKitContext = MlKitContext.getInstance();
        return new n5(mlKitContext.getApplicationContext(), (SharedPrefManager) mlKitContext.get(SharedPrefManager.class), new C0752j5(MlKitContext.getInstance().getApplicationContext(), abstractC0745i5), abstractC0745i5.b());
    }
}
