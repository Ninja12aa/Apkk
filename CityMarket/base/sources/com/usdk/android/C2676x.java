package com.usdk.android;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.usdk.android.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2676x {
    public static ArrayList a(HashSet hashSet, ClassLoader classLoader) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class<?> clsLoadClass = classLoader.loadClass((String) it.next());
            if (!clsLoadClass.getName().contains(".R$")) {
                for (Field field : clsLoadClass.getDeclaredFields()) {
                    if (!field.getName().contains("this$")) {
                        arrayList.add(clsLoadClass.getName() + "." + field.getName());
                    }
                }
            }
        }
        return arrayList;
    }

    public static ArrayList b(HashSet hashSet, ClassLoader classLoader) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class<?> clsLoadClass = classLoader.loadClass((String) it.next());
            for (Method method : clsLoadClass.getDeclaredMethods()) {
                if (!method.getName().startsWith("access$")) {
                    arrayList.add(clsLoadClass.getName() + "." + method.getName());
                }
            }
        }
        return arrayList;
    }

    public static void c(HashSet hashSet, ClassLoader classLoader) {
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                classLoader.loadClass(str);
            } catch (ClassNotFoundException unused) {
                Log.d("Q", "Removed from tampering detection: " + str);
                hashSet2.add(str);
            }
        }
        hashSet.removeAll(hashSet2);
    }
}
