package Ca;

import com.onesignal.logger.ObservabilityEvent;
import java.util.ArrayList;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;

/* JADX INFO: compiled from: ObservabilityEventRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class s extends Lambda implements Function0<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ObservabilityEvent f1044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f1045c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(q qVar, ObservabilityEvent observabilityEvent, o oVar) {
        super(0);
        this.f1043a = qVar;
        this.f1044b = observabilityEvent;
        this.f1045c = oVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final String invoke() {
        q qVar = this.f1043a;
        g gVar = qVar.f1030g;
        int i10 = qVar.f1032i;
        int i11 = qVar.f1027d;
        ObservabilityEvent observabilityEvent = this.f1044b;
        if (i10 >= i11) {
            return "dropped " + observabilityEvent.getEventName() + ", per-process cap of " + i11 + " reached";
        }
        o oVar = this.f1045c;
        if (gVar != null) {
            qVar.f1032i = i10 + 1;
            C3279g.e(qVar.f1028e, null, null, new r(C2979o.c(oVar), gVar, qVar, null), 3);
            return null;
        }
        ArrayList<o> arrayList = qVar.f1031h;
        if (arrayList.size() >= qVar.f1026c) {
            return "dropped " + observabilityEvent.getEventName() + ", pre-attach queue is full";
        }
        qVar.f1032i++;
        arrayList.add(oVar);
        return "queued " + observabilityEvent.getEventName() + " until remote telemetry is attached";
    }
}
