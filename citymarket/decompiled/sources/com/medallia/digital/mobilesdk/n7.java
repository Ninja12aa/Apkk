package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.s1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
class n7 {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<b0> f23972a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private ArrayList<b0> f23973b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<f6> f23974c = new ArrayList<>();

    protected HashMap<s1.c, List<EvaluationResult>> a(k7 k7Var) {
        HashMap<s1.c, List<EvaluationResult>> hashMap = new HashMap<>();
        z3.b("BG Trigger rules evaluation started");
        ArrayList<t1<Boolean>> c10 = k7Var.c();
        s1.d dVar = s1.d.BACKGROUND;
        List<EvaluationResult> a10 = a(c10, dVar);
        z3.b("BG Trigger rules evaluation ended");
        if (a10 != null && a10.size() > 0) {
            hashMap.put(s1.c.TRIGGER_RULES, a10);
        }
        z3.b("BG Next evaluation time started");
        EvaluationResult b10 = b(k7Var.b(), dVar);
        z3.b("BG Next evaluation time ended");
        if (b10 != null && b10.getNextEvaluationTime() != null && b10.getNextEvaluationTime().longValue() > 0) {
            hashMap.put(s1.c.NEXT_EVALUATION, Collections.singletonList(b10));
        }
        return hashMap;
    }

    protected EvaluationResult b(k7 k7Var) {
        z3.b("FG Pre evaluation checks started");
        boolean c10 = c(k7Var);
        z3.b("FG Pre evaluation checks ended");
        if (!c10) {
            z3.b("FG Pre evaluation returned false");
            return new EvaluationResult(null, null, null);
        }
        z3.b("FG Trigger rules evaluation started");
        ArrayList<t1<Boolean>> f10 = k7Var.f();
        s1.d dVar = s1.d.FOREGROUND;
        List<EvaluationResult> a10 = a(f10, dVar);
        z3.b("FG Trigger rules evaluation ended");
        if (a10 != null) {
            return a10.size() > 0 ? a10.get(0) : new EvaluationResult(null, null, null);
        }
        z3.b("FG Next evaluation time started");
        EvaluationResult b10 = b(k7Var.d(), dVar);
        z3.b("FG Next evaluation time ended");
        return b10 != null ? b10 : new EvaluationResult(null, null, null);
    }

    protected boolean c(k7 k7Var) {
        e8<Boolean> e10 = k7Var.e();
        if (e10 == null) {
            return true;
        }
        Boolean a10 = e10.a(this.f23973b, this.f23972a, this.f23974c);
        if (a10 == null) {
            return false;
        }
        return a10.booleanValue();
    }

    protected List<EvaluationResult> a(ArrayList<t1<Boolean>> arrayList, s1.d dVar) {
        if (arrayList == null || arrayList.isEmpty()) {
            z3.b("Triggers is null or empty");
            return new ArrayList();
        }
        z3.b("Triggers: " + arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<t1<Boolean>> it = arrayList.iterator();
        while (it.hasNext()) {
            t1<Boolean> next = it.next();
            if (next.b().a(this.f23973b, this.f23972a, this.f23974c).booleanValue()) {
                arrayList2.add(new EvaluationResult(next.a(), null, next.c()));
                if (s1.d.FOREGROUND.equals(dVar)) {
                    return arrayList2;
                }
            }
        }
        if (s1.d.BACKGROUND.equals(dVar)) {
            return arrayList2;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        if (r7 != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected EvaluationResult b(ArrayList<t1<Long>> arrayList, s1.d dVar) {
        if (arrayList == null || arrayList.isEmpty()) {
            return new EvaluationResult(null, null, null);
        }
        Iterator<t1<Long>> it = arrayList.iterator();
        long j10 = 0;
        while (it.hasNext()) {
            t1<Long> next = it.next();
            s1.d dVar2 = s1.d.BACKGROUND;
            if (dVar2.equals(dVar) && next != null && next.d() != null) {
                boolean booleanValue = next.d().a(this.f23973b, this.f23972a, this.f23974c).booleanValue();
                z3.b("BE evaluation shouldEvalute: " + booleanValue);
            }
            Long a10 = next.b().a(this.f23973b, this.f23972a, this.f23974c);
            if (a10 != null) {
                if (s1.d.FOREGROUND.equals(dVar)) {
                    return new EvaluationResult(null, a10, null);
                }
                if (a10.longValue() > 0) {
                    if (j10 == 0) {
                        j10 = a10.longValue();
                    }
                    if (a10.longValue() < j10) {
                        j10 = a10.longValue();
                    }
                }
            }
            if (dVar2.equals(dVar)) {
                return new EvaluationResult(null, Long.valueOf(j10), null);
            }
        }
        return null;
    }

    protected void a() {
        q8.g().a(CollectorsInfrastructure.getInstance().timeInForegroundCollector.o());
        q8.g().a(CollectorsInfrastructure.getInstance().timeInCurrentForegroundCollector.o());
        this.f23972a = q8.g().e();
        this.f23973b = q8.g().f();
        this.f23974c = e1.a().c(a0.a.QuarantineRule, new Object[0]);
    }
}
