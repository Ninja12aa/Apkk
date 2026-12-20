package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class k7 implements x0 {

    /* renamed from: a, reason: collision with root package name */
    private e8<Boolean> f23775a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList<t1<Boolean>> f23776b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<t1<Long>> f23777c;

    /* renamed from: d, reason: collision with root package name */
    private ArrayList<t1<Boolean>> f23778d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList<t1<Long>> f23779e;

    /* renamed from: f, reason: collision with root package name */
    private HashMap<String, Long> f23780f;

    public k7(JSONObject jSONObject) {
        try {
            if (jSONObject.has("preEvaluation") && !jSONObject.isNull("preEvaluation")) {
                this.f23775a = new e8<>(jSONObject.getJSONObject("preEvaluation"));
            }
            if (jSONObject.has("triggerRules") && !jSONObject.isNull("triggerRules")) {
                this.f23776b = ModelFactory.getInstance().getContractArray(t1.class.getName(), jSONObject.getJSONArray("triggerRules"));
            }
            if (jSONObject.has("nextEvaluationTime") && !jSONObject.isNull("nextEvaluationTime")) {
                this.f23777c = ModelFactory.getInstance().getContractArray(t1.class.getName(), jSONObject.getJSONArray("nextEvaluationTime"));
            }
            if (jSONObject.has("backgroundTriggerRules") && !jSONObject.isNull("backgroundTriggerRules")) {
                this.f23778d = ModelFactory.getInstance().getContractArray(t1.class.getName(), jSONObject.getJSONArray("backgroundTriggerRules"));
            }
            if (jSONObject.has("backgroundNextEvaluationTime") && !jSONObject.isNull("backgroundNextEvaluationTime")) {
                this.f23779e = ModelFactory.getInstance().getContractArray(t1.class.getName(), jSONObject.getJSONArray("backgroundNextEvaluationTime"));
            }
            if (!jSONObject.has("backgroundDelay") || jSONObject.isNull("backgroundDelay")) {
                return;
            }
            this.f23780f = ModelFactory.getInstance().getStringLongMap(jSONObject.getJSONObject("backgroundDelay"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    public HashMap<String, Long> a() {
        return this.f23780f;
    }

    public ArrayList<t1<Long>> b() {
        return this.f23779e;
    }

    public ArrayList<t1<Boolean>> c() {
        return this.f23778d;
    }

    protected ArrayList<t1<Long>> d() {
        return this.f23777c;
    }

    protected e8<Boolean> e() {
        return this.f23775a;
    }

    protected ArrayList<t1<Boolean>> f() {
        return this.f23776b;
    }

    @Override // com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"preEvaluation\":");
            e8<Boolean> e8Var = this.f23775a;
            sb2.append(e8Var == null ? com.google.maps.android.BuildConfig.TRAVIS : e8Var.toJsonString());
            sb2.append(",\"triggerRules\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23776b));
            sb2.append(",\"nextEvaluationTime\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23777c));
            sb2.append(",\"backgroundTriggerRules\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23778d));
            sb2.append(",\"backgroundNextEvaluationTime\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23779e));
            sb2.append(",\"backgroundNextEvaluationTime\":");
            sb2.append(ModelFactory.getInstance().getStringLongMapAsJsonString(this.f23780f));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
