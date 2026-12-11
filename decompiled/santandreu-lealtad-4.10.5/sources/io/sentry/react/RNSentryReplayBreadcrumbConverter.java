package io.sentry.react;

import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.Constants;
import io.sentry.Breadcrumb;
import io.sentry.android.replay.DefaultReplayBreadcrumbConverter;
import io.sentry.protocol.Response;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebSpanEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class RNSentryReplayBreadcrumbConverter extends DefaultReplayBreadcrumbConverter {
    @Override // io.sentry.android.replay.DefaultReplayBreadcrumbConverter, io.sentry.ReplayBreadcrumbConverter
    public RRWebEvent convert(Breadcrumb breadcrumb) {
        if (breadcrumb.getCategory() == null || "sentry.event".equals(breadcrumb.getCategory()) || "sentry.transaction".equals(breadcrumb.getCategory()) || "http".equals(breadcrumb.getCategory())) {
            return null;
        }
        if ("touch".equals(breadcrumb.getCategory())) {
            return convertTouchBreadcrumb(breadcrumb);
        }
        if ("ui.multiClick".equals(breadcrumb.getCategory())) {
            return convertMultiClickBreadcrumb(breadcrumb);
        }
        if (NotificationCompat.CATEGORY_NAVIGATION.equals(breadcrumb.getCategory())) {
            return convertNavigationBreadcrumb(breadcrumb);
        }
        if ("xhr".equals(breadcrumb.getCategory())) {
            return convertNetworkBreadcrumb(breadcrumb);
        }
        RRWebEvent convert = super.convert(breadcrumb);
        if ((convert instanceof RRWebBreadcrumbEvent) && NotificationCompat.CATEGORY_NAVIGATION.equals(((RRWebBreadcrumbEvent) convert).getCategory())) {
            return null;
        }
        return convert;
    }

    public RRWebEvent convertNavigationBreadcrumb(Breadcrumb breadcrumb) {
        RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
        rRWebBreadcrumbEvent.setCategory(breadcrumb.getCategory());
        setRRWebEventDefaultsFrom(rRWebBreadcrumbEvent, breadcrumb);
        return rRWebBreadcrumbEvent;
    }

    public RRWebEvent convertTouchBreadcrumb(Breadcrumb breadcrumb) {
        RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
        rRWebBreadcrumbEvent.setCategory("ui.tap");
        rRWebBreadcrumbEvent.setMessage(getTouchPathMessage(breadcrumb.getData("path")));
        setRRWebEventDefaultsFrom(rRWebBreadcrumbEvent, breadcrumb);
        return rRWebBreadcrumbEvent;
    }

    public RRWebEvent convertMultiClickBreadcrumb(Breadcrumb breadcrumb) {
        if (!(breadcrumb.getData("path") instanceof List)) {
            return null;
        }
        RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
        rRWebBreadcrumbEvent.setCategory("ui.multiClick");
        rRWebBreadcrumbEvent.setMessage(getTouchPathMessage(breadcrumb.getData("path")));
        setRRWebEventDefaultsFrom(rRWebBreadcrumbEvent, breadcrumb);
        return rRWebBreadcrumbEvent;
    }

    public static String getTouchPathMessage(Object obj) {
        if (!(obj instanceof List)) {
            return null;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int min = Math.min(3, list.size() - 1); min >= 0; min--) {
            Object obj2 = list.get(min);
            if (!(obj2 instanceof Map)) {
                return null;
            }
            Map map = (Map) obj2;
            Object obj3 = map.get("name");
            Object obj4 = map.get(Constants.ScionAnalytics.PARAM_LABEL);
            boolean z = obj4 instanceof String;
            if (!(obj3 instanceof String) && !z) {
                return null;
            }
            if (z) {
                sb.append(obj4);
            } else {
                sb.append(obj3);
            }
            Object obj5 = map.get("element");
            Object obj6 = map.get("file");
            boolean z2 = obj5 instanceof String;
            boolean z3 = obj6 instanceof String;
            if (z2 && z3) {
                sb.append('(').append(obj5).append(", ").append(obj6).append(')');
            } else if (z2) {
                sb.append('(').append(obj5).append(')');
            } else if (z3) {
                sb.append('(').append(obj6).append(')');
            }
            if (min > 0) {
                sb.append(" > ");
            }
        }
        return sb.toString();
    }

    public RRWebEvent convertNetworkBreadcrumb(Breadcrumb breadcrumb) {
        int intValue;
        Double valueOf = breadcrumb.getData("start_timestamp") instanceof Number ? Double.valueOf(((Number) breadcrumb.getData("start_timestamp")).doubleValue()) : null;
        Double valueOf2 = breadcrumb.getData("end_timestamp") instanceof Number ? Double.valueOf(((Number) breadcrumb.getData("end_timestamp")).doubleValue()) : null;
        String str = breadcrumb.getData("url") instanceof String ? (String) breadcrumb.getData("url") : null;
        if (valueOf == null || valueOf2 == null || str == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (breadcrumb.getData("method") instanceof String) {
            hashMap.put("method", breadcrumb.getData("method"));
        }
        if ((breadcrumb.getData(Response.JsonKeys.STATUS_CODE) instanceof Number) && (intValue = ((Number) breadcrumb.getData(Response.JsonKeys.STATUS_CODE)).intValue()) > 0) {
            hashMap.put("statusCode", Integer.valueOf(intValue));
        }
        if (breadcrumb.getData("request_body_size") instanceof Number) {
            hashMap.put("requestBodySize", Double.valueOf(((Number) breadcrumb.getData("request_body_size")).doubleValue()));
        }
        if (breadcrumb.getData("response_body_size") instanceof Number) {
            hashMap.put("responseBodySize", Double.valueOf(((Number) breadcrumb.getData("response_body_size")).doubleValue()));
        }
        Map<Object, Object> sanitizeNetworkSide = sanitizeNetworkSide(breadcrumb.getData("request"));
        if (!sanitizeNetworkSide.isEmpty()) {
            hashMap.put("request", sanitizeNetworkSide);
        }
        Map<Object, Object> sanitizeNetworkSide2 = sanitizeNetworkSide(breadcrumb.getData(Response.TYPE));
        if (!sanitizeNetworkSide2.isEmpty()) {
            hashMap.put(Response.TYPE, sanitizeNetworkSide2);
        }
        RRWebSpanEvent rRWebSpanEvent = new RRWebSpanEvent();
        rRWebSpanEvent.setOp("resource.http");
        rRWebSpanEvent.setStartTimestamp(valueOf.doubleValue() / 1000.0d);
        rRWebSpanEvent.setEndTimestamp(valueOf2.doubleValue() / 1000.0d);
        rRWebSpanEvent.setDescription(str);
        rRWebSpanEvent.setData(hashMap);
        return rRWebSpanEvent;
    }

    private Map<Object, Object> sanitizeNetworkSide(Object obj) {
        if (!(obj instanceof Map)) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap((Map) obj);
        hashMap.remove("_meta");
        return hashMap;
    }

    private void setRRWebEventDefaultsFrom(RRWebBreadcrumbEvent rRWebBreadcrumbEvent, Breadcrumb breadcrumb) {
        rRWebBreadcrumbEvent.setLevel(breadcrumb.getLevel());
        rRWebBreadcrumbEvent.setData(breadcrumb.getData());
        rRWebBreadcrumbEvent.setTimestamp(breadcrumb.getTimestamp().getTime());
        rRWebBreadcrumbEvent.setBreadcrumbTimestamp(breadcrumb.getTimestamp().getTime() / 1000.0d);
        rRWebBreadcrumbEvent.setBreadcrumbType(com.facebook.hermes.intl.Constants.COLLATION_DEFAULT);
    }
}
