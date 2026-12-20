package I8;

import android.text.TextUtils;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: I8.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0644l {
    public static boolean a(int i10, String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = "checkString() Parameter is empty : ";
        } else {
            if (str2.length() <= i10) {
                return true;
            }
            str3 = "checkString() Failure of parameter length check! Parameter:";
        }
        W.f("hmsSdk", str3.concat(str));
        return false;
    }

    public static boolean b(LinkedHashMap linkedHashMap) {
        String str;
        if (linkedHashMap.size() == 0) {
            str = "onEvent() mapValue has not data.so,The data will be empty";
        } else if (linkedHashMap.size() == 1 && (linkedHashMap.get("constants") != null || linkedHashMap.get("_constants") != null)) {
            str = "checkMap() the key can't be constants or _constants";
        } else {
            if (linkedHashMap.size() <= 2048 && linkedHashMap.toString().length() <= 204800) {
                return true;
            }
            str = "checkMap Map data is too big! size: " + linkedHashMap.size() + " length: " + linkedHashMap.toString().length();
        }
        W.f("hmsSdk", str);
        return false;
    }
}
