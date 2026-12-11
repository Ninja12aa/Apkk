package E0;

import F0.j;
import F0.k;
import F4.l;
import X2.AbstractC0317s;
import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final k f1236a;

    /* renamed from: b, reason: collision with root package name */
    public final j f1237b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f1238c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1239d;

    /* renamed from: e, reason: collision with root package name */
    public final l f1240e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f1241f;

    public d(Context context, String sharedPreferencesName, Set keysToMigrate, k kVar, j jVar) {
        kotlin.jvm.internal.l.f(sharedPreferencesName, "sharedPreferencesName");
        kotlin.jvm.internal.l.f(keysToMigrate, "keysToMigrate");
        a aVar = new a(0, context, sharedPreferencesName);
        this.f1236a = kVar;
        this.f1237b = jVar;
        this.f1238c = context;
        this.f1239d = sharedPreferencesName;
        this.f1240e = AbstractC0317s.b(aVar);
        this.f1241f = keysToMigrate == e.f1242a ? null : new LinkedHashSet(keysToMigrate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        if (r5.isEmpty() == false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.Object r5, K4.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof E0.c
            if (r0 == 0) goto L13
            r0 = r6
            E0.c r0 = (E0.c) r0
            int r1 = r0.f1235V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1235V = r1
            goto L18
        L13:
            E0.c r0 = new E0.c
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f1233T
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f1235V
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            E0.d r5 = r0.f1232S
            X2.AbstractC0323t.b(r6)
            goto L42
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            X2.AbstractC0323t.b(r6)
            r0.f1232S = r4
            r0.f1235V = r3
            F0.k r6 = r4.f1236a
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            r5 = r4
        L42:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L4d
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L4d:
            java.util.LinkedHashSet r6 = r5.f1241f
            F4.l r5 = r5.f1240e
            r0 = 0
            if (r6 != 0) goto L6c
            java.lang.Object r5 = r5.getValue()
            android.content.SharedPreferences r5 = (android.content.SharedPreferences) r5
            java.util.Map r5 = r5.getAll()
            java.lang.String r6 = "sharedPrefs.all"
            kotlin.jvm.internal.l.e(r5, r6)
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L6a
            goto L8f
        L6a:
            r3 = r0
            goto L8f
        L6c:
            java.lang.Object r5 = r5.getValue()
            android.content.SharedPreferences r5 = (android.content.SharedPreferences) r5
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L79
            goto L6a
        L79:
            java.util.Iterator r6 = r6.iterator()
        L7d:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L6a
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L7d
        L8f:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.d.a(java.lang.Object, K4.c):java.lang.Object");
    }
}
