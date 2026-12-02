package u4;

import O2.B;
import O2.C0352t8;
import O2.C8;
import O2.D;
import O2.EnumC0251j6;
import O2.EnumC0261k6;
import O2.EnumC0342s8;
import O2.EnumC0350t6;
import O2.EnumC0360u6;
import O2.K;
import android.content.Context;
import android.util.SparseArray;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import q4.C1623b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1814a {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f13585a;

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f13586b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference f13587c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f13588d;

    static {
        SparseArray sparseArray = new SparseArray();
        f13585a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        f13586b = sparseArray2;
        f13587c = new AtomicReference();
        sparseArray.put(-1, EnumC0350t6.FORMAT_UNKNOWN);
        sparseArray.put(1, EnumC0350t6.FORMAT_CODE_128);
        sparseArray.put(2, EnumC0350t6.FORMAT_CODE_39);
        sparseArray.put(4, EnumC0350t6.FORMAT_CODE_93);
        sparseArray.put(8, EnumC0350t6.FORMAT_CODABAR);
        sparseArray.put(16, EnumC0350t6.FORMAT_DATA_MATRIX);
        sparseArray.put(32, EnumC0350t6.FORMAT_EAN_13);
        sparseArray.put(64, EnumC0350t6.FORMAT_EAN_8);
        sparseArray.put(RecognitionOptions.ITF, EnumC0350t6.FORMAT_ITF);
        sparseArray.put(RecognitionOptions.QR_CODE, EnumC0350t6.FORMAT_QR_CODE);
        sparseArray.put(RecognitionOptions.UPC_A, EnumC0350t6.FORMAT_UPC_A);
        sparseArray.put(RecognitionOptions.UPC_E, EnumC0350t6.FORMAT_UPC_E);
        sparseArray.put(RecognitionOptions.PDF417, EnumC0350t6.FORMAT_PDF417);
        sparseArray.put(RecognitionOptions.AZTEC, EnumC0350t6.FORMAT_AZTEC);
        sparseArray2.put(0, EnumC0360u6.TYPE_UNKNOWN);
        sparseArray2.put(1, EnumC0360u6.TYPE_CONTACT_INFO);
        sparseArray2.put(2, EnumC0360u6.TYPE_EMAIL);
        sparseArray2.put(3, EnumC0360u6.TYPE_ISBN);
        sparseArray2.put(4, EnumC0360u6.TYPE_PHONE);
        sparseArray2.put(5, EnumC0360u6.TYPE_PRODUCT);
        sparseArray2.put(6, EnumC0360u6.TYPE_SMS);
        sparseArray2.put(7, EnumC0360u6.TYPE_TEXT);
        sparseArray2.put(8, EnumC0360u6.TYPE_URL);
        sparseArray2.put(9, EnumC0360u6.TYPE_WIFI);
        sparseArray2.put(10, EnumC0360u6.TYPE_GEO);
        sparseArray2.put(11, EnumC0360u6.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, EnumC0360u6.TYPE_DRIVER_LICENSE);
        HashMap hashMap = new HashMap();
        f13588d = hashMap;
        hashMap.put(1, EnumC0342s8.CODE_128);
        hashMap.put(2, EnumC0342s8.CODE_39);
        hashMap.put(4, EnumC0342s8.CODE_93);
        hashMap.put(8, EnumC0342s8.CODABAR);
        hashMap.put(16, EnumC0342s8.DATA_MATRIX);
        hashMap.put(32, EnumC0342s8.EAN_13);
        hashMap.put(64, EnumC0342s8.EAN_8);
        hashMap.put(Integer.valueOf(RecognitionOptions.ITF), EnumC0342s8.ITF);
        hashMap.put(Integer.valueOf(RecognitionOptions.QR_CODE), EnumC0342s8.QR_CODE);
        hashMap.put(Integer.valueOf(RecognitionOptions.UPC_A), EnumC0342s8.UPC_A);
        hashMap.put(Integer.valueOf(RecognitionOptions.UPC_E), EnumC0342s8.UPC_E);
        hashMap.put(Integer.valueOf(RecognitionOptions.PDF417), EnumC0342s8.PDF417);
        hashMap.put(Integer.valueOf(RecognitionOptions.AZTEC), EnumC0342s8.AZTEC);
    }

    public static C0352t8 a(C1623b c1623b) {
        int i6 = c1623b.f12478a;
        D d6 = new D();
        HashMap hashMap = f13588d;
        if (i6 == 0) {
            Collection values = hashMap.values();
            if (values != null) {
                d6.b(values.size() + d6.f2344b);
                if (values instanceof B) {
                    d6.f2344b = ((B) values).d(d6.f2344b, d6.f2343a);
                }
            }
            Iterator it = values.iterator();
            while (it.hasNext()) {
                d6.a(it.next());
            }
        } else {
            for (Map.Entry entry : hashMap.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & i6) != 0) {
                    d6.a((EnumC0342s8) entry.getValue());
                }
            }
        }
        A2.f fVar = new A2.f(13, false);
        fVar.f35L = d6.c();
        return new C0352t8(fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [O2.B8, java.lang.Object, O2.w6] */
    public static void b(C8 c8, EnumC0251j6 enumC0251j6) {
        ?? obj = new Object();
        obj.f3124a = enumC0251j6;
        c8.b(obj, EnumC0261k6.ON_DEVICE_BARCODE_LOAD);
    }

    public static boolean c() {
        boolean z3;
        AtomicReference atomicReference = f13587c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        Context b6 = o4.f.c().b();
        K k6 = h.f13612h;
        if (G2.f.a(b6, ModuleDescriptor.MODULE_ID) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        atomicReference.set(Boolean.valueOf(z3));
        return z3;
    }
}
