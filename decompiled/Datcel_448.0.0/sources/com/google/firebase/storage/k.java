package com.google.firebase.storage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: h, reason: collision with root package name */
    public long f11039h;

    /* renamed from: a, reason: collision with root package name */
    public String f11032a = null;

    /* renamed from: b, reason: collision with root package name */
    public String f11033b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f11034c = null;

    /* renamed from: d, reason: collision with root package name */
    public D2.p f11035d = D2.p.j(StringUtils.EMPTY);

    /* renamed from: e, reason: collision with root package name */
    public String f11036e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f11037f = null;

    /* renamed from: g, reason: collision with root package name */
    public String f11038g = null;

    /* renamed from: i, reason: collision with root package name */
    public String f11040i = null;

    /* renamed from: j, reason: collision with root package name */
    public D2.p f11041j = D2.p.j(StringUtils.EMPTY);

    /* renamed from: k, reason: collision with root package name */
    public D2.p f11042k = D2.p.j(StringUtils.EMPTY);
    public D2.p l = D2.p.j(StringUtils.EMPTY);
    public D2.p m = D2.p.j(StringUtils.EMPTY);

    /* renamed from: n, reason: collision with root package name */
    public D2.p f11043n = D2.p.j(Collections.EMPTY_MAP);

    public final JSONObject a() {
        HashMap hashMap = new HashMap();
        D2.p pVar = this.f11035d;
        if (pVar.f1424b) {
            hashMap.put("contentType", (String) pVar.f1425c);
        }
        if (this.f11043n.f1424b) {
            hashMap.put(ExternalParsersConfigReaderMetKeys.METADATA_TAG, new JSONObject((Map) this.f11043n.f1425c));
        }
        D2.p pVar2 = this.f11041j;
        if (pVar2.f1424b) {
            hashMap.put("cacheControl", (String) pVar2.f1425c);
        }
        D2.p pVar3 = this.f11042k;
        if (pVar3.f1424b) {
            hashMap.put("contentDisposition", (String) pVar3.f1425c);
        }
        D2.p pVar4 = this.l;
        if (pVar4.f1424b) {
            hashMap.put("contentEncoding", (String) pVar4.f1425c);
        }
        D2.p pVar5 = this.m;
        if (pVar5.f1424b) {
            hashMap.put("contentLanguage", (String) pVar5.f1425c);
        }
        return new JSONObject(hashMap);
    }
}
