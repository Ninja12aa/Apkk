package com.google.mlkit.common.sdkinternal;

import F5.c;
import F5.i;
import W5.C1246k;
import W5.C1247l;
import W5.InterfaceC1241f;
import W5.InterfaceC1245j;
import W5.K;
import W5.m;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.AbstractC2049g;
import com.google.android.gms.internal.mlkit_common.AbstractC2078j;
import com.google.android.gms.internal.mlkit_common.C2029e;
import com.google.android.gms.internal.mlkit_common.C2059h;
import com.google.android.gms.internal.mlkit_common.C2069i;
import com.google.android.gms.internal.mlkit_common.C2096l;
import com.google.android.gms.internal.mlkit_common.C2105m;
import com.google.android.gms.internal.mlkit_common.r;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p227o5.C3127d;
import p227o5.C3129f;
import p243p5.j;
import p259q5.AbstractC3218t;
import p259q5.C3201k;
import p259q5.C3203l;
import p259q5.C3211p;
import p259q5.InterfaceC3213q;
import p275r5.C3247p;
import p323u5.b;
import p323u5.d;
import p323u5.e;
import p339v5.a;
import p339v5.u;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public class OptionalModuleUtils {

    @NonNull
    public static final String BARCODE = "barcode";

    @NonNull
    public static final String BARCODE_MODULE_ID = "com.google.android.gms.vision.barcode";

    @NonNull
    public static final String CUSTOM_ICA = "custom_ica";

    @NonNull
    public static final String CUSTOM_ICA_MODULE_ID = "com.google.android.gms.vision.custom.ica";

    @NonNull
    public static final String DEPRECATED_DYNAMITE_MODULE_ID = "com.google.android.gms.vision.dynamite";

    @NonNull
    public static final String DOCSCAN_CROP_MODULE_ID = "com.google.android.gms.mlkit_docscan_crop";

    @NonNull
    public static final String DOCSCAN_DETECT_MODULE_ID = "com.google.android.gms.mlkit_docscan_detect";

    @NonNull
    public static final String DOCSCAN_ENHANCE_MODULE_ID = "com.google.android.gms.mlkit_docscan_enhance";

    @NonNull
    public static final String DOCSCAN_SHADOW_REMOVAL_MODULE_ID = "com.google.android.gms.mlkit_docscan_shadow";

    @NonNull
    public static final String DOCSCAN_STAIN_REMOVAL_MODULE_ID = "com.google.android.gms.mlkit_docscan_stain";

    @NonNull
    public static final C3127d[] EMPTY_FEATURES = new C3127d[0];

    @NonNull
    public static final String FACE = "face";

    @NonNull
    public static final String FACE_MODULE_ID = "com.google.android.gms.vision.face";

    @NonNull
    public static final C3127d FEATURE_BARCODE;

    @NonNull
    public static final C3127d FEATURE_CUSTOM_ICA;

    @NonNull
    public static final C3127d FEATURE_DOCSCAN_CROP;

    @NonNull
    public static final C3127d FEATURE_DOCSCAN_DETECT;

    @NonNull
    public static final C3127d FEATURE_DOCSCAN_ENHANCE;

    @NonNull
    public static final C3127d FEATURE_DOCSCAN_SHADOW_REMOVAL;

    @NonNull
    public static final C3127d FEATURE_DOCSCAN_STAIN_REMOVAL;

    @NonNull
    public static final C3127d FEATURE_DOCSCAN_UI;

    @NonNull
    public static final C3127d FEATURE_FACE;

    @NonNull
    public static final C3127d FEATURE_ICA;

    @NonNull
    public static final C3127d FEATURE_IMAGE_CAPTION;

    @NonNull
    public static final C3127d FEATURE_IMAGE_QUALITY_AESTHETIC;

    @NonNull
    public static final C3127d FEATURE_IMAGE_QUALITY_TECHNICAL;

    @NonNull
    public static final C3127d FEATURE_LANGID;

    @NonNull
    public static final C3127d FEATURE_MLKIT_BARCODE_UI;

    @NonNull
    public static final C3127d FEATURE_NLCLASSIFIER;

    @NonNull
    public static final C3127d FEATURE_OCR;

    @NonNull
    public static final C3127d FEATURE_OCR_CHINESE;

    @NonNull
    public static final C3127d FEATURE_OCR_COMMON;

    @NonNull
    public static final C3127d FEATURE_OCR_DEVANAGARI;

    @NonNull
    public static final C3127d FEATURE_OCR_JAPANESE;

    @NonNull
    public static final C3127d FEATURE_OCR_KOREAN;

    @NonNull
    public static final C3127d FEATURE_SMART_REPLY;

    @NonNull
    public static final C3127d FEATURE_SUBJECT_SEGMENTATION;

    @NonNull
    public static final C3127d FEATURE_TFLITE_DYNAMITE;

    @NonNull
    public static final String ICA = "ica";

    @NonNull
    public static final String ICA_MODULE_ID = "com.google.android.gms.vision.ica";

    @NonNull
    public static final String IMAGE_CAPTION_MODULE_ID = "com.google.android.gms.mlkit_image_caption";

    @NonNull
    public static final String IMAGE_QUALITY_AESTHETIC_MODULE_ID = "com.google.android.gms.mlkit_quality_aesthetic";

    @NonNull
    public static final String IMAGE_QUALITY_TECHNICAL_MODULE_ID = "com.google.android.gms.mlkit_quality_technical";

    @NonNull
    public static final String LANGID = "langid";

    @NonNull
    public static final String LANGID_MODULE_ID = "com.google.android.gms.mlkit.langid";

    @NonNull
    public static final String MLKIT_BARCODE_UI = "barcode_ui";

    @NonNull
    public static final String NLCLASSIFIER = "nlclassifier";

    @NonNull
    public static final String NLCLASSIFIER_MODULE_ID = "com.google.android.gms.mlkit.nlclassifier";

    @NonNull
    public static final String OCR = "ocr";

    @NonNull
    public static final String OCR_CHINESE_MODULE_ID = "com.google.android.gms.mlkit_ocr_chinese";

    @NonNull
    public static final String OCR_COMMON_MODULE_ID = "com.google.android.gms.mlkit_ocr_common";

    @NonNull
    public static final String OCR_DEVANAGARI_MODULE_ID = "com.google.android.gms.mlkit_ocr_devanagari";

    @NonNull
    public static final String OCR_JAPANESE_MODULE_ID = "com.google.android.gms.mlkit_ocr_japanese";

    @NonNull
    public static final String OCR_KOREAN_MODULE_ID = "com.google.android.gms.mlkit_ocr_korean";

    @NonNull
    public static final String OCR_MODULE_ID = "com.google.android.gms.vision.ocr";

    @NonNull
    public static final String SMART_REPLY = "smart_reply";

    @NonNull
    public static final String SMART_REPLY_MODULE_ID = "com.google.android.gms.mlkit_smartreply";

    @NonNull
    public static final String SUBJECT_SEGMENTATION_MODULE_ID = "com.google.android.gms.mlkit_subject_segmentation";

    @NonNull
    public static final String TFLITE_DYNAMITE = "tflite_dynamite";

    @NonNull
    public static final String TFLITE_DYNAMITE_MODULE_ID = "com.google.android.gms.tflite_dynamite";
    private static final AbstractC2078j zza;
    private static final AbstractC2078j zzb;

    static {
        C3127d c3127d = new C3127d("vision.barcode", 1L);
        FEATURE_BARCODE = c3127d;
        C3127d c3127d2 = new C3127d("vision.custom.ica", 1L);
        FEATURE_CUSTOM_ICA = c3127d2;
        C3127d c3127d3 = new C3127d("vision.face", 1L);
        FEATURE_FACE = c3127d3;
        C3127d c3127d4 = new C3127d("vision.ica", 1L);
        FEATURE_ICA = c3127d4;
        C3127d c3127d5 = new C3127d("vision.ocr", 1L);
        FEATURE_OCR = c3127d5;
        FEATURE_OCR_CHINESE = new C3127d("mlkit.ocr.chinese", 1L);
        FEATURE_OCR_COMMON = new C3127d("mlkit.ocr.common", 1L);
        FEATURE_OCR_DEVANAGARI = new C3127d("mlkit.ocr.devanagari", 1L);
        FEATURE_OCR_JAPANESE = new C3127d("mlkit.ocr.japanese", 1L);
        FEATURE_OCR_KOREAN = new C3127d("mlkit.ocr.korean", 1L);
        C3127d c3127d6 = new C3127d("mlkit.langid", 1L);
        FEATURE_LANGID = c3127d6;
        C3127d c3127d7 = new C3127d("mlkit.nlclassifier", 1L);
        FEATURE_NLCLASSIFIER = c3127d7;
        C3127d c3127d8 = new C3127d(TFLITE_DYNAMITE, 1L);
        FEATURE_TFLITE_DYNAMITE = c3127d8;
        C3127d c3127d9 = new C3127d("mlkit.barcode.ui", 1L);
        FEATURE_MLKIT_BARCODE_UI = c3127d9;
        C3127d c3127d10 = new C3127d("mlkit.smartreply", 1L);
        FEATURE_SMART_REPLY = c3127d10;
        FEATURE_IMAGE_CAPTION = new C3127d("mlkit.image.caption", 1L);
        FEATURE_DOCSCAN_DETECT = new C3127d("mlkit.docscan.detect", 1L);
        FEATURE_DOCSCAN_CROP = new C3127d("mlkit.docscan.crop", 1L);
        FEATURE_DOCSCAN_ENHANCE = new C3127d("mlkit.docscan.enhance", 1L);
        FEATURE_DOCSCAN_UI = new C3127d("mlkit.docscan.ui", 1L);
        FEATURE_DOCSCAN_STAIN_REMOVAL = new C3127d("mlkit.docscan.stain", 1L);
        FEATURE_DOCSCAN_SHADOW_REMOVAL = new C3127d("mlkit.docscan.shadow", 1L);
        FEATURE_IMAGE_QUALITY_AESTHETIC = new C3127d("mlkit.quality.aesthetic", 1L);
        FEATURE_IMAGE_QUALITY_TECHNICAL = new C3127d("mlkit.quality.technical", 1L);
        FEATURE_SUBJECT_SEGMENTATION = new C3127d("mlkit.segmentation.subject", 1L);
        C2069i c2069i = new C2069i();
        c2069i.a(BARCODE, c3127d);
        c2069i.a(CUSTOM_ICA, c3127d2);
        c2069i.a(FACE, c3127d3);
        c2069i.a(ICA, c3127d4);
        c2069i.a(OCR, c3127d5);
        c2069i.a(LANGID, c3127d6);
        c2069i.a(NLCLASSIFIER, c3127d7);
        c2069i.a(TFLITE_DYNAMITE, c3127d8);
        c2069i.a(MLKIT_BARCODE_UI, c3127d9);
        c2069i.a(SMART_REPLY, c3127d10);
        C2059h c2059h = c2069i.f18828c;
        if (c2059h != null) {
            throw c2059h.a();
        }
        r rVarD = r.d(c2069i.f18827b, c2069i.f18826a, c2069i);
        C2059h c2059h2 = c2069i.f18828c;
        if (c2059h2 != null) {
            throw c2059h2.a();
        }
        zza = rVarD;
        C2069i c2069i2 = new C2069i();
        c2069i2.a(BARCODE_MODULE_ID, c3127d);
        c2069i2.a(CUSTOM_ICA_MODULE_ID, c3127d2);
        c2069i2.a(FACE_MODULE_ID, c3127d3);
        c2069i2.a(ICA_MODULE_ID, c3127d4);
        c2069i2.a(OCR_MODULE_ID, c3127d5);
        c2069i2.a(LANGID_MODULE_ID, c3127d6);
        c2069i2.a(NLCLASSIFIER_MODULE_ID, c3127d7);
        c2069i2.a(TFLITE_DYNAMITE_MODULE_ID, c3127d8);
        c2069i2.a(SMART_REPLY_MODULE_ID, c3127d10);
        C2059h c2059h3 = c2069i2.f18828c;
        if (c2059h3 != null) {
            throw c2059h3.a();
        }
        r rVarD2 = r.d(c2069i2.f18827b, c2069i2.f18826a, c2069i2);
        C2059h c2059h4 = c2069i2.f18828c;
        if (c2059h4 != null) {
            throw c2059h4.a();
        }
        zzb = rVarD2;
    }

    private OptionalModuleUtils() {
    }

    @Deprecated
    public static boolean areAllRequiredModulesAvailable(@NonNull Context context, @NonNull List<String> list) {
        C3129f.f33903b.getClass();
        if (C3129f.a(context) >= 221500000) {
            return areAllRequiredModulesAvailable(context, zza(zzb, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.c(context, DynamiteModule.f17138b, it.next());
            }
            return true;
        } catch (DynamiteModule.a unused) {
            return false;
        }
    }

    public static boolean areAllRequiredModulesAvailable(@NonNull Context context, @NonNull final C3127d[] c3127dArr) {
        try {
            K kI = new u(context).i(new j() { // from class: com.google.mlkit.common.sdkinternal.zzq
                @Override // p243p5.j
                public final C3127d[] getOptionalFeatures() {
                    C3127d[] c3127dArr2 = OptionalModuleUtils.EMPTY_FEATURES;
                    return c3127dArr;
                }
            });
            InterfaceC1241f interfaceC1241f = new InterfaceC1241f() { // from class: com.google.mlkit.common.sdkinternal.zzr
                @Override // W5.InterfaceC1241f
                public final void onFailure(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            };
            kI.getClass();
            kI.d(C1247l.f8921a, interfaceC1241f);
            return ((b) m.a(kI)).f36518a;
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e10);
            return false;
        }
    }

    @Deprecated
    public static void requestDownload(@NonNull Context context, @NonNull String str) {
        C2029e c2029e = AbstractC2049g.f18809b;
        Object[] objArr = {str};
        C2096l.a(1, objArr);
        requestDownload(context, new C2105m(objArr, 1));
    }

    @Deprecated
    public static void requestDownload(@NonNull Context context, @NonNull List<String> list) {
        C3129f.f33903b.getClass();
        if (C3129f.a(context) >= 221500000) {
            requestDownload(context, zza(zza, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void requestDownload(@NonNull Context context, @NonNull final C3127d[] c3127dArr) {
        C3201k c3201k;
        Task taskL;
        d.a aVar = new d.a();
        j jVar = new j() { // from class: com.google.mlkit.common.sdkinternal.zzo
            @Override // p243p5.j
            public final C3127d[] getOptionalFeatures() {
                C3127d[] c3127dArr2 = OptionalModuleUtils.EMPTY_FEATURES;
                return c3127dArr;
            }
        };
        ArrayList arrayList = aVar.f36524a;
        arrayList.add(jVar);
        d dVar = new d(arrayList, null, null, true, null);
        final u uVar = new u(context);
        Parcelable.Creator<a> creator = a.CREATOR;
        final a aVarT = a.t(dVar.f36521a, true);
        if (aVarT.f36631a.isEmpty()) {
            taskL = m.e(new e(0));
        } else {
            final p323u5.a aVar2 = dVar.f36522b;
            if (aVar2 == null) {
                AbstractC3218t.a aVarA = AbstractC3218t.a();
                aVarA.f35177c = new C3127d[]{i.f2003a};
                aVarA.f35176b = true;
                aVarA.f35178d = 27304;
                aVarA.f35175a = new InterfaceC3213q() { // from class: v5.p
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p259q5.InterfaceC3213q
                    public final void b(p5.a.b bVar, C1246k c1246k) {
                        m mVar = new m(uVar, c1246k);
                        i iVar = (i) ((v) bVar).y();
                        Parcel parcelL = iVar.l();
                        c.c(parcelL, mVar);
                        c.b(parcelL, aVarT);
                        c.c(parcelL, null);
                        iVar.M3(2, parcelL);
                    }
                };
                taskL = uVar.h(0, aVarA.a());
            } else {
                Executor executor = dVar.f36523c;
                if (executor == null) {
                    c3201k = C3203l.a(uVar.f34427g, aVar2, p323u5.a.class.getSimpleName());
                } else {
                    c3201k = new C3201k(executor, aVar2, p323u5.a.class.getSimpleName());
                }
                final p339v5.d dVar2 = new p339v5.d(c3201k);
                final AtomicReference atomicReference = new AtomicReference();
                InterfaceC3213q interfaceC3213q = new InterfaceC3213q() { // from class: v5.q
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p259q5.InterfaceC3213q
                    public final void b(p5.a.b bVar, C1246k c1246k) {
                        n nVar = new n(uVar, atomicReference, c1246k, aVar2);
                        i iVar = (i) ((v) bVar).y();
                        Parcel parcelL = iVar.l();
                        c.c(parcelL, nVar);
                        c.b(parcelL, aVarT);
                        c.c(parcelL, dVar2);
                        iVar.M3(2, parcelL);
                    }
                };
                InterfaceC3213q interfaceC3213q2 = new InterfaceC3213q() { // from class: v5.r
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p259q5.InterfaceC3213q
                    public final void b(p5.a.b bVar, C1246k c1246k) {
                        o oVar = new o(uVar, c1246k);
                        i iVar = (i) ((v) bVar).y();
                        Parcel parcelL = iVar.l();
                        c.c(parcelL, oVar);
                        c.c(parcelL, dVar2);
                        iVar.M3(6, parcelL);
                    }
                };
                C3211p.a aVar3 = new C3211p.a(null);
                aVar3.f35158d = c3201k;
                aVar3.f35159e = new C3127d[]{i.f2003a};
                aVar3.f35160f = true;
                aVar3.f35155a = interfaceC3213q;
                aVar3.f35156b = interfaceC3213q2;
                aVar3.f35161g = 27305;
                taskL = uVar.f(aVar3.a()).l(new InterfaceC1245j() { // from class: v5.s
                    @Override // W5.InterfaceC1245j
                    public final /* synthetic */ Task then(Object obj) {
                        p243p5.a aVar4 = u.f36656k;
                        AtomicReference atomicReference2 = atomicReference;
                        return atomicReference2.get() != null ? m.e((e) atomicReference2.get()) : m.d(new p243p5.b(Status.f17119f));
                    }
                });
            }
        }
        taskL.c(new InterfaceC1241f() { // from class: com.google.mlkit.common.sdkinternal.zzp
            @Override // W5.InterfaceC1241f
            public final void onFailure(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    private static C3127d[] zza(Map map, List list) {
        C3127d[] c3127dArr = new C3127d[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            C3127d c3127d = (C3127d) map.get(list.get(i10));
            C3247p.h(c3127d);
            c3127dArr[i10] = c3127d;
        }
        return c3127dArr;
    }
}
