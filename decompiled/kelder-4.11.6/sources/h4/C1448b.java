package h4;

import Q3.g;
import X2.J2;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions;
import com.google.mlkit.vision.text.devanagari.DevanagariTextRecognizerOptions;
import com.google.mlkit.vision.text.japanese.JapaneseTextRecognizerOptions;
import com.google.mlkit.vision.text.korean.KoreanTextRecognizerOptions;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: h4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1448b implements MethodChannel.MethodCallHandler {

    /* renamed from: S, reason: collision with root package name */
    public final Context f9908S;

    /* renamed from: T, reason: collision with root package name */
    public final HashMap f9909T = new HashMap();

    public C1448b(Context context) {
        this.f9908S = context;
    }

    public static void a(HashMap hashMap, String str, Rect rect, Point[] pointArr, String str2, Float f6, Float f7) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        ArrayList arrayList2 = new ArrayList();
        for (Point point : pointArr) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("x", Integer.valueOf(point.x));
            hashMap2.put("y", Integer.valueOf(point.y));
            arrayList2.add(hashMap2);
        }
        hashMap.put("points", arrayList2);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(ViewHierarchyConstants.DIMENSION_LEFT_KEY, Integer.valueOf(rect.left));
        hashMap3.put("right", Integer.valueOf(rect.right));
        hashMap3.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, Integer.valueOf(rect.top));
        hashMap3.put("bottom", Integer.valueOf(rect.bottom));
        hashMap.put("rect", hashMap3);
        hashMap.put("recognizedLanguages", arrayList);
        hashMap.put(ViewHierarchyConstants.TEXT_KEY, str);
        hashMap.put("confidence", f6);
        hashMap.put("angle", f7);
    }

    public static g b(MethodCall methodCall) {
        Integer num = (Integer) methodCall.argument("script");
        if (num == null) {
            return null;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return J2.a(R3.a.f2999c);
        }
        if (intValue == 1) {
            return J2.a(new ChineseTextRecognizerOptions.Builder().build());
        }
        if (intValue == 2) {
            return J2.a(new DevanagariTextRecognizerOptions.Builder().build());
        }
        if (intValue == 3) {
            return J2.a(new JapaneseTextRecognizerOptions.Builder().build());
        }
        if (intValue != 4) {
            return null;
        }
        return J2.a(new KoreanTextRecognizerOptions.Builder().build());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c A[Catch: Exception -> 0x0145, TryCatch #6 {Exception -> 0x0145, blocks: (B:69:0x0135, B:71:0x013c, B:73:0x0147), top: B:68:0x0135, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0147 A[Catch: Exception -> 0x0145, TRY_LEAVE, TryCatch #6 {Exception -> 0x0145, blocks: (B:69:0x0135, B:71:0x013c, B:73:0x0147), top: B:68:0x0135, outer: #7 }] */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r25, io.flutter.plugin.common.MethodChannel.Result r26) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.C1448b.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
