package i;

import a7.C0363a;
import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import android.util.Log;
import h.C0776a;
import h.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import l0.C0930M;
import u2.i;
import x7.C1496e;
import y7.o;
import y7.p;
import y7.s;

/* renamed from: i.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0794g extends t2.c {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f12417j;

    public /* synthetic */ C0794g(int i9) {
        this.f12417j = i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r0 >= 2) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent G(Activity context, j input) {
        boolean z8;
        int extensionVersion;
        k.f(context, "context");
        k.f(input, "input");
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 33) {
            if (i9 >= 30) {
                extensionVersion = SdkExtensions.getExtensionVersion(30);
            }
            z8 = false;
            if (!z8) {
                Intent intent = new Intent("android.provider.action.PICK_IMAGES");
                intent.setType(i.w(input.f12325a));
                input.f12327c.getClass();
                intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
                return intent;
            }
            if (i.u(context) == null) {
                Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent2.setType(i.w(input.f12325a));
                if (intent2.getType() == null) {
                    intent2.setType("*/*");
                    intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                }
                return intent2;
            }
            ResolveInfo u6 = i.u(context);
            if (u6 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo = u6.activityInfo;
            Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
            intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
            intent3.setType(i.w(input.f12325a));
            input.f12327c.getClass();
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            return intent3;
        }
        z8 = true;
        if (!z8) {
        }
    }

    @Override // t2.c
    public final Intent g(AbstractActivityC0918A abstractActivityC0918A, Object obj) {
        Bundle bundleExtra;
        switch (this.f12417j) {
            case 0:
                return G(abstractActivityC0918A, (j) obj);
            case 1:
                String[] input = (String[]) obj;
                k.f(input, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
                k.e(putExtra, "putExtra(...)");
                return putExtra;
            case 2:
                Intent input2 = (Intent) obj;
                k.f(input2, "input");
                return input2;
            default:
                h.i iVar = (h.i) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = iVar.f12322b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        iVar = new h.i(iVar.f12321a, null, iVar.f12323c, iVar.f12324d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", iVar);
                if (C0930M.J(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
        }
    }

    @Override // t2.c
    public C0363a p(AbstractActivityC0918A abstractActivityC0918A, Object obj) {
        switch (this.f12417j) {
            case 0:
                k.f((j) obj, "input");
                return null;
            case 1:
                String[] input = (String[]) obj;
                k.f(input, "input");
                if (input.length == 0) {
                    return new C0363a(p.f17860a, 12);
                }
                for (String str : input) {
                    if (J.d.a(abstractActivityC0918A, str) != 0) {
                        return null;
                    }
                }
                int D8 = s.D(input.length);
                if (D8 < 16) {
                    D8 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(D8);
                for (String str2 : input) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new C0363a(linkedHashMap, 12);
            default:
                return super.p(abstractActivityC0918A, obj);
        }
    }

    @Override // t2.c
    public final Object x(Intent intent, int i9) {
        List arrayList;
        switch (this.f12417j) {
            case 0:
                if (i9 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Uri data2 = intent.getData();
                        if (data2 != null) {
                            linkedHashSet.add(data2);
                        }
                        ClipData clipData = intent.getClipData();
                        if (clipData == null && linkedHashSet.isEmpty()) {
                            arrayList = o.f17859a;
                        } else {
                            if (clipData != null) {
                                int itemCount = clipData.getItemCount();
                                for (int i10 = 0; i10 < itemCount; i10++) {
                                    Uri uri = clipData.getItemAt(i10).getUri();
                                    if (uri != null) {
                                        linkedHashSet.add(uri);
                                    }
                                }
                            }
                            arrayList = new ArrayList(linkedHashSet);
                        }
                        break;
                    }
                }
                break;
            case 1:
                p pVar = p.f17860a;
                if (i9 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList2 = new ArrayList(intArrayExtra.length);
                        for (int i11 : intArrayExtra) {
                            arrayList2.add(Boolean.valueOf(i11 == 0));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (String str : stringArrayExtra) {
                            if (str != null) {
                                arrayList3.add(str);
                            }
                        }
                        Iterator it = arrayList3.iterator();
                        Iterator it2 = arrayList2.iterator();
                        ArrayList arrayList4 = new ArrayList(Math.min(y7.i.L(arrayList3), y7.i.L(arrayList2)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList4.add(new C1496e(it.next(), it2.next()));
                        }
                        break;
                    }
                }
                break;
        }
        return new C0776a(intent, i9);
    }
}
