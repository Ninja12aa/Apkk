package com.onesignal;

import com.onesignal.j4;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class k4 implements x3 {

    class a extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ z3 f25310a;

        a(z3 z3Var) {
            this.f25310a = z3Var;
        }

        @Override // com.onesignal.j4.g
        public void a(int i10, String str, Throwable th) {
            this.f25310a.a(i10, str, th);
        }

        @Override // com.onesignal.j4.g
        public void b(String str) {
            this.f25310a.onSuccess(str);
        }
    }

    k4() {
    }

    @Override // com.onesignal.x3
    public void a(String str, JSONObject jSONObject, z3 z3Var) {
        j4.j(str, jSONObject, new a(z3Var));
    }
}
