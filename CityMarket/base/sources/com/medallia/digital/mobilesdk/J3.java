package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class J3 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Z3<Boolean> f23900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<C2635z0<Boolean>> f23901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<C2635z0<Long>> f23902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<C2635z0<Boolean>> f23903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<C2635z0<Long>> f23904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap<String, Long> f23905f;

    public J3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("preEvaluation") && !jSONObject.isNull("preEvaluation")) {
                this.f23900a = new Z3<>(jSONObject.getJSONObject("preEvaluation"));
            }
            if (jSONObject.has("triggerRules") && !jSONObject.isNull("triggerRules")) {
                this.f23901b = ModelFactory.getInstance().getContractArray(C2635z0.class.getName(), jSONObject.getJSONArray("triggerRules"));
            }
            if (jSONObject.has("nextEvaluationTime") && !jSONObject.isNull("nextEvaluationTime")) {
                this.f23902c = ModelFactory.getInstance().getContractArray(C2635z0.class.getName(), jSONObject.getJSONArray("nextEvaluationTime"));
            }
            if (jSONObject.has("backgroundTriggerRules") && !jSONObject.isNull("backgroundTriggerRules")) {
                this.f23903d = ModelFactory.getInstance().getContractArray(C2635z0.class.getName(), jSONObject.getJSONArray("backgroundTriggerRules"));
            }
            if (jSONObject.has("backgroundNextEvaluationTime") && !jSONObject.isNull("backgroundNextEvaluationTime")) {
                this.f23904e = ModelFactory.getInstance().getContractArray(C2635z0.class.getName(), jSONObject.getJSONArray("backgroundNextEvaluationTime"));
            }
            if (!jSONObject.has("backgroundDelay") || jSONObject.isNull("backgroundDelay")) {
                return;
            }
            this.f23905f = ModelFactory.getInstance().getStringLongMap(jSONObject.getJSONObject("backgroundDelay"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public HashMap<String, Long> a() {
        return this.f23905f;
    }

    public ArrayList<C2635z0<Long>> b() {
        return this.f23904e;
    }

    public ArrayList<C2635z0<Boolean>> c() {
        return this.f23903d;
    }

    public ArrayList<C2635z0<Long>> d() {
        return this.f23902c;
    }

    public Z3<Boolean> e() {
        return this.f23900a;
    }

    public ArrayList<C2635z0<Boolean>> f() {
        return this.f23901b;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            String jsonString = "null";
            StringBuilder sb2 = new StringBuilder("{\"preEvaluation\":");
            Z3<Boolean> z10 = this.f23900a;
            if (z10 != null) {
                jsonString = z10.toJsonString();
            }
            sb2.append(jsonString);
            sb2.append(",\"triggerRules\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23901b));
            sb2.append(",\"nextEvaluationTime\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23902c));
            sb2.append(",\"backgroundTriggerRules\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23903d));
            sb2.append(",\"backgroundNextEvaluationTime\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23904e));
            sb2.append(",\"backgroundNextEvaluationTime\":");
            sb2.append(ModelFactory.getInstance().getStringLongMapAsJsonString(this.f23905f));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
