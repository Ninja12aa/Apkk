package e7;

import X4.AbstractC0315o;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: e7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0689a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f11767a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f11768b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z6.h f11769c;

    public /* synthetic */ C0689a(AtomicBoolean atomicBoolean, HashMap hashMap, Z6.h hVar) {
        this.f11767a = atomicBoolean;
        this.f11768b = hashMap;
        this.f11769c = hVar;
    }

    public final void a(FirebaseAuth firebaseAuth) {
        AtomicBoolean atomicBoolean = this.f11767a;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
            return;
        }
        AbstractC0315o abstractC0315o = firebaseAuth.f10927f;
        HashMap hashMap = this.f11768b;
        if (abstractC0315o == null) {
            hashMap.put("user", null);
        } else {
            hashMap.put("user", t2.c.s(t2.c.w(abstractC0315o)));
        }
        this.f11769c.b(hashMap);
    }
}
