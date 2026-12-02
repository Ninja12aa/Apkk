package B0;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import g.C0997a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import s5.C1678f;
import t5.AbstractC1728g;
import t5.AbstractC1729h;
import t5.AbstractC1731j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f434a;

    public /* synthetic */ T(int i6) {
        this.f434a = i6;
    }

    public final Object a(Intent intent, int i6) {
        List arrayList;
        boolean z3;
        switch (this.f434a) {
            case 0:
                return new C0997a(intent, i6);
            case 1:
                if (i6 != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data == null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Uri data2 = intent.getData();
                    if (data2 != null) {
                        linkedHashSet.add(data2);
                    }
                    ClipData clipData = intent.getClipData();
                    if (clipData == null && linkedHashSet.isEmpty()) {
                        arrayList = t5.p.f13078H;
                    } else {
                        if (clipData != null) {
                            int itemCount = clipData.getItemCount();
                            for (int i7 = 0; i7 < itemCount; i7++) {
                                Uri uri = clipData.getItemAt(i7).getUri();
                                if (uri != null) {
                                    linkedHashSet.add(uri);
                                }
                            }
                        }
                        arrayList = new ArrayList(linkedHashSet);
                    }
                    return (Uri) AbstractC1729h.o(arrayList);
                }
                return data;
            case 2:
                if (i6 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList2 = new ArrayList(intArrayExtra.length);
                        for (int i8 : intArrayExtra) {
                            if (i8 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            arrayList2.add(Boolean.valueOf(z3));
                        }
                        ArrayList f2 = AbstractC1728g.f(stringArrayExtra);
                        Iterator it = f2.iterator();
                        Iterator it2 = arrayList2.iterator();
                        ArrayList arrayList3 = new ArrayList(Math.min(AbstractC1731j.f(f2), AbstractC1731j.f(arrayList2)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList3.add(new C1678f(it.next(), it2.next()));
                        }
                        return t5.s.g(arrayList3);
                    }
                }
                return t5.q.f13079H;
            default:
                return new C0997a(intent, i6);
        }
    }
}
