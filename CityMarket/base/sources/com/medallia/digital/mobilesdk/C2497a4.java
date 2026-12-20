package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2497a4<T> extends Y3<T> implements Z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C2503b4 f24528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C2503b4 f24529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C2630y0.e f24530j;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.a4$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24531a;

        static {
            int[] iArr = new int[C2630y0.l.values().length];
            f24531a = iArr;
            try {
                iArr[C2630y0.l.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24531a[C2630y0.l.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C2497a4(JSONObject jSONObject) {
        try {
            if (jSONObject.has("right") && !jSONObject.isNull("right")) {
                this.f24528h = new C2503b4(jSONObject.getJSONObject("right"));
            }
            if (jSONObject.has("left") && !jSONObject.isNull("left")) {
                this.f24529i = new C2503b4(jSONObject.getJSONObject("left"));
            }
            if (!jSONObject.has("condition") || jSONObject.isNull("condition")) {
                return;
            }
            this.f24530j = C2630y0.e.a(jSONObject.getString("condition"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    private String c(String str, C2630y0.l lVar) {
        int i10;
        return (str == null && lVar != null && ((i10 = a.f24531a[lVar.ordinal()]) == 1 || i10 == 2)) ? "0" : str;
    }

    public C2630y0.e a() {
        return this.f24530j;
    }

    @Override // com.medallia.digital.mobilesdk.Y3
    public T a(ArrayList<B> arrayList, ArrayList<B> arrayList2, ArrayList<Z2> arrayList3) {
        super.a(arrayList, arrayList2, arrayList3);
        J1.b("TREV2 leftValue: " + this.f24529i.c() + " rightValue: " + this.f24528h.c() + " left.getType(): " + this.f24529i.b() + " condition: " + this.f24530j);
        String strC = c(a(this.f24529i.c(), this.f24529i.b()), this.f24529i.b());
        String strC2 = c(a(this.f24528h.c(), this.f24528h.b()), this.f24528h.b());
        String strA = a(this.f24529i.a(), strC, this.f24529i.b());
        String strA2 = a(this.f24528h.a(), strC2, this.f24528h.b());
        Object objA = a(strA, strA2, this.f24529i.b(), this.f24530j);
        StringBuilder sbM = B.l.m("TREV2 leftValue: ", strA, " rightValue: ", strA2, " left.getType(): ");
        sbM.append(this.f24529i.b());
        sbM.append(" condition: ");
        sbM.append(this.f24530j);
        J1.b(sbM.toString());
        J1.b("TREV2 result: " + objA);
        if (objA == null) {
            return null;
        }
        if (objA instanceof Long) {
            return (T) a(objA, Long.class);
        }
        if (objA instanceof Boolean) {
            return (T) a(objA, Boolean.class);
        }
        return null;
    }

    public C2503b4 b() {
        return this.f24529i;
    }

    public C2503b4 c() {
        return this.f24528h;
    }

    @Override // com.medallia.digital.mobilesdk.Y3, com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            String jsonString = "null";
            StringBuilder sb2 = new StringBuilder("{\"right\":");
            C2503b4 c2503b4 = this.f24528h;
            sb2.append(c2503b4 == null ? "null" : c2503b4.toJsonString());
            sb2.append(",\"left\":");
            C2503b4 c2503b5 = this.f24529i;
            if (c2503b5 != null) {
                jsonString = c2503b5.toJsonString();
            }
            sb2.append(jsonString);
            sb2.append(",\"condition\":");
            C2630y0.e eVar = this.f24530j;
            sb2.append(C2606t1.c(eVar != null ? eVar.toString() : null));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
