package Q4;

import android.content.Intent;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import g5.InterfaceC1020n;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements InterfaceC1020n {

    /* renamed from: H, reason: collision with root package name */
    public io.flutter.plugin.common.a f3874H;

    /* renamed from: L, reason: collision with root package name */
    public AtomicBoolean f3875L;

    @Override // g5.InterfaceC1020n
    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        io.flutter.plugin.common.a aVar;
        if (i6 != 22643) {
            return false;
        }
        String str = SharePlusPendingIntent.f7186a;
        if (this.f3875L.compareAndSet(false, true) && (aVar = this.f3874H) != null) {
            aVar.a(str);
            this.f3874H = null;
        }
        return true;
    }
}
