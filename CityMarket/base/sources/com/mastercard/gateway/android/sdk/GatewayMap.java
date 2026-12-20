package com.mastercard.gateway.android.sdk;

import android.support.v4.media.session.c;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class GatewayMap extends LinkedHashMap<String, Object> {
    private static final Pattern arrayIndexPattern = Pattern.compile("(.*)\\[(.*)\\]");

    public GatewayMap() {
    }

    public GatewayMap(int i10) {
        super(i10);
    }

    public GatewayMap(int i10, float f10) {
        super(i10, f10);
    }

    public GatewayMap(String str) {
        putAll((Map) new Gson().fromJson(str, new TypeToken<Map<? extends String, ? extends Object>>() { // from class: com.mastercard.gateway.android.sdk.GatewayMap.1
        }.getType()));
    }

    public GatewayMap(String str, Object obj) {
        put(str, obj);
    }

    public GatewayMap(Map<String, Object> map) {
        super(map);
    }

    private Map<String, Object> findLastMapInKeyPath(String str) {
        Object obj;
        String[] strArrSplit = str.split("\\.");
        Map<String, Object> map = null;
        for (int i10 = 0; i10 <= strArrSplit.length - 2; i10++) {
            Matcher matcher = arrayIndexPattern.matcher(strArrSplit[i10]);
            String str2 = strArrSplit[i10];
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                Object obj2 = map == null ? super.get(strGroup) : map.get(strGroup);
                if (!(obj2 instanceof List)) {
                    throw new IllegalArgumentException(c.k("Property '", strGroup, "' is not an array"));
                }
                List list = (List) obj2;
                Integer numValueOf = Integer.valueOf(list.size() - 1);
                if (!"".equals(matcher.group(2))) {
                    numValueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
                }
                obj = list.get(numValueOf.intValue());
            } else {
                obj = map == null ? super.get(str2) : map.get(str2);
            }
            map = (Map) obj;
        }
        return map;
    }

    private Map<String, Object> findOrAddToList(Map<String, Object> map, String str, Integer num, boolean z10) {
        List arrayList = new ArrayList();
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException(c.k("Property '", str, "' is not an array"));
            }
            arrayList = (List) obj;
        } else {
            map.put(str, arrayList);
        }
        Map<String, Object> linkedHashMap = (num == null || arrayList.size() <= num.intValue()) ? null : (Map) arrayList.get(num.intValue());
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            if (num == null) {
                arrayList.add(linkedHashMap);
            } else {
                arrayList.add(num.intValue(), linkedHashMap);
            }
        }
        return linkedHashMap;
    }

    private Map<String, Object> getDestinationMap(String str, Map<String, Object> map, boolean z10) {
        Matcher matcher = arrayIndexPattern.matcher(str);
        if (matcher.matches()) {
            return findOrAddToList(map, matcher.group(1), !"".equals(matcher.group(2)) ? Integer.valueOf(Integer.parseInt(matcher.group(2))) : null, z10);
        }
        return map;
    }

    private Map<String, Object> getPropertyMapFrom(String str, Map<String, Object> map) {
        if (!map.containsKey(str)) {
            map.put(str, new LinkedHashMap());
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new IllegalArgumentException("cannot change nested property to map");
    }

    private static List<Object> normalize(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj == null) {
                arrayList.add(obj);
            } else if (obj instanceof List) {
                arrayList.add(normalize((List<Object>) obj));
            } else if (obj instanceof Map) {
                arrayList.add(normalize((Map<String, Object>) obj));
            } else if ((obj instanceof String) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Number) || (obj instanceof Boolean)) {
                arrayList.add(obj);
            } else {
                arrayList.add(obj.toString());
            }
        }
        return arrayList;
    }

    public static Map<String, Object> normalize(Map<String, Object> map) {
        GatewayMap gatewayMap = new GatewayMap();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                gatewayMap.set(str, obj);
            } else if (obj instanceof List) {
                gatewayMap.set(str, normalize((List<Object>) obj));
            } else if (obj instanceof Map) {
                gatewayMap.set(str, normalize((Map<String, Object>) obj));
            } else if ((obj instanceof String) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Number) || (obj instanceof Boolean)) {
                gatewayMap.set(str, obj);
            } else {
                gatewayMap.set(str, obj.toString());
            }
        }
        return gatewayMap;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        String str = (String) obj;
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 1) {
            Map<String, Object> mapFindLastMapInKeyPath = findLastMapInKeyPath(str);
            if (mapFindLastMapInKeyPath == null) {
                return false;
            }
            return mapFindLastMapInKeyPath.containsKey(strArrSplit[strArrSplit.length - 1]);
        }
        Matcher matcher = arrayIndexPattern.matcher(strArrSplit[0]);
        if (!matcher.matches()) {
            return super.containsKey(strArrSplit[0]);
        }
        String strGroup = matcher.group(1);
        Object obj2 = super.get(strGroup);
        if (!(obj2 instanceof List)) {
            throw new IllegalArgumentException(c.k("Property '", strGroup, "' is not an array"));
        }
        List list = (List) obj2;
        Integer numValueOf = Integer.valueOf(list.size() - 1);
        if (!"".equals(matcher.group(2))) {
            numValueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
        }
        return numValueOf.intValue() >= 0 && numValueOf.intValue() < list.size();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        String str = (String) obj;
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 1) {
            return findLastMapInKeyPath(str).get(strArrSplit[strArrSplit.length - 1]);
        }
        Matcher matcher = arrayIndexPattern.matcher(strArrSplit[0]);
        if (!matcher.matches()) {
            return super.get(strArrSplit[0]);
        }
        String strGroup = matcher.group(1);
        Object obj2 = super.get(strGroup);
        if (!(obj2 instanceof List)) {
            throw new IllegalArgumentException(c.k("Property '", strGroup, "' is not an array"));
        }
        List list = (List) obj2;
        Integer numValueOf = Integer.valueOf(list.size() - 1);
        if (!"".equals(matcher.group(2))) {
            numValueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
        }
        return list.get(numValueOf.intValue());
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(String str, Object obj) {
        Map destinationMap;
        Map propertyMapFrom;
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 1) {
            destinationMap = this;
            int i10 = 0;
            while (i10 < strArrSplit.length - 1) {
                String str2 = strArrSplit[i10];
                if (str2.contains("[")) {
                    propertyMapFrom = getDestinationMap(str2, destinationMap, i10 == strArrSplit.length - 1);
                } else {
                    propertyMapFrom = getPropertyMapFrom(str2, destinationMap);
                }
                i10++;
                destinationMap = propertyMapFrom;
            }
        } else {
            destinationMap = str.contains("[") ? getDestinationMap(str, this, true) : this;
        }
        if (destinationMap == this) {
            return super.put(str, obj);
        }
        if (!(obj instanceof Map)) {
            return destinationMap.put(strArrSplit[strArrSplit.length - 1], obj);
        }
        destinationMap.clear();
        GatewayMap gatewayMap = new GatewayMap();
        gatewayMap.putAll((Map) obj);
        destinationMap.put(strArrSplit[strArrSplit.length - 1], gatewayMap);
        return destinationMap;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        String str = (String) obj;
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 1) {
            return findLastMapInKeyPath(str).remove(strArrSplit[strArrSplit.length - 1]);
        }
        Matcher matcher = arrayIndexPattern.matcher(strArrSplit[0]);
        if (!matcher.matches()) {
            return super.remove(strArrSplit[0]);
        }
        String strGroup = matcher.group(1);
        Object obj2 = super.get(strGroup);
        if (!(obj2 instanceof List)) {
            throw new IllegalArgumentException(c.k("Property '", strGroup, "' is not an array"));
        }
        List list = (List) obj2;
        Integer numValueOf = Integer.valueOf(list.size() - 1);
        if (!"".equals(matcher.group(2))) {
            numValueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
        }
        return list.remove(numValueOf.intValue());
    }

    public GatewayMap set(String str, Object obj) {
        put(str, obj);
        return this;
    }
}
