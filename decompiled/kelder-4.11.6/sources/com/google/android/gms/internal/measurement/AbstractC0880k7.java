package com.google.android.gms.internal.measurement;

import java.util.regex.Pattern;
import n3.C1653d;

/* renamed from: com.google.android.gms.internal.measurement.k7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0880k7 {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f7421a = Pattern.compile("(\\w+).*");

    public static String a(n3.w wVar) {
        if (wVar.isEmpty()) {
            return null;
        }
        H0.o oVar = new H0.o("+", 2);
        C1653d listIterator = wVar.listIterator(0);
        StringBuilder sb = new StringBuilder();
        oVar.a(sb, listIterator);
        return "transform=".concat(String.valueOf(sb.toString()));
    }
}
