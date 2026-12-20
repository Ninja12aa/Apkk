package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class K3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<B> f23922a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<B> f23923b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<Z2> f23924c = new ArrayList<>();

    public HashMap<C2630y0.c, List<EvaluationResult>> a(J3 j10) {
        HashMap<C2630y0.c, List<EvaluationResult>> map = new HashMap<>();
        J1.b("BG Trigger rules evaluation started");
        ArrayList<C2635z0<Boolean>> arrayListC = j10.c();
        C2630y0.d dVar = C2630y0.d.BACKGROUND;
        List<EvaluationResult> listA = a(arrayListC, dVar);
        J1.b("BG Trigger rules evaluation ended");
        if (listA != null && !listA.isEmpty()) {
            map.put(C2630y0.c.TRIGGER_RULES, listA);
        }
        J1.b("BG Next evaluation time started");
        EvaluationResult evaluationResultB = b(j10.b(), dVar);
        J1.b("BG Next evaluation time ended");
        if (evaluationResultB != null && evaluationResultB.getNextEvaluationTime() != null && evaluationResultB.getNextEvaluationTime().longValue() > 0) {
            map.put(C2630y0.c.NEXT_EVALUATION, Collections.singletonList(evaluationResultB));
        }
        return map;
    }

    public List<EvaluationResult> a(ArrayList<C2635z0<Boolean>> arrayList, C2630y0.d dVar) {
        if (arrayList == null || arrayList.isEmpty()) {
            J1.b("Triggers is null or empty");
            return new ArrayList();
        }
        J1.b("Triggers: " + arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            C2635z0<Boolean> c2635z0 = arrayList.get(i10);
            i10++;
            C2635z0<Boolean> c2635z1 = c2635z0;
            if (c2635z1.b().a(this.f23923b, this.f23922a, this.f23924c).booleanValue()) {
                arrayList2.add(new EvaluationResult(c2635z1.a(), null, c2635z1.c()));
                if (C2630y0.d.FOREGROUND.equals(dVar)) {
                    return arrayList2;
                }
            }
        }
        if (C2630y0.d.BACKGROUND.equals(dVar)) {
            return arrayList2;
        }
        return null;
    }

    public void a() {
        C2575n4.g().b(CollectorsInfrastructure.getInstance().timeInForegroundCollector.o());
        C2575n4.g().b(CollectorsInfrastructure.getInstance().timeInCurrentForegroundCollector.o());
        this.f23922a = C2575n4.g().e();
        this.f23923b = C2575n4.g().f();
        this.f23924c = C2541i0.a().c(A.a.QuarantineRule, new Object[0]);
    }

    public EvaluationResult b(J3 j10) {
        J1.b("FG Pre evaluation checks started");
        boolean zC = c(j10);
        J1.b("FG Pre evaluation checks ended");
        if (!zC) {
            J1.b("FG Pre evaluation returned false");
            return new EvaluationResult(null, null, null);
        }
        J1.b("FG Trigger rules evaluation started");
        ArrayList<C2635z0<Boolean>> arrayListF = j10.f();
        C2630y0.d dVar = C2630y0.d.FOREGROUND;
        List<EvaluationResult> listA = a(arrayListF, dVar);
        J1.b("FG Trigger rules evaluation ended");
        if (listA != null) {
            return !listA.isEmpty() ? listA.get(0) : new EvaluationResult(null, null, null);
        }
        J1.b("FG Next evaluation time started");
        EvaluationResult evaluationResultB = b(j10.d(), dVar);
        J1.b("FG Next evaluation time ended");
        return evaluationResultB != null ? evaluationResultB : new EvaluationResult(null, null, null);
    }

    public EvaluationResult b(ArrayList<C2635z0<Long>> arrayList, C2630y0.d dVar) {
        boolean zBooleanValue;
        Long lA;
        if (arrayList == null || arrayList.isEmpty()) {
            return new EvaluationResult(null, null, null);
        }
        int size = arrayList.size();
        int i10 = 0;
        long jLongValue = 0;
        while (i10 < size) {
            C2635z0<Long> c2635z0 = arrayList.get(i10);
            i10++;
            C2635z0<Long> c2635z1 = c2635z0;
            C2630y0.d dVar2 = C2630y0.d.BACKGROUND;
            if (!dVar2.equals(dVar) || c2635z1 == null || c2635z1.d() == null) {
                zBooleanValue = true;
            } else {
                zBooleanValue = c2635z1.d().a(this.f23923b, this.f23922a, this.f23924c).booleanValue();
                J1.b("BE evaluation shouldEvalute: " + zBooleanValue);
            }
            if (zBooleanValue && (lA = c2635z1.b().a(this.f23923b, this.f23922a, this.f23924c)) != null) {
                if (C2630y0.d.FOREGROUND.equals(dVar)) {
                    return new EvaluationResult(null, lA, null);
                }
                if (lA.longValue() > 0) {
                    if (jLongValue == 0) {
                        jLongValue = lA.longValue();
                    }
                    if (lA.longValue() < jLongValue) {
                        jLongValue = lA.longValue();
                    }
                }
            }
            if (dVar2.equals(dVar)) {
                return new EvaluationResult(null, Long.valueOf(jLongValue), null);
            }
        }
        return null;
    }

    public boolean c(J3 j10) {
        Z3<Boolean> z3E = j10.e();
        if (z3E == null) {
            return true;
        }
        Boolean boolA = z3E.a(this.f23923b, this.f23922a, this.f23924c);
        if (boolA == null) {
            return false;
        }
        return boolA.booleanValue();
    }
}
