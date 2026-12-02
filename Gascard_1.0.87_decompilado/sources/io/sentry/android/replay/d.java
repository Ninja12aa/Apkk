package io.sentry.android.replay;

import O2.I7;
import O2.X0;
import io.sentry.Breadcrumb;
import io.sentry.ReplayBreadcrumbConverter;
import io.sentry.SentryLevel;
import io.sentry.rrweb.RRWebEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import q2.C1567k;
import s5.EnumC1676d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class d implements ReplayBreadcrumbConverter {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f9584c = I7.a(EnumC1676d.NONE, C1138a.f9511L);

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f9585d;

    /* renamed from: a, reason: collision with root package name */
    public String f9586a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f9587b = Collections.synchronizedMap(new LinkedHashMap());

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("status_code");
        hashSet.add("method");
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add("http.response_content_length");
        hashSet.add("http.request_content_length");
        f9585d = hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object, kotlin.Lazy] */
    @Override // io.sentry.ReplayBreadcrumbConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RRWebEvent a(Breadcrumb breadcrumb) {
        String message;
        SentryLevel level;
        String str;
        Object obj;
        String str2;
        String str3;
        String str4;
        String str5;
        double longValue;
        double longValue2;
        C1567k c1567k;
        String sb;
        C1567k c1567k2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (G5.i.a(breadcrumb.getCategory(), "http")) {
            Object obj2 = breadcrumb.getData().get("url");
            if (obj2 instanceof String) {
                str5 = (String) obj2;
            } else {
                str5 = null;
            }
            if (str5 != null && str5.length() != 0) {
                Map<String, Object> data = breadcrumb.getData();
                G5.i.e("getData(...)", data);
                if (data.containsKey("http.start_timestamp")) {
                    Map<String, Object> data2 = breadcrumb.getData();
                    G5.i.e("getData(...)", data2);
                    if (data2.containsKey("http.end_timestamp")) {
                        Object obj3 = breadcrumb.getData().get("http.start_timestamp");
                        Object obj4 = breadcrumb.getData().get("http.end_timestamp");
                        io.sentry.rrweb.n nVar = new io.sentry.rrweb.n();
                        nVar.setTimestamp(breadcrumb.getTimestamp().getTime());
                        nVar.f10284L = "resource.http";
                        Object obj5 = breadcrumb.getData().get("url");
                        G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                        nVar.f10285M = (String) obj5;
                        if (obj3 instanceof Double) {
                            longValue = ((Number) obj3).doubleValue();
                        } else {
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj3);
                            longValue = ((Long) obj3).longValue();
                        }
                        nVar.f10286Q = longValue / 1000.0d;
                        if (obj4 instanceof Double) {
                            longValue2 = ((Number) obj4).doubleValue();
                        } else {
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj4);
                            longValue2 = ((Long) obj4).longValue();
                        }
                        nVar.f10287X = longValue2 / 1000.0d;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (this.f9587b.remove(breadcrumb) == null) {
                            Map<String, Object> data3 = breadcrumb.getData();
                            G5.i.e("getData(...)", data3);
                            for (Map.Entry<String, Object> entry : data3.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (f9585d.contains(key)) {
                                    G5.i.c(key);
                                    String r6 = O5.h.r(O5.p.f(key, "content_length", "body_size"), ".");
                                    O5.g gVar = (O5.g) f9584c.getValue();
                                    gVar.getClass();
                                    Matcher matcher = gVar.f3320H.matcher(r6);
                                    G5.i.e("matcher(...)", matcher);
                                    if (!matcher.find(0)) {
                                        c1567k = null;
                                    } else {
                                        c1567k = new C1567k(matcher, r6);
                                    }
                                    if (c1567k == null) {
                                        sb = r6.toString();
                                    } else {
                                        int length = r6.length();
                                        StringBuilder sb2 = new StringBuilder(length);
                                        int i6 = 0;
                                        do {
                                            Matcher matcher2 = (Matcher) c1567k.f12438L;
                                            sb2.append((CharSequence) r6, i6, X0.a(matcher2.start(), matcher2.end()).f1943H);
                                            String group = matcher2.group();
                                            G5.i.e("group(...)", group);
                                            String upperCase = String.valueOf(O5.h.n(group)).toUpperCase(Locale.ROOT);
                                            G5.i.e("toUpperCase(...)", upperCase);
                                            sb2.append((CharSequence) upperCase);
                                            int i7 = 1;
                                            i6 = X0.a(matcher2.start(), matcher2.end()).f1944L + 1;
                                            String str6 = (String) c1567k.f12439M;
                                            int end = matcher2.end();
                                            if (matcher2.end() != matcher2.start()) {
                                                i7 = 0;
                                            }
                                            int i8 = end + i7;
                                            if (i8 <= str6.length()) {
                                                Matcher matcher3 = matcher2.pattern().matcher(str6);
                                                G5.i.e("matcher(...)", matcher3);
                                                if (!matcher3.find(i8)) {
                                                    c1567k2 = null;
                                                } else {
                                                    c1567k2 = new C1567k(matcher3, str6);
                                                }
                                                c1567k = c1567k2;
                                            } else {
                                                c1567k = null;
                                            }
                                            if (i6 >= length) {
                                                break;
                                            }
                                        } while (c1567k != null);
                                        if (i6 < length) {
                                            sb2.append((CharSequence) r6, i6, length);
                                        }
                                        sb = sb2.toString();
                                        G5.i.e("toString(...)", sb);
                                    }
                                    linkedHashMap2.put(sb, value);
                                }
                            }
                            nVar.f10288Y = new ConcurrentHashMap(linkedHashMap2);
                            return nVar;
                        }
                        throw new ClassCastException();
                    }
                }
            }
            return null;
        }
        String str7 = "navigation";
        if (G5.i.a(breadcrumb.getType(), "navigation") && G5.i.a(breadcrumb.getCategory(), "app.lifecycle")) {
            str7 = "app." + breadcrumb.getData().get("state");
        } else if (G5.i.a(breadcrumb.getType(), "navigation") && G5.i.a(breadcrumb.getCategory(), "device.orientation")) {
            str7 = breadcrumb.getCategory();
            G5.i.c(str7);
            Object obj6 = breadcrumb.getData().get("position");
            if (!G5.i.a(obj6, "landscape") && !G5.i.a(obj6, "portrait")) {
                return null;
            }
            linkedHashMap.put("position", obj6);
        } else if (G5.i.a(breadcrumb.getType(), "navigation")) {
            if (G5.i.a(breadcrumb.getData().get("state"), "resumed")) {
                Object obj7 = breadcrumb.getData().get("screen");
                if (obj7 instanceof String) {
                    str4 = (String) obj7;
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    str3 = O5.h.s(str4, str4);
                    if (str3 != null) {
                        return null;
                    }
                    linkedHashMap.put("to", str3);
                }
                str3 = null;
                if (str3 != null) {
                }
            } else {
                Map<String, Object> data4 = breadcrumb.getData();
                G5.i.e("getData(...)", data4);
                if (data4.containsKey("to")) {
                    Object obj8 = breadcrumb.getData().get("to");
                    if (obj8 instanceof String) {
                        str3 = (String) obj8;
                        if (str3 != null) {
                        }
                    }
                }
                str3 = null;
                if (str3 != null) {
                }
            }
        } else {
            if (G5.i.a(breadcrumb.getCategory(), "ui.click")) {
                Object obj9 = breadcrumb.getData().get("view.id");
                if (obj9 == null && (obj9 = breadcrumb.getData().get("view.tag")) == null) {
                    obj9 = breadcrumb.getData().get("view.class");
                }
                if (obj9 instanceof String) {
                    message = (String) obj9;
                } else {
                    message = null;
                }
                if (message == null) {
                    return null;
                }
                Map<String, Object> data5 = breadcrumb.getData();
                G5.i.e("getData(...)", data5);
                linkedHashMap.putAll(data5);
                str7 = "ui.tap";
                level = null;
            } else if (G5.i.a(breadcrumb.getType(), "system") && G5.i.a(breadcrumb.getCategory(), "network.event")) {
                if (G5.i.a(breadcrumb.getData().get("action"), "NETWORK_LOST")) {
                    obj = "offline";
                } else {
                    Map<String, Object> data6 = breadcrumb.getData();
                    G5.i.e("getData(...)", data6);
                    if (!data6.containsKey("network_type")) {
                        return null;
                    }
                    Object obj10 = breadcrumb.getData().get("network_type");
                    if (obj10 instanceof String) {
                        str = (String) obj10;
                    } else {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        return null;
                    }
                    obj = breadcrumb.getData().get("network_type");
                }
                linkedHashMap.put("state", obj);
                if (G5.i.a(this.f9586a, linkedHashMap.get("state"))) {
                    return null;
                }
                Object obj11 = linkedHashMap.get("state");
                if (obj11 instanceof String) {
                    str2 = (String) obj11;
                } else {
                    str2 = null;
                }
                this.f9586a = str2;
                str7 = "device.connectivity";
            } else if (G5.i.a(breadcrumb.getData().get("action"), "BATTERY_CHANGED")) {
                Map<String, Object> data7 = breadcrumb.getData();
                G5.i.e("getData(...)", data7);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry<String, Object> entry2 : data7.entrySet()) {
                    String key2 = entry2.getKey();
                    if (G5.i.a(key2, "level") || G5.i.a(key2, "charging")) {
                        linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                    }
                }
                linkedHashMap.putAll(linkedHashMap3);
                str7 = "device.battery";
            } else {
                str7 = breadcrumb.getCategory();
                message = breadcrumb.getMessage();
                level = breadcrumb.getLevel();
                Map<String, Object> data8 = breadcrumb.getData();
                G5.i.e("getData(...)", data8);
                linkedHashMap.putAll(data8);
            }
            if (str7 == null && str7.length() != 0) {
                io.sentry.rrweb.b bVar = new io.sentry.rrweb.b();
                bVar.setTimestamp(breadcrumb.getTimestamp().getTime());
                bVar.f10252L = breadcrumb.getTimestamp().getTime() / 1000.0d;
                bVar.f10253M = "default";
                bVar.f10254Q = str7;
                bVar.f10255X = message;
                bVar.f10256Y = level;
                bVar.f10257Z = new ConcurrentHashMap(linkedHashMap);
                return bVar;
            }
        }
        message = null;
        level = null;
        return str7 == null ? null : null;
    }
}
