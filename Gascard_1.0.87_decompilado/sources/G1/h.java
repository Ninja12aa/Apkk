package G1;

import kotlin.jvm.functions.Function0;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public static final h f1067H = new G5.j(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return s.a().getSharedPreferences("com.facebook.sdk.APPLINK_INFO", 0);
    }
}
