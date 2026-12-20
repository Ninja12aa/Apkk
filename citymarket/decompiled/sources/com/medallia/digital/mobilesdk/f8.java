package com.medallia.digital.mobilesdk;

import com.genexus.android.websockets.WebSocketClient;
import com.medallia.digital.mobilesdk.s1;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class f8<T> extends d8<T> {

    /* renamed from: h, reason: collision with root package name */
    private g8 f23436h;

    /* renamed from: i, reason: collision with root package name */
    private g8 f23437i;

    /* renamed from: j, reason: collision with root package name */
    private s1.e f23438j;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23439a;

        static {
            int[] iArr = new int[s1.k.values().length];
            f23439a = iArr;
            try {
                iArr[s1.k.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23439a[s1.k.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    f8(JSONObject jSONObject) {
        try {
            if (jSONObject.has("right") && !jSONObject.isNull("right")) {
                this.f23436h = new g8(jSONObject.getJSONObject("right"));
            }
            if (jSONObject.has("left") && !jSONObject.isNull("left")) {
                this.f23437i = new g8(jSONObject.getJSONObject("left"));
            }
            if (!jSONObject.has("condition") || jSONObject.isNull("condition")) {
                return;
            }
            this.f23438j = s1.e.a(jSONObject.getString("condition"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected s1.e a() {
        return this.f23438j;
    }

    protected g8 b() {
        return this.f23437i;
    }

    protected g8 c() {
        return this.f23436h;
    }

    @Override // com.medallia.digital.mobilesdk.d8, com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"right\":");
            g8 g8Var = this.f23436h;
            String str = com.google.maps.android.BuildConfig.TRAVIS;
            sb2.append(g8Var == null ? com.google.maps.android.BuildConfig.TRAVIS : g8Var.toJsonString());
            sb2.append(",\"left\":");
            g8 g8Var2 = this.f23437i;
            if (g8Var2 != null) {
                str = g8Var2.toJsonString();
            }
            sb2.append(str);
            sb2.append(",\"condition\":");
            s1.e eVar = this.f23438j;
            sb2.append(j3.c(eVar != null ? eVar.toString() : null));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    private String c(String str, s1.k kVar) {
        if (str != null || kVar == null) {
            return str;
        }
        int i10 = a.f23439a[kVar.ordinal()];
        return (i10 == 1 || i10 == 2) ? WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.medallia.digital.mobilesdk.d8
    public T a(ArrayList<b0> arrayList, ArrayList<b0> arrayList2, ArrayList<f6> arrayList3) {
        Class<K> cls;
        super.a(arrayList, arrayList2, arrayList3);
        z3.b("TREV2 leftValue: " + this.f23437i.c() + " rightValue: " + this.f23436h.c() + " left.getType(): " + this.f23437i.b() + " condition: " + this.f23438j);
        String c10 = c(a(this.f23437i.c(), this.f23437i.b()), this.f23437i.b());
        String c11 = c(a(this.f23436h.c(), this.f23436h.b()), this.f23436h.b());
        String a10 = a(this.f23437i.a(), c10, this.f23437i.b());
        String a11 = a(this.f23436h.a(), c11, this.f23436h.b());
        Object a12 = a(a10, a11, this.f23437i.b(), this.f23438j);
        z3.b("TREV2 leftValue: " + a10 + " rightValue: " + a11 + " left.getType(): " + this.f23437i.b() + " condition: " + this.f23438j);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TREV2 result: ");
        sb2.append(a12);
        z3.b(sb2.toString());
        if (a12 == null) {
            return null;
        }
        if (a12 instanceof Long) {
            cls = Long.class;
        } else {
            if (!(a12 instanceof Boolean)) {
                return null;
            }
            cls = Boolean.class;
        }
        return (T) a(a12, cls);
    }
}
