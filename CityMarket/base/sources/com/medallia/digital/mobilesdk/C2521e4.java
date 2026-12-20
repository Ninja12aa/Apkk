package com.medallia.digital.mobilesdk;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2521e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2538h3 f24694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2538h3.a f24696c;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e4$a */
    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            C2538h3.a aVar = C2521e4.this.f24696c;
            if (aVar != null) {
                aVar.a(c2502b3);
            }
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            C2538h3.a aVar = C2521e4.this.f24696c;
            if (aVar != null) {
                aVar.a(c2514d3);
            }
        }
    }

    public C2521e4(C2538h3 c2538h3, String str) {
        this.f24694a = c2538h3;
        this.f24695b = str;
    }

    public void a(C2538h3.a aVar) {
        this.f24696c = aVar;
        if (!TextUtils.isEmpty(this.f24695b)) {
            this.f24694a.a(this.f24695b, null, null, C2555k2.f().i().a().a().intValue(), new a());
            return;
        }
        C2538h3.a aVar2 = this.f24696c;
        if (aVar2 != null) {
            aVar2.a((C2502b3) null);
        }
    }
}
