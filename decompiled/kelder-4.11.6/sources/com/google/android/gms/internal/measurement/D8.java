package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class D8 implements q8 {

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f6793c = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f6794a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6795b = false;

    public D8(StringBuilder sb) {
        this.f6794a = sb;
    }

    public static int b(int i5, String str) {
        while (i5 < str.length()) {
            char charAt = str.charAt(i5);
            if (charAt < ' ' || charAt == '\"' || charAt == '\\') {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    public final void a(Object obj, String str) {
        boolean z2 = this.f6795b;
        StringBuilder sb = this.f6794a;
        if (z2) {
            sb.append(' ');
        } else {
            if (sb.length() > 0) {
                sb.append((sb.length() > 1000 || sb.indexOf("\n") != -1) ? '\n' : ' ');
            }
            sb.append("[CONTEXT ");
            this.f6795b = true;
        }
        sb.append(str);
        sb.append('=');
        if (obj == null) {
            sb.append(true);
            return;
        }
        if (f6793c.contains(obj.getClass())) {
            sb.append(obj);
            return;
        }
        sb.append('\"');
        String obj2 = obj.toString();
        int i5 = 0;
        while (true) {
            int b2 = b(i5, obj2);
            if (b2 == -1) {
                sb.append((CharSequence) obj2, i5, obj2.length());
                sb.append('\"');
                return;
            }
            sb.append((CharSequence) obj2, i5, b2);
            i5 = b2 + 1;
            char charAt = obj2.charAt(b2);
            if (charAt == '\t') {
                charAt = 't';
            } else if (charAt == '\n') {
                charAt = 'n';
            } else if (charAt == '\r') {
                charAt = 'r';
            } else if (charAt != '\"' && charAt != '\\') {
                sb.append((char) 65533);
            }
            sb.append("\\");
            sb.append(charAt);
        }
    }
}
