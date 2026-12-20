package com.huawei.hms.framework.common.hianalytics;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class LinkedHashMapPack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<String, String> f22910a = new LinkedHashMap<>();

    public LinkedHashMap<String, String> getAll() {
        return this.f22910a;
    }

    public LinkedHashMapPack put(String str, long j10) {
        if (str != null) {
            this.f22910a.put(str, "" + j10);
        }
        return this;
    }

    public LinkedHashMapPack put(String str, String str2) {
        if (str != null && str2 != null) {
            this.f22910a.put(str, str2);
        }
        return this;
    }

    public LinkedHashMapPack put(String str, boolean z10) {
        if (str != null) {
            LinkedHashMap<String, String> linkedHashMap = this.f22910a;
            if (z10) {
                linkedHashMap.put(str, "1");
            } else {
                linkedHashMap.put(str, "0");
            }
        }
        return this;
    }

    public LinkedHashMapPack putIfNotDefault(String str, long j10, long j11) {
        return j10 == j11 ? this : put(str, j10);
    }
}
