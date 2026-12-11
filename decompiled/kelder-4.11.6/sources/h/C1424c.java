package h;

import G4.s;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.M;
import g.C1340k;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;

/* renamed from: h.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1424c extends AbstractC1423b {

    /* renamed from: a, reason: collision with root package name */
    public final int f9863a;

    public C1424c(int i5) {
        this.f9863a = i5;
        if (i5 <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }

    @Override // h.AbstractC1423b
    public final C1422a b(M m6, Object obj) {
        C1340k input = (C1340k) obj;
        l.f(input, "input");
        return null;
    }

    @Override // h.AbstractC1423b
    public final Object c(int i5, Intent intent) {
        if (i5 != -1) {
            intent = null;
        }
        s sVar = s.f1729S;
        if (intent == null) {
            return sVar;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Uri data = intent.getData();
        if (data != null) {
            linkedHashSet.add(data);
        }
        ClipData clipData = intent.getClipData();
        if (clipData == null && linkedHashSet.isEmpty()) {
            return sVar;
        }
        if (clipData != null) {
            int itemCount = clipData.getItemCount();
            for (int i6 = 0; i6 < itemCount; i6++) {
                Uri uri = clipData.getItemAt(i6).getUri();
                if (uri != null) {
                    linkedHashSet.add(uri);
                }
            }
        }
        return new ArrayList(linkedHashSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r0 >= 2) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    @Override // h.AbstractC1423b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent a(android.content.Context r6, g.C1340k r7) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.f(r6, r0)
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.f(r7, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            r2 = 1
            r3 = 0
            if (r0 < r1) goto L13
            goto L1e
        L13:
            r1 = 30
            if (r0 < r1) goto L20
            int r0 = G1.c.A()
            r1 = 2
            if (r0 < r1) goto L20
        L1e:
            r0 = r2
            goto L21
        L20:
            r0 = r3
        L21:
            int r1 = r5.f9863a
            if (r0 == 0) goto L60
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r0 = "android.provider.action.PICK_IMAGES"
            r6.<init>(r0)
            h.h r0 = r7.f8937a
            java.lang.String r0 = X2.AbstractC0305p4.b(r0)
            r6.setType(r0)
            int r0 = r7.f8938b
            int r0 = java.lang.Math.min(r1, r0)
            if (r0 <= r2) goto L58
            int r1 = F1.b.a()
            if (r0 > r1) goto L58
            java.lang.String r1 = "android.provider.extra.PICK_IMAGES_MAX"
            r6.putExtra(r1, r0)
            h.d r7 = r7.f8939c
            r7.getClass()
            java.lang.String r7 = "android.provider.extra.PICK_IMAGES_LAUNCH_TAB"
            r6.putExtra(r7, r2)
            java.lang.String r7 = "android.provider.extra.PICK_IMAGES_IN_ORDER"
            r6.putExtra(r7, r3)
            return r6
        L58:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()"
            r6.<init>(r7)
            throw r6
        L60:
            android.content.pm.ResolveInfo r0 = X2.AbstractC0305p4.a(r6)
            if (r0 == 0) goto Lb4
            android.content.pm.ResolveInfo r6 = X2.AbstractC0305p4.a(r6)
            if (r6 == 0) goto Lac
            android.content.pm.ActivityInfo r6 = r6.activityInfo
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r4 = "androidx.activity.result.contract.action.PICK_IMAGES"
            r0.<init>(r4)
            android.content.pm.ApplicationInfo r4 = r6.applicationInfo
            java.lang.String r4 = r4.packageName
            java.lang.String r6 = r6.name
            r0.setClassName(r4, r6)
            h.h r6 = r7.f8937a
            java.lang.String r6 = X2.AbstractC0305p4.b(r6)
            r0.setType(r6)
            int r6 = r7.f8938b
            int r6 = java.lang.Math.min(r1, r6)
            if (r6 <= r2) goto La4
            java.lang.String r1 = "androidx.activity.result.contract.extra.PICK_IMAGES_MAX"
            r0.putExtra(r1, r6)
            h.d r6 = r7.f8939c
            r6.getClass()
            java.lang.String r6 = "androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB"
            r0.putExtra(r6, r2)
            java.lang.String r6 = "androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER"
            r0.putExtra(r6, r3)
            return r0
        La4:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Max items must be greater than 1"
            r6.<init>(r7)
            throw r6
        Lac:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Required value was null."
            r6.<init>(r7)
            throw r6
        Lb4:
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.OPEN_DOCUMENT"
            r6.<init>(r0)
            h.h r7 = r7.f8937a
            java.lang.String r7 = X2.AbstractC0305p4.b(r7)
            r6.setType(r7)
            java.lang.String r7 = "android.intent.extra.ALLOW_MULTIPLE"
            r6.putExtra(r7, r2)
            java.lang.String r7 = r6.getType()
            if (r7 != 0) goto Le1
        */
        //  java.lang.String r7 = "*/*"
        /*
            r6.setType(r7)
            java.lang.String r7 = "image/*"
            java.lang.String r0 = "video/*"
            java.lang.String[] r7 = new java.lang.String[]{r7, r0}
            java.lang.String r0 = "android.intent.extra.MIME_TYPES"
            r6.putExtra(r0, r7)
        Le1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: h.C1424c.a(android.content.Context, g.k):android.content.Intent");
    }
}
