package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.c7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
class d1 implements l8 {

    /* renamed from: d, reason: collision with root package name */
    private static d1 f23196d;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<CustomParameter> f23197a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private boolean f23198b = false;

    /* renamed from: c, reason: collision with root package name */
    private List<b1> f23199c = new ArrayList();

    d1() {
    }

    protected static d1 b() {
        if (f23196d == null) {
            f23196d = new d1();
        }
        return f23196d;
    }

    private void c() {
        StringBuilder sb2 = new StringBuilder("Set " + this.f23197a.size() + " custom parameters successfully\n");
        for (int i10 = 0; i10 < this.f23197a.size(); i10++) {
            sb2.append(this.f23197a.get(i10).e());
            sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        z3.e(sb2.toString());
    }

    protected void a() {
        if (c7.b().a(c7.a.CUSTOM_PARAMETERS)) {
            z3.e("Cleared custom parameters");
        } else {
            z3.c("Failed to clear custom parameters - storage is not initiated");
        }
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        z3.a("CustomParameters");
        a();
        f23196d = null;
    }

    private void a(String str) {
        z3.c("Custom Parameter '" + str + "' is not attached to any form in the Command Center and cannot be set. Please make sure the parameter is attached to a form and try again.");
    }

    private void a(String str, Object obj) {
        CustomParameter customParameter = new CustomParameter();
        if (!customParameter.a(str)) {
            z3.c("name can't be empty");
            return;
        }
        if (!customParameter.a(obj)) {
            z3.c("Object is not a valid type(String, int, long, double, float, bool");
            return;
        }
        if (this.f23198b && !a(customParameter)) {
            a(str);
            return;
        }
        Iterator<CustomParameter> it = this.f23197a.iterator();
        while (it.hasNext()) {
            CustomParameter next = it.next();
            if (next.b().equals(customParameter.b())) {
                next.a(customParameter.c());
                return;
            }
        }
        this.f23197a.add(customParameter);
    }

    protected void a(String str, Object obj, boolean z10) {
        a(str, obj);
        a(z10);
    }

    protected void a(HashMap<String, Object> hashMap, boolean z10) {
        if (hashMap == null || hashMap.isEmpty()) {
            z3.c("Hashmap is not valid");
            return;
        }
        for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
        a(z10);
    }

    protected void a(boolean z10) {
        if (!this.f23197a.isEmpty() && CollectorsInfrastructure.getInstance() != null && CollectorsInfrastructure.getInstance().isInitialized() && c7.b().d() && z10) {
            if (this.f23198b) {
                Iterator<CustomParameter> it = this.f23197a.iterator();
                while (it.hasNext()) {
                    CustomParameter next = it.next();
                    if (!a(next)) {
                        it.remove();
                        a(next.b());
                    }
                }
            }
            if (this.f23197a.isEmpty()) {
                return;
            }
            if (c7.b().a(c7.a.CUSTOM_PARAMETERS, ModelFactory.getInstance().customParametersToJsonArray(this.f23197a))) {
                c();
            }
            Iterator<CustomParameter> it2 = this.f23197a.iterator();
            while (it2.hasNext()) {
                CollectorsInfrastructure.getInstance().customParametersCollector.a(it2.next());
            }
            this.f23197a.clear();
        }
    }

    protected void a(boolean z10, List<b1> list) {
        this.f23198b = z10;
        this.f23199c = list;
    }

    private boolean a(CustomParameter customParameter) {
        for (b1 b1Var : this.f23199c) {
            if (customParameter.b().equals(b1Var.a()) && b1Var.a(customParameter)) {
                return true;
            }
        }
        return false;
    }
}
