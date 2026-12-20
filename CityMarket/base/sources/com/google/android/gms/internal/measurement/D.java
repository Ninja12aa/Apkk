package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.HashSet;
import okio.Utf8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC1769n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f17334c = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f17335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17336b = false;

    public D(String str, String str2, StringBuilder sb2) {
        this.f17335a = sb2;
    }

    public static int b(int i10, String str) {
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < ' ' || cCharAt == '\"' || cCharAt == '\\') {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1769n
    public final void a(Object obj, String str) {
        boolean z10 = this.f17336b;
        StringBuilder sb2 = this.f17335a;
        if (z10) {
            sb2.append(' ');
        } else {
            if (sb2.length() > 0) {
                sb2.append((sb2.length() > 1000 || sb2.indexOf("\n") != -1) ? '\n' : ' ');
            }
            sb2.append("[CONTEXT ");
            this.f17336b = true;
        }
        sb2.append(str);
        sb2.append('=');
        if (obj == null) {
            sb2.append(true);
            return;
        }
        if (f17334c.contains(obj.getClass())) {
            sb2.append(obj);
            return;
        }
        sb2.append('\"');
        String string = obj.toString();
        int i10 = 0;
        while (true) {
            int iB = b(i10, string);
            if (iB == -1) {
                sb2.append((CharSequence) string, i10, string.length());
                sb2.append('\"');
                return;
            }
            sb2.append((CharSequence) string, i10, iB);
            i10 = iB + 1;
            char cCharAt = string.charAt(iB);
            if (cCharAt == '\t') {
                cCharAt = 't';
            } else if (cCharAt == '\n') {
                cCharAt = 'n';
            } else if (cCharAt == '\r') {
                cCharAt = 'r';
            } else if (cCharAt != '\"' && cCharAt != '\\') {
                sb2.append(Utf8.REPLACEMENT_CHARACTER);
            }
            sb2.append('\\');
            sb2.append(cCharAt);
        }
    }
}
