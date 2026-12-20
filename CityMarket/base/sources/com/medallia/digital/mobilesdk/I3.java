package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class I3 implements A1.h, InterfaceC2533g4, T3.b<C2630y0.b>, G3 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static final String f23833o = "2.0.0";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f23836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f23837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected J3 f23838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f23839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f23840g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Long f23842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Long f23843j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected T3 f23835b = new T3(500, this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList<C2625x0> f23841h = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Handler f23844k = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RunnableC2573n2 f23845l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final RunnableC2573n2 f23846m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final BroadcastReceiver f23847n = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K3 f23834a = new K3();

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.I3$a$a, reason: collision with other inner class name */
        public class C0286a extends RunnableC2573n2 {
            public C0286a() {
            }

            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                I3.this.a(C2630y0.b.evaluationTimerFG);
            }
        }

        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            S3.b().a().execute(new C0286a());
        }
    }

    public class b extends RunnableC2573n2 {

        public class a extends RunnableC2573n2 {
            public a() {
            }

            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                I3.this.a(C2630y0.b.evaluationTimerBG);
            }
        }

        public b() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            S3.b().a().execute(new a());
        }
    }

    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra("com.medallia.digital.mobilesdk.EvaluateReceiverInitiator")) {
                        C2630y0.b bVar = (C2630y0.b) r4.a(intent, "com.medallia.digital.mobilesdk.EvaluateReceiverInitiator", C2630y0.b.class);
                        J1.b("Evaluate Receiver initiator: " + bVar);
                        I3.this.a(bVar);
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23853a;

        static {
            int[] iArr = new int[C2630y0.d.values().length];
            f23853a = iArr;
            try {
                iArr[C2630y0.d.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23853a[C2630y0.d.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void a(long j10, C2630y0.b bVar) {
        if (!this.f23836c) {
            J1.b("Intercept is not enabled, FG evaluate won't run");
            return;
        }
        if (this.f23840g && this.f23839f) {
            J1.b("Skip FG evaluation intercept was already shown in session");
            return;
        }
        EvaluationResult evaluationResultB = this.f23834a.b(this.f23838e);
        J1.b("End of FG evaluation: " + evaluationResultB.toJsonString());
        this.f23842i = evaluationResultB.getNextEvaluationTime();
        if (evaluationResultB.getEngagementId() != null) {
            this.f23839f = true;
            C2554k1.d().b(evaluationResultB.getEngagementId(), evaluationResultB.getEngagementType(), System.currentTimeMillis());
        } else if (this.f23842i != null) {
            a(C2630y0.d.FOREGROUND);
        }
        a(evaluationResultB.getEngagementId(), evaluationResultB.toJsonString(), j10, bVar);
    }

    private void a(C2630y0.d dVar) {
        c(dVar);
        b(dVar);
    }

    private void a(String str, String str2, long j10, C2630y0.b bVar) {
        O0 o0C = X0.e().c(str);
        AnalyticsBridge.getInstance().reportNativeTargetEvaluatorEvent(j10, System.currentTimeMillis(), o0C != null ? str : null, o0C != null ? o0C.c() : null, str2, bVar.name());
    }

    private void b(C2630y0.d dVar) {
        int i10 = d.f23853a[dVar.ordinal()];
        if (i10 == 1) {
            Long l9 = this.f23843j;
            if (l9 != null && l9.longValue() > 0) {
                this.f23844k.postDelayed(this.f23846m, this.f23843j.longValue());
            }
        } else if (i10 != 2) {
            return;
        }
        Long l10 = this.f23842i;
        if (l10 != null) {
            this.f23844k.postDelayed(this.f23845l, l10.longValue());
        }
    }

    private void c() {
        List<EvaluationResult> list;
        EvaluationResult evaluationResult;
        J3 j10 = this.f23838e;
        HashMap<C2630y0.c, List<EvaluationResult>> mapA = j10 != null ? this.f23834a.a(j10) : null;
        C2541i0 c2541i0A = C2541i0.a();
        A.a aVar = A.a.LocalNotification;
        if (c2541i0A.c(aVar) > 0) {
            C2541i0.a().a(aVar);
        }
        if (mapA == null || mapA.isEmpty()) {
            return;
        }
        E1.f().i();
        C2630y0.c cVar = C2630y0.c.TRIGGER_RULES;
        if (!mapA.containsKey(cVar)) {
            C2630y0.c cVar2 = C2630y0.c.NEXT_EVALUATION;
            if (!mapA.containsKey(cVar2) || (list = mapA.get(cVar2)) == null || list.isEmpty() || (evaluationResult = list.get(0)) == null) {
                return;
            }
            Long nextEvaluationTime = evaluationResult.getNextEvaluationTime();
            this.f23843j = nextEvaluationTime;
            if (nextEvaluationTime.longValue() > 0) {
                a(C2630y0.d.BACKGROUND);
                return;
            }
            return;
        }
        List<EvaluationResult> list2 = mapA.get(cVar);
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator<EvaluationResult> it = list2.iterator();
        while (it.hasNext()) {
            O0 o0C = X0.e().c(it.next().getEngagementId());
            if (o0C != null && o0C.getInviteData() != null && o0C.getInviteData().getLocalNotificationData() != null) {
                C1 localNotificationData = o0C.getInviteData().getLocalNotificationData();
                if (localNotificationData == null) {
                    J1.c("Local Notification Data is null");
                    return;
                }
                C2541i0.a().b(localNotificationData);
            }
        }
    }

    private void c(C2630y0.d dVar) {
        J1.b("Evaluation timer stopped for type " + dVar.toString());
        int i10 = d.f23853a[dVar.ordinal()];
        if (i10 == 1) {
            this.f23844k.removeCallbacks(this.f23846m);
        } else if (i10 != 2) {
            return;
        }
        this.f23844k.removeCallbacks(this.f23845l);
    }

    @Override // com.medallia.digital.mobilesdk.G3
    public F3 a() {
        return F3.V2;
    }

    @Override // com.medallia.digital.mobilesdk.G3
    public void a(ConfigurationContract configurationContract) {
        AnalyticsBridge.getInstance().setTreResourceReady(true);
        AnalyticsBridge.getInstance().reportResourcesSizeEvent();
        if (configurationContract == null || configurationContract.getTargetEvaluatorContract() == null) {
            return;
        }
        this.f23839f = false;
        if (configurationContract.getSdkConfiguration() != null && configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() != null) {
            this.f23840g = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isCanBlockAfterOneSuccess();
        }
        this.f23838e = configurationContract.getTargetEvaluatorContract();
        a(C2630y0.b.updateConfiguration);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.medallia.digital.mobilesdk.G3
    public void a(C2630y0.b bVar) {
        ArrayList<C2630y0.d> arrayListA = C2630y0.a(bVar);
        if (arrayListA != null && arrayListA.size() == 1 && arrayListA.contains(C2630y0.d.FOREGROUND)) {
            if (!this.f23836c) {
                J1.b("Intercept is not enabled, evaluate won't run");
                return;
            } else if (this.f23840g && this.f23839f) {
                J1.b("Skip evaluation intercept was already shown in session");
                return;
            }
        }
        if (this.f23838e == null) {
            J1.c("Target evaluator json is missing");
            return;
        }
        T3 t10 = this.f23835b;
        if (t10 == null) {
            J1.c("Throttle is null");
        } else {
            t10.a(bVar);
        }
    }

    @Override // com.medallia.digital.mobilesdk.G3
    public void a(boolean z10) {
        this.f23837d = z10;
    }

    @Override // com.medallia.digital.mobilesdk.G3
    public void a(boolean z10, boolean z11) {
        this.f23836c = z10;
        this.f23837d = z11;
        d();
    }

    @Override // com.medallia.digital.mobilesdk.G3
    public ArrayList<C2625x0> b() {
        return this.f23841h;
    }

    @Override // com.medallia.digital.mobilesdk.T3.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(C2630y0.b bVar) {
        ArrayList<C2630y0.d> arrayListA = C2630y0.a(bVar);
        if (this.f23837d) {
            J1.e("Evaluate can’t be trigger because of stop sdk");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        J1.b("Start evaluation");
        this.f23834a.a();
        if (arrayListA.contains(C2630y0.d.FOREGROUND)) {
            a(jCurrentTimeMillis, bVar);
        }
        if (arrayListA.contains(C2630y0.d.BACKGROUND)) {
            c();
        }
        J1.b("End of evaluation");
    }

    @Override // com.medallia.digital.mobilesdk.G3
    public void b(boolean z10) {
        c(z10);
    }

    public void c(boolean z10) {
        boolean z11 = this.f23836c;
        if (z11 == z10) {
            J1.e("Intercept already ".concat(z11 ? "enabled" : "disabled"));
            return;
        }
        this.f23836c = z10;
        if (z10) {
            J1.e("Intercept enabled");
            CollectorsInfrastructure.getInstance().interceptEnabledCollector.a(Boolean.TRUE);
            AnalyticsBridge.getInstance().reportEnableInterceptEvent();
        } else {
            J1.e("Intercept disabled");
            CollectorsInfrastructure.getInstance().interceptDisabledCollector.a(Boolean.TRUE);
            AnalyticsBridge.getInstance().reportDisableInterceptEvent();
        }
        if (!z11 || this.f23836c) {
            a(C2630y0.b.enableIntercept);
        } else {
            c(C2630y0.d.FOREGROUND);
        }
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        e();
    }

    public void d() {
        try {
            C2543i2.a(S1.c().b()).a(this.f23847n, new IntentFilter("com.medallia.digital.mobilesdk.EvaluateReceiverFilter"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void e() {
        try {
            C2543i2.a(S1.c().b()).a(this.f23847n);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.G3
    public boolean isEnabled() {
        return this.f23836c;
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onBackground() {
        c(C2630y0.d.FOREGROUND);
        c(C2630y0.d.BACKGROUND);
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onForeground() {
        if (this.f23842i != null) {
            if (CollectorsInfrastructure.getInstance() == null || CollectorsInfrastructure.getInstance().getTimeInBackground() == null || this.f23842i.longValue() <= CollectorsInfrastructure.getInstance().getTimeInBackground().longValue()) {
                this.f23842i = 1000L;
            } else {
                this.f23842i = Long.valueOf(this.f23842i.longValue() - CollectorsInfrastructure.getInstance().getTimeInBackground().longValue());
            }
        }
        a(C2630y0.d.FOREGROUND);
    }
}
