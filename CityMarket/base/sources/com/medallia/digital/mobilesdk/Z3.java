package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class Z3<T> extends Y3<T> implements Z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C2630y0.f f24510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<Y3<T>> f24511i;

    public Z3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("conjunction") && !jSONObject.isNull("conjunction")) {
                this.f24510h = C2630y0.f.a(jSONObject.getString("conjunction"));
            }
            if (!jSONObject.has("childrenCriteria") || jSONObject.isNull("childrenCriteria")) {
                return;
            }
            this.f24511i = ModelFactory.getInstance().getTriggerChildesContract(jSONObject.getJSONArray("childrenCriteria"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    private T b(ArrayList<B> arrayList, ArrayList<B> arrayList2, ArrayList<Z2> arrayList3) {
        if (this.f24511i.isEmpty()) {
            return (T) a(Boolean.TRUE, Boolean.class);
        }
        ArrayList<Y3<T>> arrayList4 = this.f24511i;
        int size = arrayList4.size();
        int i10 = 0;
        while (i10 < size) {
            Y3<T> y10 = arrayList4.get(i10);
            i10++;
            boolean zBooleanValue = ((Boolean) y10.a(arrayList, arrayList2, arrayList3)).booleanValue();
            C2630y0.f fVar = this.f24510h;
            if (fVar == C2630y0.f.OR) {
                if (zBooleanValue) {
                    return (T) a(Boolean.TRUE, Boolean.class);
                }
            } else if (fVar == C2630y0.f.AND && !zBooleanValue) {
                return (T) a(Boolean.FALSE, Boolean.class);
            }
        }
        C2630y0.f fVar2 = this.f24510h;
        if (fVar2 == C2630y0.f.OR) {
            return (T) a(Boolean.FALSE, Boolean.class);
        }
        if (fVar2 == C2630y0.f.AND) {
            return (T) a(Boolean.TRUE, Boolean.class);
        }
        return null;
    }

    private T c(ArrayList<B> arrayList, ArrayList<B> arrayList2, ArrayList<Z2> arrayList3) {
        ArrayList<Y3<T>> arrayList4 = this.f24511i;
        int size = arrayList4.size();
        int i10 = 0;
        Long lValueOf = null;
        while (i10 < size) {
            Y3<T> y10 = arrayList4.get(i10);
            i10++;
            T tA = y10.a(arrayList, arrayList2, arrayList3);
            if (tA != null) {
                Long l9 = (Long) tA;
                long jLongValue = l9.longValue();
                if (lValueOf == null) {
                    lValueOf = l9;
                }
                C2630y0.f fVar = this.f24510h;
                if (fVar == C2630y0.f.MIN) {
                    lValueOf = Long.valueOf(Math.min(lValueOf.longValue(), jLongValue));
                } else if (fVar == C2630y0.f.MAX) {
                    lValueOf = Long.valueOf(Math.max(lValueOf.longValue(), jLongValue));
                }
            }
        }
        if (lValueOf == null) {
            return null;
        }
        return (T) a(lValueOf, Long.class);
    }

    @Override // com.medallia.digital.mobilesdk.Y3
    public T a(ArrayList<B> arrayList, ArrayList<B> arrayList2, ArrayList<Z2> arrayList3) {
        C2630y0.f fVar;
        super.a(arrayList, arrayList2, arrayList3);
        if (this.f24511i == null || (fVar = this.f24510h) == null) {
            return null;
        }
        if (fVar == C2630y0.f.OR || fVar == C2630y0.f.AND) {
            return b(arrayList, arrayList2, arrayList3);
        }
        if (fVar == C2630y0.f.MIN || fVar == C2630y0.f.MAX) {
            return c(arrayList, arrayList2, arrayList3);
        }
        return null;
    }

    public ArrayList<Y3<T>> a() {
        return this.f24511i;
    }

    public C2630y0.f b() {
        return this.f24510h;
    }

    @Override // com.medallia.digital.mobilesdk.Y3, com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"conjunction\":");
            C2630y0.f fVar = this.f24510h;
            sb2.append(C2606t1.c(fVar != null ? fVar.toString() : null));
            sb2.append(",\"childrenCriteria\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f24511i));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
