package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.google.common.base.C2364a;
import com.google.common.base.Suppliers;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.va, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1915va implements com.google.common.base.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f18433a;

    public /* synthetic */ C1915va(Context context) {
        this.f18433a = context;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.internal.measurement.qa] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.google.android.gms.internal.measurement.ra] */
    @Override // com.google.common.base.A
    public final Object get() {
        Object obj = C1898ua.f18411j;
        byte[] bArr = null;
        final C1864sa c1864sa = new C1864sa(bArr);
        Context context = this.f18433a;
        c1864sa.f18352a = context;
        context.getClass();
        if (c1864sa.f18353b == null) {
            c1864sa.f18353b = C1898ua.f18414m;
        }
        if (c1864sa.f18354c == null) {
            final Context context2 = c1864sa.f18352a;
            c1864sa.f18354c = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.xa
                @Override // com.google.common.base.A
                public final Object get() {
                    Object obj2 = C1898ua.f18411j;
                    p243p5.a aVar = I9.f17487a;
                    return new Ya(new W9(context2));
                }
            });
        }
        if (c1864sa.f18355d == null) {
            c1864sa.f18355d = new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.ra
                @Override // com.google.common.base.A
                public final Object get() {
                    return new com.google.common.base.t(new Rc(c1864sa.f18353b, 10));
                }
            };
        }
        if (c1864sa.f18356e == null) {
            Context context3 = c1864sa.f18352a;
            final ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, new Hd(new Gd(context3, null), bArr), new Md());
            c1864sa.f18356e = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.wa
                @Override // com.google.common.base.A
                public final /* synthetic */ Object get() {
                    Object obj2 = C1898ua.f18411j;
                    return new Dd(arrayList);
                }
            });
        }
        if (c1864sa.f18357f == null) {
            c1864sa.f18357f = new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.qa
                @Override // com.google.common.base.A
                public final Object get() {
                    Context context4 = c1864sa.f18352a;
                    Object obj2 = C1898ua.f18411j;
                    try {
                        ApplicationInfo applicationInfo = context4.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                        applicationInfo.getClass();
                        return new com.google.common.base.t(applicationInfo);
                    } catch (PackageManager.NameNotFoundException unused) {
                        return C2364a.f20516a;
                    }
                }
            };
        }
        return new C1898ua(c1864sa.f18352a, c1864sa.f18353b, c1864sa.f18354c, c1864sa.f18355d, c1864sa.f18356e, c1864sa.f18357f, null);
    }
}
