package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.s1;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class e8<T> extends d8<T> {

    /* renamed from: h, reason: collision with root package name */
    private s1.f f23361h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList<d8<T>> f23362i;

    public e8(JSONObject jSONObject) {
        try {
            if (jSONObject.has("conjunction") && !jSONObject.isNull("conjunction")) {
                this.f23361h = s1.f.a(jSONObject.getString("conjunction"));
            }
            if (!jSONObject.has("childrenCriteria") || jSONObject.isNull("childrenCriteria")) {
                return;
            }
            this.f23362i = ModelFactory.getInstance().getTriggerChildesContract(jSONObject.getJSONArray("childrenCriteria"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private T c(ArrayList<b0> arrayList, ArrayList<b0> arrayList2, ArrayList<f6> arrayList3) {
        long max;
        Iterator<d8<T>> it = this.f23362i.iterator();
        Long l10 = null;
        while (it.hasNext()) {
            T a10 = it.next().a(arrayList, arrayList2, arrayList3);
            if (a10 != null) {
                long longValue = ((Long) a10).longValue();
                if (l10 == null) {
                    l10 = Long.valueOf(longValue);
                }
                if (l10 != null && this.f23361h == s1.f.MIN) {
                    max = Math.min(l10.longValue(), longValue);
                } else if (l10 != null && this.f23361h == s1.f.MAX) {
                    max = Math.max(l10.longValue(), longValue);
                }
                l10 = Long.valueOf(max);
            }
        }
        if (l10 == null) {
            return null;
        }
        return (T) a(l10, Long.class);
    }

    @Override // com.medallia.digital.mobilesdk.d8
    public T a(ArrayList<b0> arrayList, ArrayList<b0> arrayList2, ArrayList<f6> arrayList3) {
        s1.f fVar;
        super.a(arrayList, arrayList2, arrayList3);
        if (this.f23362i == null || (fVar = this.f23361h) == null) {
            return null;
        }
        if (fVar == s1.f.OR || fVar == s1.f.AND) {
            return b(arrayList, arrayList2, arrayList3);
        }
        if (fVar == s1.f.MIN || fVar == s1.f.MAX) {
            return c(arrayList, arrayList2, arrayList3);
        }
        return null;
    }

    protected s1.f b() {
        return this.f23361h;
    }

    @Override // com.medallia.digital.mobilesdk.d8, com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"conjunction\":");
            s1.f fVar = this.f23361h;
            sb2.append(j3.c(fVar != null ? fVar.toString() : null));
            sb2.append(",\"childrenCriteria\":");
            sb2.append(ModelFactory.getInstance().getContractsAsJsonString(this.f23362i));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    private T b(ArrayList<b0> arrayList, ArrayList<b0> arrayList2, ArrayList<f6> arrayList3) {
        Boolean bool;
        if (!this.f23362i.isEmpty()) {
            Iterator<d8<T>> it = this.f23362i.iterator();
            while (true) {
                if (it.hasNext()) {
                    boolean booleanValue = ((Boolean) it.next().a(arrayList, arrayList2, arrayList3)).booleanValue();
                    s1.f fVar = this.f23361h;
                    if (fVar != s1.f.OR) {
                        if (fVar == s1.f.AND && !booleanValue) {
                            break;
                        }
                    } else if (booleanValue) {
                        break;
                    }
                } else {
                    s1.f fVar2 = this.f23361h;
                    if (fVar2 != s1.f.OR) {
                        if (fVar2 != s1.f.AND) {
                            return null;
                        }
                    }
                }
                return (T) a(bool, Boolean.class);
            }
            bool = Boolean.FALSE;
            return (T) a(bool, Boolean.class);
        }
        bool = Boolean.TRUE;
        return (T) a(bool, Boolean.class);
    }

    protected ArrayList<d8<T>> a() {
        return this.f23362i;
    }
}
