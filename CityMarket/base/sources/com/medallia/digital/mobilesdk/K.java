package com.medallia.digital.mobilesdk;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, String> f23909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, String> f23910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f23911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23912e;

    public K() {
        this.f23912e = null;
    }

    public K(String str) {
        this.f23912e = null;
        this.f23908a = str;
    }

    public K(String str, HashMap<String, String> map) {
        this.f23912e = null;
        this.f23908a = str;
        this.f23909b = map;
    }

    public K(String str, HashMap<String, String> map, String str2) {
        this.f23908a = str;
        this.f23909b = map;
        this.f23912e = str2;
    }

    public K(String str, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject) {
        this.f23912e = null;
        this.f23908a = str;
        this.f23909b = map;
        this.f23910c = map2;
        this.f23911d = jSONObject;
    }

    public K(String str, HashMap<String, String> map, JSONObject jSONObject) {
        this.f23912e = null;
        this.f23908a = str;
        this.f23909b = map;
        this.f23911d = jSONObject;
    }

    public JSONObject a() {
        return this.f23911d;
    }

    public HashMap<String, String> b() {
        return this.f23909b;
    }

    public HashMap<String, String> c() {
        return this.f23910c;
    }

    public String d() {
        return this.f23912e;
    }

    public String e() {
        return this.f23908a;
    }
}
