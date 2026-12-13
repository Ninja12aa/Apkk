package e7;

import X4.AbstractC0315o;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class T {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f11752a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f11753b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z6.h f11754c;

    public /* synthetic */ T(AtomicBoolean atomicBoolean, HashMap hashMap, Z6.h hVar) {
        this.f11752a = atomicBoolean;
        this.f11753b = hashMap;
        this.f11754c = hVar;
    }

    public final void a(FirebaseAuth firebaseAuth) {
        AtomicBoolean atomicBoolean = this.f11752a;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
            return;
        }
        AbstractC0315o abstractC0315o = firebaseAuth.f10927f;
        HashMap hashMap = this.f11753b;
        if (abstractC0315o == null) {
            hashMap.put("user", null);
        } else {
            hashMap.put("user", t2.c.s(t2.c.w(abstractC0315o)));
        }
        this.f11754c.b(hashMap);
    }
}
