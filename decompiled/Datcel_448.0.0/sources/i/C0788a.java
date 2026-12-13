package i;

import a7.C0363a;
import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import h.j;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import u2.i;
import y7.o;

/* renamed from: i.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0788a extends t2.c {

    /* renamed from: j, reason: collision with root package name */
    public final int f12412j;

    public C0788a(int i9) {
        this.f12412j = i9;
        if (i9 <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r0 >= 2) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    @Override // t2.c
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent g(Activity context, j input) {
        boolean z8;
        int pickImagesMaxLimit;
        int extensionVersion;
        k.f(context, "context");
        k.f(input, "input");
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 33) {
            if (i9 >= 30) {
                extensionVersion = SdkExtensions.getExtensionVersion(30);
            }
            z8 = false;
            int i10 = this.f12412j;
            if (!z8) {
                Intent intent = new Intent("android.provider.action.PICK_IMAGES");
                intent.setType(i.w(input.f12325a));
                int min = Math.min(i10, input.f12326b);
                if (min > 1) {
                    pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                    if (min <= pickImagesMaxLimit) {
                        intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", min);
                        input.f12327c.getClass();
                        intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
                        intent.putExtra("android.provider.extra.PICK_IMAGES_IN_ORDER", false);
                        return intent;
                    }
                }
                throw new IllegalArgumentException("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
            }
            if (i.u(context) == null) {
                Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent2.setType(i.w(input.f12325a));
                intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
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
            int min2 = Math.min(i10, input.f12326b);
            if (min2 <= 1) {
                throw new IllegalArgumentException("Max items must be greater than 1");
            }
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", min2);
            input.f12327c.getClass();
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER", false);
            return intent3;
        }
        z8 = true;
        int i102 = this.f12412j;
        if (!z8) {
        }
    }

    @Override // t2.c
    public final C0363a p(AbstractActivityC0918A abstractActivityC0918A, Object obj) {
        j input = (j) obj;
        k.f(input, "input");
        return null;
    }

    @Override // t2.c
    public final Object x(Intent intent, int i9) {
        if (i9 != -1) {
            intent = null;
        }
        o oVar = o.f17859a;
        if (intent != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Uri data = intent.getData();
            if (data != null) {
                linkedHashSet.add(data);
            }
            ClipData clipData = intent.getClipData();
            if (clipData != null || !linkedHashSet.isEmpty()) {
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i10 = 0; i10 < itemCount; i10++) {
                        Uri uri = clipData.getItemAt(i10).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            }
        }
        return oVar;
    }
}
