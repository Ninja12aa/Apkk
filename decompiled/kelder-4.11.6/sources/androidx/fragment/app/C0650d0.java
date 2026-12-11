package androidx.fragment.app;

import X2.AbstractC0328t4;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import g.C1330a;
import g.C1339j;
import g.C1340k;
import h.AbstractC1423b;
import h.C1422a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: androidx.fragment.app.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0650d0 extends AbstractC1423b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5936a;

    public /* synthetic */ C0650d0(int i5) {
        this.f5936a = i5;
    }

    @Override // h.AbstractC1423b
    public final Intent a(M m6, Object obj) {
        Bundle bundleExtra;
        switch (this.f5936a) {
            case 0:
                C1339j c1339j = (C1339j) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = c1339j.f8934T;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        c1339j = new C1339j(c1339j.f8933S, null, c1339j.f8935U, c1339j.f8936V);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c1339j);
                if (j0.J(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                return d(m6, (C1340k) obj);
            case 2:
                String[] input = (String[]) obj;
                kotlin.jvm.internal.l.f(input, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
                kotlin.jvm.internal.l.e(putExtra, "putExtra(...)");
                return putExtra;
            default:
                Intent input2 = (Intent) obj;
                kotlin.jvm.internal.l.f(input2, "input");
                return input2;
        }
    }

    @Override // h.AbstractC1423b
    public C1422a b(M m6, Object obj) {
        switch (this.f5936a) {
            case 1:
                kotlin.jvm.internal.l.f((C1340k) obj, "input");
                return null;
            case 2:
                String[] input = (String[]) obj;
                kotlin.jvm.internal.l.f(input, "input");
                if (input.length == 0) {
                    return new C1422a(G4.t.f1730S);
                }
                for (String str : input) {
                    if (AbstractC0328t4.a(m6, str) != 0) {
                        return null;
                    }
                }
                int c6 = G4.v.c(input.length);
                if (c6 < 16) {
                    c6 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(c6);
                for (String str2 : input) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new C1422a(linkedHashMap);
            default:
                return super.b(m6, obj);
        }
    }

    @Override // h.AbstractC1423b
    public final Object c(int i5, Intent intent) {
        List arrayList;
        switch (this.f5936a) {
            case 0:
                return new C1330a(i5, intent);
            case 1:
                if (i5 != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data != null) {
                    return data;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data2 = intent.getData();
                if (data2 != null) {
                    linkedHashSet.add(data2);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    arrayList = G4.s.f1729S;
                } else {
                    if (clipData != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i6 = 0; i6 < itemCount; i6++) {
                            Uri uri = clipData.getItemAt(i6).getUri();
                            if (uri != null) {
                                linkedHashSet.add(uri);
                            }
                        }
                    }
                    arrayList = new ArrayList(linkedHashSet);
                }
                return (Uri) G4.k.n(arrayList);
            case 2:
                G4.t tVar = G4.t.f1730S;
                if (i5 != -1 || intent == null) {
                    return tVar;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return tVar;
                }
                ArrayList arrayList2 = new ArrayList(intArrayExtra.length);
                for (int i7 : intArrayExtra) {
                    arrayList2.add(Boolean.valueOf(i7 == 0));
                }
                ArrayList arrayList3 = new ArrayList();
                for (String str : stringArrayExtra) {
                    if (str != null) {
                        arrayList3.add(str);
                    }
                }
                Iterator it = arrayList3.iterator();
                Iterator it2 = arrayList2.iterator();
                ArrayList arrayList4 = new ArrayList(Math.min(G4.m.i(arrayList3, 10), G4.m.i(arrayList2, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList4.add(new F4.h(it.next(), it2.next()));
                }
                return G4.v.g(arrayList4);
            default:
                return new C1330a(i5, intent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r0 >= 2) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.Intent d(android.content.Context r4, g.C1340k r5) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.f(r5, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            r2 = 1
            if (r0 < r1) goto L12
            goto L1d
        L12:
            r1 = 30
            if (r0 < r1) goto L1f
            int r0 = G1.c.A()
            r1 = 2
            if (r0 < r1) goto L1f
        L1d:
            r0 = r2
            goto L20
        L1f:
            r0 = 0
        L20:
            if (r0 == 0) goto L3d
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = "android.provider.action.PICK_IMAGES"
            r4.<init>(r0)
            h.h r0 = r5.f8937a
            java.lang.String r0 = X2.AbstractC0305p4.b(r0)
            r4.setType(r0)
            h.d r5 = r5.f8939c
            r5.getClass()
            java.lang.String r5 = "android.provider.extra.PICK_IMAGES_LAUNCH_TAB"
            r4.putExtra(r5, r2)
            return r4
        L3d:
            android.content.pm.ResolveInfo r0 = X2.AbstractC0305p4.a(r4)
            if (r0 == 0) goto L77
            android.content.pm.ResolveInfo r4 = X2.AbstractC0305p4.a(r4)
            if (r4 == 0) goto L6f
            android.content.pm.ActivityInfo r4 = r4.activityInfo
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "androidx.activity.result.contract.action.PICK_IMAGES"
            r0.<init>(r1)
            android.content.pm.ApplicationInfo r1 = r4.applicationInfo
            java.lang.String r1 = r1.packageName
            java.lang.String r4 = r4.name
            r0.setClassName(r1, r4)
            h.h r4 = r5.f8937a
            java.lang.String r4 = X2.AbstractC0305p4.b(r4)
            r0.setType(r4)
            h.d r4 = r5.f8939c
            r4.getClass()
            java.lang.String r4 = "androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB"
            r0.putExtra(r4, r2)
            return r0
        L6f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Required value was null."
            r4.<init>(r5)
            throw r4
        L77:
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.OPEN_DOCUMENT"
            r4.<init>(r0)
            h.h r5 = r5.f8937a
            java.lang.String r5 = X2.AbstractC0305p4.b(r5)
            r4.setType(r5)
            java.lang.String r5 = r4.getType()
            if (r5 != 0) goto L9f
        */
        //  java.lang.String r5 = "*/*"
        /*
            r4.setType(r5)
            java.lang.String r5 = "image/*"
            java.lang.String r0 = "video/*"
            java.lang.String[] r5 = new java.lang.String[]{r5, r0}
            java.lang.String r0 = "android.intent.extra.MIME_TYPES"
            r4.putExtra(r0, r5)
        L9f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0650d0.d(android.content.Context, g.k):android.content.Intent");
    }
}
