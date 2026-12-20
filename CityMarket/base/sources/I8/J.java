package I8;

import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class J {

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public static Object a(Class cls, Class[] clsArr, Object[] objArr) throws a {
        String str;
        if (clsArr.length != objArr.length) {
            throw new a("paramsType len:" + clsArr.length + " should equal params.len:" + objArr.length);
        }
        try {
            try {
                return cls.getMethod("get", clsArr).invoke(null, objArr);
            } catch (IllegalAccessException unused) {
                str = "invokeStaticFun(): method invoke Exception!";
                W.f("hmsSdk", str);
                return null;
            } catch (IllegalArgumentException unused2) {
                str = "invokeStaticFun(): Illegal Argument!";
                W.f("hmsSdk", str);
                return null;
            } catch (InvocationTargetException unused3) {
                str = "invokeStaticFun(): Invocation Target Exception!";
                W.f("hmsSdk", str);
                return null;
            }
        } catch (NoSuchMethodException unused4) {
            W.f("hmsSdk", "invokeStaticFun(): cls.getMethod(),No Such Method !");
        }
    }

    public static String b() {
        if (TextUtils.isEmpty("ro.build.version.emui")) {
            return "";
        }
        String strC = c("android.os.SystemProperties", "ro.build.version.emui");
        return TextUtils.isEmpty(strC) ? c("com.huawei.android.os.SystemPropertiesEx", "ro.build.version.emui") : strC;
    }

    public static String c(String str, String str2) {
        String str3;
        Object objA;
        try {
            objA = a(Class.forName(str), new Class[]{String.class, String.class}, new Object[]{str2, ""});
        } catch (a unused) {
            str3 = "invokeStaticFun(): Static function call Exception ";
            W.f("hmsSdk", str3);
            objA = null;
        } catch (ClassNotFoundException unused2) {
            str3 = "invokeStaticFun() Not found class!";
            W.f("hmsSdk", str3);
            objA = null;
        }
        return objA != null ? (String) objA : "";
    }
}
