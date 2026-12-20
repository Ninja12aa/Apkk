package com.usdk.android;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2663j f26037c = new C2663j(C.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f26039b;

    public C(Context context, List<String> list) {
        boolean zContains = list.contains("C011");
        C2663j c2663j = f26037c;
        if (zContains && list.contains("C012")) {
            c2663j.a("Skipped gathering location attributes");
        } else {
            try {
                C2662i.a().b(context);
            } catch (Exception e10) {
                c2663j.b("Can't update location", e10);
            }
        }
        c2663j.a("Entered initializeAttributes...");
        HashMap map = new HashMap();
        c2663j.a("Found class: ".concat(C2656c.class.getSimpleName()));
        Method[] declaredMethods = C2656c.class.getDeclaredMethods();
        c2663j.a("Methods: " + declaredMethods.length);
        for (Method method : declaredMethods) {
            c2663j.a("getting annotation for method: " + method.getName());
            AttrGatheringMethod attrGatheringMethod = (AttrGatheringMethod) method.getAnnotation(AttrGatheringMethod.class);
            c2663j.a("ann=" + attrGatheringMethod);
            if (attrGatheringMethod != null) {
                c2663j.a("putting an attr: " + attrGatheringMethod.threeDsIndex());
                map.put(attrGatheringMethod.threeDsIndex(), new Attribute(attrGatheringMethod.threeDsIndex(), attrGatheringMethod, method));
                c2663j.a("done putting");
            }
        }
        c2663j.a("exiting initializeAttributes, got attributes:" + map.size());
        this.f26038a = map;
        for (String str : list) {
            if (!this.f26038a.containsKey(str)) {
                c2663j.a("Passed attribute for excluding but such attribute does not exists: " + str);
            }
        }
        this.f26039b = list;
    }

    public static boolean b(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof List) {
            return ((List) obj).isEmpty();
        }
        int i10 = A.f26016a;
        return TextUtils.isEmpty((String) obj) || "null".equals(obj);
    }

    public final ArrayList a(Context context) throws Throwable {
        Attribute.Value value;
        Attribute.Value value2;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f26038a.entrySet().iterator();
        while (it.hasNext()) {
            Attribute attribute = (Attribute) ((Map.Entry) it.next()).getValue();
            AttrGatheringMethod attrGatheringMethod = attribute.f26018b;
            boolean zContains = this.f26039b.contains(attribute.f26017a);
            C2663j c2663j = f26037c;
            if (zContains) {
                c2663j.a("Attribute is excluded for gathering by merchant: " + attrGatheringMethod.attrName());
                value2 = new Attribute.Value(Attribute.Value.NoValueReason.MARKET_OR_REGIONAL_RESTRICTION);
            } else if (attrGatheringMethod.permission().equals(AttrGatheringMethod.NO_PERMISSION) || context.checkCallingOrSelfPermission(attrGatheringMethod.permission()) == 0) {
                int iMinOSVersion = attrGatheringMethod.minOSVersion();
                int i10 = Build.VERSION.SDK_INT;
                if (iMinOSVersion > i10) {
                    c2663j.a("SDK version lower than minimum SDK version for attr " + attrGatheringMethod.attrName());
                    value2 = new Attribute.Value(Attribute.Value.NoValueReason.NOT_SUPPORTED_BY_PLATFORM_VERSION);
                } else if (attrGatheringMethod.maxOSVersion() == -1 || i10 <= attrGatheringMethod.maxOSVersion()) {
                    Method method = attribute.f26019c;
                    boolean z10 = false;
                    try {
                        try {
                            method.setAccessible(true);
                            Object objInvoke = method.invoke(null, context);
                            if (!(objInvoke instanceof String) && !(objInvoke instanceof List)) {
                                if (objInvoke instanceof Boolean) {
                                    objInvoke = ((Boolean) objInvoke).booleanValue() ? "true" : "false";
                                } else {
                                    objInvoke = String.valueOf(objInvoke);
                                }
                            }
                            Object obj = objInvoke;
                            if (b(obj)) {
                                Attribute.Value value3 = new Attribute.Value(Attribute.Value.NoValueReason.VALUE_IS_NULL_OR_BLANK);
                                if (obj == null) {
                                    throw new RuntimeException("Result can't be null, attr: " + attrGatheringMethod.attrName());
                                }
                                value2 = value3;
                            } else {
                                if (obj == null) {
                                    throw new RuntimeException("Result can't be null, attr: " + attrGatheringMethod.attrName());
                                }
                                value2 = new Attribute.Value(obj);
                            }
                        } catch (IllegalAccessException e10) {
                            c2663j.b("Can't get access to method for attr " + attrGatheringMethod.attrName(), e10);
                            value = new Attribute.Value(Attribute.Value.NoValueReason.VALUE_IS_NULL_OR_BLANK);
                            value2 = value;
                        }
                    } catch (InvocationTargetException e11) {
                        try {
                            Throwable cause = e11.getCause();
                            if ((cause instanceof IllegalArgumentException) || (cause instanceof SQLiteException)) {
                                c2663j.b("In DefaultAttributeManager.getValue for attr " + attrGatheringMethod.attrName(), cause);
                                value = new Attribute.Value(Attribute.Value.NoValueReason.VALUE_IS_NULL_OR_BLANK);
                            } else if (cause instanceof SecurityException) {
                                c2663j.b("In DefaultAttributeManager.getValue for attr " + attrGatheringMethod.attrName(), cause);
                                value = new Attribute.Value(Attribute.Value.NoValueReason.PERMISSION_NOT_GRANTED);
                            } else {
                                c2663j.b("Can't invoke method for attr " + attrGatheringMethod.attrName(), e11);
                                value = new Attribute.Value(Attribute.Value.NoValueReason.VALUE_IS_NULL_OR_BLANK);
                            }
                            value2 = value;
                            attribute.f26020d = value2;
                            arrayList.add(attribute);
                        } catch (Throwable th) {
                            th = th;
                            if (z10 || 0 != 0) {
                                throw th;
                            }
                            throw new RuntimeException("Result can't be null, attr: " + attrGatheringMethod.attrName());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z10 = true;
                        if (z10) {
                        }
                        throw th;
                    }
                } else {
                    c2663j.a("SDK version higher than maximum SDK version for attr " + attrGatheringMethod.attrName());
                    value2 = new Attribute.Value(Attribute.Value.NoValueReason.NOT_SUPPORTED_BY_PLATFORM_VERSION);
                }
            } else {
                c2663j.a("Don't have necessary permission for attr: " + attrGatheringMethod.attrName());
                value2 = new Attribute.Value(Attribute.Value.NoValueReason.PERMISSION_NOT_GRANTED);
            }
            attribute.f26020d = value2;
            arrayList.add(attribute);
        }
        return arrayList;
    }
}
