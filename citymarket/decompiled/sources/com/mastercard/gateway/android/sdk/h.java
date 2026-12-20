package com.mastercard.gateway.android.sdk;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class h extends LinkedHashMap {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f22752a = Pattern.compile("(.*)\\[(.*)\\]");

    class a extends TypeToken {
        a() {
        }
    }

    public h() {
    }

    public h(String str) {
        putAll((Map) new Gson().fromJson(str, new a().getType()));
    }

    private Map a(String str) {
        Object obj;
        String[] split = str.split("\\.");
        Map map = null;
        for (int i10 = 0; i10 <= split.length - 2; i10++) {
            Matcher matcher = f22752a.matcher(split[i10]);
            String str2 = split[i10];
            if (matcher.matches()) {
                String group = matcher.group(1);
                Object obj2 = map == null ? super.get(group) : map.get(group);
                if (!(obj2 instanceof List)) {
                    throw new IllegalArgumentException("Property '" + group + "' is not an array");
                }
                List list = (List) obj2;
                Integer valueOf = Integer.valueOf(list.size() - 1);
                if (!"".equals(matcher.group(2))) {
                    valueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
                }
                obj = list.get(valueOf.intValue());
            } else {
                obj = map == null ? super.get(str2) : map.get(str2);
            }
            map = (Map) obj;
        }
        return map;
    }

    private Map b(Map map, String str, Integer num, boolean z10) {
        List arrayList = new ArrayList();
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Property '" + str + "' is not an array");
            }
            arrayList = (List) obj;
        } else {
            map.put(str, arrayList);
        }
        Map map2 = (num == null || arrayList.size() <= num.intValue()) ? null : (Map) arrayList.get(num.intValue());
        if (map2 == null) {
            map2 = new LinkedHashMap();
            if (num == null) {
                arrayList.add(map2);
            } else {
                arrayList.add(num.intValue(), map2);
            }
        }
        return map2;
    }

    private Map c(String str, Map map, boolean z10) {
        Matcher matcher = f22752a.matcher(str);
        if (matcher.matches()) {
            return b(map, matcher.group(1), !"".equals(matcher.group(2)) ? Integer.valueOf(Integer.parseInt(matcher.group(2))) : null, z10);
        }
        return map;
    }

    private Map d(String str, Map map) {
        if (!map.containsKey(str)) {
            map.put(str, new LinkedHashMap());
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new IllegalArgumentException("cannot change nested property to map");
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        String str = (String) obj;
        String[] split = str.split("\\.");
        if (split.length > 1) {
            Map a10 = a(str);
            if (a10 == null) {
                return false;
            }
            return a10.containsKey(split[split.length - 1]);
        }
        Matcher matcher = f22752a.matcher(split[0]);
        if (!matcher.matches()) {
            return super.containsKey(split[0]);
        }
        String group = matcher.group(1);
        Object obj2 = super.get(group);
        if (obj2 instanceof List) {
            List list = (List) obj2;
            Integer valueOf = Integer.valueOf(list.size() - 1);
            if (!"".equals(matcher.group(2))) {
                valueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
            }
            return valueOf.intValue() >= 0 && valueOf.intValue() < list.size();
        }
        throw new IllegalArgumentException("Property '" + group + "' is not an array");
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object put(String str, Object obj) {
        Map c10;
        String[] split = str.split("\\.");
        if (split.length > 1) {
            c10 = this;
            int i10 = 0;
            while (i10 < split.length - 1) {
                String str2 = split[i10];
                if (str2.contains("[")) {
                    c10 = c(str2, c10, i10 == split.length - 1);
                } else {
                    c10 = d(str2, c10);
                }
                i10++;
            }
        } else {
            c10 = str.contains("[") ? c(str, this, true) : this;
        }
        if (c10 == this) {
            return super.put(str, obj);
        }
        if (!(obj instanceof Map)) {
            return c10.put(split[split.length - 1], obj);
        }
        c10.clear();
        h hVar = new h();
        hVar.putAll((Map) obj);
        c10.put(split[split.length - 1], hVar);
        return c10;
    }

    public h f(String str, Object obj) {
        put(str, obj);
        return this;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        String str = (String) obj;
        String[] split = str.split("\\.");
        if (split.length > 1) {
            return a(str).get(split[split.length - 1]);
        }
        Matcher matcher = f22752a.matcher(split[0]);
        if (!matcher.matches()) {
            return super.get(split[0]);
        }
        String group = matcher.group(1);
        Object obj2 = super.get(group);
        if (obj2 instanceof List) {
            List list = (List) obj2;
            Integer valueOf = Integer.valueOf(list.size() - 1);
            if (!"".equals(matcher.group(2))) {
                valueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
            }
            return list.get(valueOf.intValue());
        }
        throw new IllegalArgumentException("Property '" + group + "' is not an array");
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        String str = (String) obj;
        String[] split = str.split("\\.");
        if (split.length > 1) {
            return a(str).remove(split[split.length - 1]);
        }
        Matcher matcher = f22752a.matcher(split[0]);
        if (!matcher.matches()) {
            return super.remove(split[0]);
        }
        String group = matcher.group(1);
        Object obj2 = super.get(group);
        if (obj2 instanceof List) {
            List list = (List) obj2;
            Integer valueOf = Integer.valueOf(list.size() - 1);
            if (!"".equals(matcher.group(2))) {
                valueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
            }
            return list.remove(valueOf.intValue());
        }
        throw new IllegalArgumentException("Property '" + group + "' is not an array");
    }
}
