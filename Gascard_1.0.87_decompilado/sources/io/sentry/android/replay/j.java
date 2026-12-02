package io.sentry.android.replay;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public static final j f9614H = new G5.j(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        G5.i.f("<name for destructuring parameter 0>", entry);
        return ((String) entry.getKey()) + '=' + ((String) entry.getValue());
    }
}
