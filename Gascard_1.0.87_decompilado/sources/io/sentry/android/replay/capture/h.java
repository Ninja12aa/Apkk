package io.sentry.android.replay.capture;

import io.sentry.rrweb.RRWebEvent;
import java.util.ArrayList;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Date f9563H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9564L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Date date, ArrayList arrayList) {
        super(1);
        this.f9563H = date;
        this.f9564L = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RRWebEvent rRWebEvent = (RRWebEvent) obj;
        G5.i.f("event", rRWebEvent);
        if (rRWebEvent.getTimestamp() >= this.f9563H.getTime()) {
            this.f9564L.add(rRWebEvent);
        }
        return C1686n.f12852a;
    }
}
