package com.usdk.android;

import android.content.Context;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 {

    public static class a extends RuntimeException {
        public a(Exception exc) {
            super(exc);
        }
    }

    public static ArrayList a(Object obj, String str) throws IllegalAccessException, NoSuchFieldException {
        ArrayList arrayList = new ArrayList();
        Field declaredField = obj.getClass().getDeclaredField("dexFile");
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(obj);
        if (obj2 != null) {
            for (String str2 : Collections.list(((DexFile) obj2).entries())) {
                if (str2.toLowerCase().startsWith(str.toLowerCase())) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    public static HashSet b(Context context, String str) {
        HashSet hashSet = new HashSet();
        ClassLoader classLoader = context.getClassLoader();
        try {
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            Field declaredField2 = obj.getClass().getDeclaredField("dexElements");
            declaredField2.setAccessible(true);
            for (Object obj2 : (Object[]) declaredField2.get(obj)) {
                hashSet.addAll(a(obj2, str));
            }
            return hashSet;
        } catch (Exception e10) {
            throw new a(e10);
        }
    }
}
