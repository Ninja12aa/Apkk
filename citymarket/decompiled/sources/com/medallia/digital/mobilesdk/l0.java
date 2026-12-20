package com.medallia.digital.mobilesdk;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class l0 {

    /* renamed from: a, reason: collision with root package name */
    private String f23807a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, String> f23808b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap<String, String> f23809c;

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f23810d;

    /* renamed from: e, reason: collision with root package name */
    private String f23811e;

    l0() {
        this.f23811e = null;
    }

    protected JSONObject a() {
        return this.f23810d;
    }

    protected HashMap<String, String> b() {
        return this.f23808b;
    }

    protected HashMap<String, String> c() {
        return this.f23809c;
    }

    public String d() {
        return this.f23811e;
    }

    protected String e() {
        return this.f23807a;
    }

    l0(String str) {
        this.f23811e = null;
        this.f23807a = str;
    }

    l0(String str, HashMap<String, String> hashMap) {
        this.f23811e = null;
        this.f23807a = str;
        this.f23808b = hashMap;
    }

    l0(String str, HashMap<String, String> hashMap, String str2) {
        this.f23807a = str;
        this.f23808b = hashMap;
        this.f23811e = str2;
    }

    l0(String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, JSONObject jSONObject) {
        this.f23811e = null;
        this.f23807a = str;
        this.f23808b = hashMap;
        this.f23809c = hashMap2;
        this.f23810d = jSONObject;
    }

    l0(String str, HashMap<String, String> hashMap, JSONObject jSONObject) {
        this.f23811e = null;
        this.f23807a = str;
        this.f23808b = hashMap;
        this.f23810d = jSONObject;
    }
}
