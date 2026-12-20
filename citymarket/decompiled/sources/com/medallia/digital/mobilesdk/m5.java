package com.medallia.digital.mobilesdk;

import java.util.Comparator;

/* loaded from: classes3.dex */
class m5 implements Comparator<String> {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f23922a;

    public m5(boolean z10) {
        this.f23922a = z10;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(String str, String str2) {
        double parseDouble = Double.parseDouble(str);
        double parseDouble2 = Double.parseDouble(str2);
        return this.f23922a ? Double.compare(parseDouble, parseDouble2) : Double.compare(parseDouble2, parseDouble);
    }
}
