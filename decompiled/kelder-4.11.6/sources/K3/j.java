package K3;

import B.C0009c0;
import F2.C;
import X2.AbstractC0274k3;
import X2.AbstractC0352x4;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;
import k3.C1504q;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final C2.d[] f2289a = new C2.d[0];

    /* renamed from: b, reason: collision with root package name */
    public static final C2.d f2290b;

    /* renamed from: c, reason: collision with root package name */
    public static final W2.l f2291c;

    static {
        C2.d dVar = new C2.d("vision.barcode", 1L);
        C2.d dVar2 = new C2.d("vision.custom.ica", 1L);
        C2.d dVar3 = new C2.d("vision.face", 1L);
        C2.d dVar4 = new C2.d("vision.ica", 1L);
        C2.d dVar5 = new C2.d("vision.ocr", 1L);
        f2290b = dVar5;
        new C2.d("mlkit.ocr.chinese", 1L);
        new C2.d("mlkit.ocr.common", 1L);
        new C2.d("mlkit.ocr.devanagari", 1L);
        new C2.d("mlkit.ocr.japanese", 1L);
        new C2.d("mlkit.ocr.korean", 1L);
        C2.d dVar6 = new C2.d("mlkit.langid", 1L);
        C2.d dVar7 = new C2.d("mlkit.nlclassifier", 1L);
        C2.d dVar8 = new C2.d("tflite_dynamite", 1L);
        C2.d dVar9 = new C2.d("mlkit.barcode.ui", 1L);
        C2.d dVar10 = new C2.d("mlkit.smartreply", 1L);
        B4.a aVar = new B4.a(2, (byte) 0);
        aVar.k("barcode", dVar);
        aVar.k("custom_ica", dVar2);
        aVar.k("face", dVar3);
        aVar.k("ica", dVar4);
        aVar.k("ocr", dVar5);
        aVar.k("langid", dVar6);
        aVar.k("nlclassifier", dVar7);
        aVar.k("tflite_dynamite", dVar8);
        aVar.k("barcode_ui", dVar9);
        aVar.k("smart_reply", dVar10);
        W2.e eVar = (W2.e) aVar.f390d;
        if (eVar != null) {
            throw eVar.a();
        }
        W2.l a3 = W2.l.a(aVar.f388b, (Object[]) aVar.f389c, aVar);
        W2.e eVar2 = (W2.e) aVar.f390d;
        if (eVar2 != null) {
            throw eVar2.a();
        }
        f2291c = a3;
        B4.a aVar2 = new B4.a(2, (byte) 0);
        aVar2.k("com.google.android.gms.vision.barcode", dVar);
        aVar2.k("com.google.android.gms.vision.custom.ica", dVar2);
        aVar2.k("com.google.android.gms.vision.face", dVar3);
        aVar2.k("com.google.android.gms.vision.ica", dVar4);
        aVar2.k("com.google.android.gms.vision.ocr", dVar5);
        aVar2.k("com.google.android.gms.mlkit.langid", dVar6);
        aVar2.k("com.google.android.gms.mlkit.nlclassifier", dVar7);
        aVar2.k("com.google.android.gms.tflite_dynamite", dVar8);
        aVar2.k("com.google.android.gms.mlkit_smartreply", dVar10);
        W2.e eVar3 = (W2.e) aVar2.f390d;
        if (eVar3 != null) {
            throw eVar3.a();
        }
        W2.l.a(aVar2.f388b, (Object[]) aVar2.f389c, aVar2);
        W2.e eVar4 = (W2.e) aVar2.f390d;
        if (eVar4 != null) {
            throw eVar4.a();
        }
    }

    public static void a(Context context) {
        W2.b bVar = W2.d.f3577T;
        Object[] objArr = {"ocr"};
        AbstractC0274k3.a(1, objArr);
        W2.g gVar = new W2.g(1, objArr);
        C2.g.f822b.getClass();
        if (C2.g.a(context) < 221500000) {
            Intent intent = new Intent();
            intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intent.setAction("com.google.android.gms.vision.DEPENDENCY");
            intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", gVar));
            intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
            context.sendBroadcast(intent);
            return;
        }
        int i5 = gVar.f3584V;
        C2.d[] dVarArr = new C2.d[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            C2.d dVar = (C2.d) f2291c.get(gVar.get(i6));
            C.h(dVar);
            dVarArr[i6] = dVar;
        }
        b(context, dVarArr);
    }

    public static void b(Context context, final C2.d[] dVarArr) {
        C1504q d4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new D2.k() { // from class: K3.s
            @Override // D2.k
            public final C2.d[] a() {
                C2.d[] dVarArr2 = j.f2289a;
                return dVarArr;
            }
        });
        C.b(!arrayList.isEmpty(), "APIs must not be empty.");
        J2.f fVar = new J2.f(context, null, J2.f.f2164k, D2.b.f1195a, D2.f.f1197c);
        TreeSet treeSet = new TreeSet(J2.b.f2160T);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((D2.k) it.next()).a());
        }
        J2.a aVar = new J2.a(new ArrayList(treeSet), true, null, null);
        if (aVar.f2156S.isEmpty()) {
            d4 = AbstractC0352x4.e(new I2.c(0, false));
        } else {
            E2.j b2 = E2.j.b();
            b2.f1350a = new C2.d[]{R2.d.f2996d};
            b2.f1351b = true;
            b2.f1352c = 27304;
            b2.f1353d = new C0009c0(24, fVar, aVar);
            d4 = fVar.d(0, b2.a());
        }
        d4.n(new I3.a(7));
    }
}
