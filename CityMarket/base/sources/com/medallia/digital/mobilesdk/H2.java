package com.medallia.digital.mobilesdk;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
class H2 implements Comparator<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23807a;

    public H2(boolean z10) {
        this.f23807a = z10;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(String str, String str2) {
        double d10 = Double.parseDouble(str);
        double d11 = Double.parseDouble(str2);
        return this.f23807a ? Double.compare(d10, d11) : Double.compare(d11, d10);
    }
}
