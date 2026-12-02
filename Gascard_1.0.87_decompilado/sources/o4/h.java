package o4;

import O2.AbstractC0291n6;
import V4.D;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import t2.AbstractC1711g;
import t2.C1710f;
import t2.InterfaceC1707c;
import v2.v;
import z2.C1943c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final s2.d[] f12206a = new s2.d[0];

    /* renamed from: b, reason: collision with root package name */
    public static final s2.d f12207b;

    /* renamed from: c, reason: collision with root package name */
    public static final N2.l f12208c;

    /* renamed from: d, reason: collision with root package name */
    public static final N2.l f12209d;

    static {
        s2.d dVar = new s2.d("vision.barcode", 1L);
        f12207b = dVar;
        s2.d dVar2 = new s2.d("vision.custom.ica", 1L);
        s2.d dVar3 = new s2.d("vision.face", 1L);
        s2.d dVar4 = new s2.d("vision.ica", 1L);
        s2.d dVar5 = new s2.d("vision.ocr", 1L);
        s2.d dVar6 = new s2.d("mlkit.langid", 1L);
        s2.d dVar7 = new s2.d("mlkit.nlclassifier", 1L);
        s2.d dVar8 = new s2.d("tflite_dynamite", 1L);
        s2.d dVar9 = new s2.d("mlkit.barcode.ui", 1L);
        s2.d dVar10 = new s2.d("mlkit.smartreply", 1L);
        M4.j jVar = new M4.j(1, false);
        jVar.f("barcode", dVar);
        jVar.f("custom_ica", dVar2);
        jVar.f("face", dVar3);
        jVar.f("ica", dVar4);
        jVar.f("ocr", dVar5);
        jVar.f("langid", dVar6);
        jVar.f("nlclassifier", dVar7);
        jVar.f("tflite_dynamite", dVar8);
        jVar.f("barcode_ui", dVar9);
        jVar.f("smart_reply", dVar10);
        N2.e eVar = (N2.e) jVar.f2153c;
        if (eVar == null) {
            N2.l a6 = N2.l.a(jVar.f2151a, (Object[]) jVar.f2152b, jVar);
            N2.e eVar2 = (N2.e) jVar.f2153c;
            if (eVar2 == null) {
                f12208c = a6;
                M4.j jVar2 = new M4.j(1, false);
                jVar2.f("com.google.android.gms.vision.barcode", dVar);
                jVar2.f("com.google.android.gms.vision.custom.ica", dVar2);
                jVar2.f("com.google.android.gms.vision.face", dVar3);
                jVar2.f("com.google.android.gms.vision.ica", dVar4);
                jVar2.f("com.google.android.gms.vision.ocr", dVar5);
                jVar2.f("com.google.android.gms.mlkit.langid", dVar6);
                jVar2.f("com.google.android.gms.mlkit.nlclassifier", dVar7);
                jVar2.f("com.google.android.gms.tflite_dynamite", dVar8);
                jVar2.f("com.google.android.gms.mlkit_smartreply", dVar10);
                N2.e eVar3 = (N2.e) jVar2.f2153c;
                if (eVar3 == null) {
                    N2.l a7 = N2.l.a(jVar2.f2151a, (Object[]) jVar2.f2152b, jVar2);
                    N2.e eVar4 = (N2.e) jVar2.f2153c;
                    if (eVar4 == null) {
                        f12209d = a7;
                        return;
                    }
                    throw eVar4.a();
                }
                throw eVar3.a();
            }
            throw eVar2.a();
        }
        throw eVar.a();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [t2.g, A2.i] */
    public static void a(Context context, List list) {
        b3.o d6;
        s2.f.f12779b.getClass();
        if (s2.f.a(context) >= 221500000) {
            s2.d[] b6 = b(f12208c, list);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new p(b6, 0));
            v.a("APIs must not be empty.", !arrayList.isEmpty());
            ?? abstractC1711g = new AbstractC1711g(context, null, A2.i.f39k, InterfaceC1707c.f13019V, C1710f.f13021c);
            A2.a b7 = A2.a.b(arrayList, true);
            if (b7.f29H.isEmpty()) {
                d6 = AbstractC0291n6.e(new C1943c(0, false));
            } else {
                D b8 = D.b();
                b8.f4677d = new s2.d[]{I2.b.f1472c};
                b8.f4674a = true;
                b8.f4675b = 27304;
                b8.f4676c = new A2.f((A2.i) abstractC1711g, b7);
                d6 = abstractC1711g.d(0, b8.a());
            }
            d6.j(new n1.h(13));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static s2.d[] b(N2.l lVar, List list) {
        s2.d[] dVarArr = new s2.d[list.size()];
        for (int i6 = 0; i6 < list.size(); i6++) {
            s2.d dVar = (s2.d) lVar.get(list.get(i6));
            v.g(dVar);
            dVarArr[i6] = dVar;
        }
        return dVarArr;
    }
}
