package io.sentry.flutter;

import G5.i;
import io.sentry.Breadcrumb;
import io.sentry.SentryBaseEvent;
import io.sentry.android.replay.d;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.n;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import s5.C1678f;
import t5.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f9902e = s.e(new C1678f("status_code", "statusCode"), new C1678f("method", "method"), new C1678f("response_body_size", "responseBodySize"), new C1678f("request_body_size", "requestBodySize"));

    public static io.sentry.rrweb.b b(Breadcrumb breadcrumb) {
        ConcurrentHashMap concurrentHashMap;
        io.sentry.rrweb.b bVar = new io.sentry.rrweb.b();
        bVar.f10254Q = breadcrumb.getCategory();
        bVar.f10256Y = breadcrumb.getLevel();
        Map<String, Object> data = breadcrumb.getData();
        if (data == null) {
            concurrentHashMap = null;
        } else {
            concurrentHashMap = new ConcurrentHashMap(data);
        }
        bVar.f10257Z = concurrentHashMap;
        bVar.setTimestamp(breadcrumb.getTimestamp().getTime());
        i.e("getTimestamp(...)", breadcrumb.getTimestamp());
        bVar.f10252L = r5.getTime() / 1000.0d;
        bVar.f10253M = "default";
        return bVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0161, code lost:
    
        if (r0.equals("sentry.transaction") == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016a, code lost:
    
        if (r0.equals("sentry.event") == false) goto L69;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:104:0x017d  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map, java.lang.Object] */
    @Override // io.sentry.android.replay.d, io.sentry.ReplayBreadcrumbConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RRWebEvent a(Breadcrumb breadcrumb) {
        RRWebEvent a6;
        Number number;
        Number number2;
        String str;
        Map map;
        String category = breadcrumb.getCategory();
        String str2 = null;
        Map map2 = null;
        str2 = null;
        if (category != null) {
            switch (category.hashCode()) {
                case -2139323986:
                    if (category.equals("ui.click")) {
                        io.sentry.rrweb.b b6 = b(breadcrumb);
                        b6.f10254Q = "ui.tap";
                        Object obj = breadcrumb.getData().get("path");
                        if (obj instanceof List) {
                            List list = (List) obj;
                            if (!list.isEmpty()) {
                                StringBuilder sb = new StringBuilder();
                                int min = Math.min(4, list.size());
                                while (true) {
                                    min--;
                                    if (-1 < min) {
                                        Object obj2 = list.get(min);
                                        if (obj2 instanceof Map) {
                                            Map map3 = (Map) obj2;
                                            Object obj3 = map3.get("element");
                                            if (obj3 == null) {
                                                obj3 = "?";
                                            }
                                            sb.append(obj3);
                                            Object obj4 = map3.get("label");
                                            if (obj4 == null) {
                                                obj4 = map3.get("name");
                                            }
                                            if ((obj4 instanceof String) && ((CharSequence) obj4).length() > 0) {
                                                String str3 = (String) obj4;
                                                if (str3.length() > 20) {
                                                    String substring = str3.substring(0, 17);
                                                    i.e("substring(...)", substring);
                                                    obj4 = substring.concat("...");
                                                }
                                                sb.append("(");
                                                sb.append((String) obj4);
                                                sb.append(")");
                                            }
                                            if (min > 0) {
                                                sb.append(" > ");
                                            }
                                        }
                                    } else {
                                        str2 = sb.toString();
                                    }
                                }
                            }
                        }
                        b6.f10255X = str2;
                        return b6;
                    }
                    a6 = super.a(breadcrumb);
                    if ((a6 instanceof io.sentry.rrweb.b) || !i.a(((io.sentry.rrweb.b) a6).f10254Q, "navigation")) {
                        return a6;
                    }
                    break;
                case -252308533:
                    break;
                case -152761521:
                    break;
                case 3213448:
                    if (category.equals("http")) {
                        RRWebEvent a7 = super.a(breadcrumb);
                        if (a7 != null) {
                            return a7;
                        }
                        Object obj5 = breadcrumb.getData().get("start_timestamp");
                        if (obj5 instanceof Number) {
                            number = (Number) obj5;
                        } else {
                            number = null;
                        }
                        Object obj6 = breadcrumb.getData().get("end_timestamp");
                        if (obj6 instanceof Number) {
                            number2 = (Number) obj6;
                        } else {
                            number2 = null;
                        }
                        Object obj7 = breadcrumb.getData().get("url");
                        if (obj7 instanceof String) {
                            str = (String) obj7;
                        } else {
                            str = null;
                        }
                        if (number != null && number2 != null && str != null) {
                            Map<String, Object> data = breadcrumb.getData();
                            i.e("getData(...)", data);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<Map.Entry<String, Object>> it = data.entrySet().iterator();
                            while (true) {
                                boolean hasNext = it.hasNext();
                                ?? r7 = f9902e;
                                if (hasNext) {
                                    Map.Entry<String, Object> next = it.next();
                                    if (r7.containsKey(next.getKey())) {
                                        linkedHashMap.put(next.getKey(), next.getValue());
                                    }
                                } else {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(s.c(linkedHashMap.size()));
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        linkedHashMap2.put((String) r7.get((String) entry.getKey()), entry.getValue());
                                    }
                                    LinkedHashMap i6 = s.i(linkedHashMap2);
                                    Object obj8 = breadcrumb.getData().get(SentryBaseEvent.JsonKeys.REQUEST);
                                    if (obj8 instanceof Map) {
                                        map = (Map) obj8;
                                    } else {
                                        map = null;
                                    }
                                    if (map != null) {
                                        i6.put(SentryBaseEvent.JsonKeys.REQUEST, map);
                                    }
                                    Object obj9 = breadcrumb.getData().get("response");
                                    if (obj9 instanceof Map) {
                                        map2 = (Map) obj9;
                                    }
                                    if (map2 != null) {
                                        i6.put("response", map2);
                                    }
                                    n nVar = new n();
                                    nVar.f10284L = "resource.http";
                                    nVar.setTimestamp(breadcrumb.getTimestamp().getTime());
                                    nVar.f10285M = str;
                                    nVar.f10286Q = number.longValue() / 1000.0d;
                                    nVar.f10287X = number2.longValue() / 1000.0d;
                                    nVar.f10288Y = new ConcurrentHashMap(i6);
                                    return nVar;
                                }
                            }
                        }
                    }
                    a6 = super.a(breadcrumb);
                    if (a6 instanceof io.sentry.rrweb.b) {
                        break;
                    }
                    return a6;
                case 1862666772:
                    if (category.equals("navigation")) {
                        if (breadcrumb.getData().containsKey("to") && (breadcrumb.getData().get("to") instanceof String)) {
                            return b(breadcrumb);
                        }
                    }
                    a6 = super.a(breadcrumb);
                    if (a6 instanceof io.sentry.rrweb.b) {
                    }
                    return a6;
                default:
                    a6 = super.a(breadcrumb);
                    if (a6 instanceof io.sentry.rrweb.b) {
                    }
                    return a6;
            }
        }
        return null;
    }
}
