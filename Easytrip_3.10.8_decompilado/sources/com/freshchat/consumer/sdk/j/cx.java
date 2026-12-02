package com.freshchat.consumer.sdk.j;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class cx {
    private static final Set<String> jT;

    static {
        HashSet hashSet = new HashSet();
        jT = hashSet;
        hashSet.add("Monday");
        hashSet.add("Tuesday");
        hashSet.add("Wednesday");
        hashSet.add("Thursday");
        hashSet.add("Friday");
        hashSet.add("Saturday");
        hashSet.add("Sunday");
    }

    public static Set<String> gA() {
        return jT;
    }
}
