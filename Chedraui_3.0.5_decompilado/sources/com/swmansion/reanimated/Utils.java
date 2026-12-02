package com.swmansion.reanimated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class Utils {
    public static Map<String, Integer> processMapping(ReadableMap style) {
        ReadableMapKeySetIterator keySetIterator = style.keySetIterator();
        HashMap hashMap = new HashMap();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            hashMap.put(nextKey, Integer.valueOf(style.getInt(nextKey)));
        }
        return hashMap;
    }

    public static int[] processIntArray(ReadableArray ary) {
        int size = ary.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = ary.getInt(i);
        }
        return iArr;
    }
}
