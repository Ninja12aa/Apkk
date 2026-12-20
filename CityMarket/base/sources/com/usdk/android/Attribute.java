package com.usdk.android;

import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Attribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AttrGatheringMethod f26018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f26019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Value f26020d;

    public enum ReturnType {
        BOOLEAN,
        STRING,
        LIST
    }

    public static class Value {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<String> f26022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final NoValueReason f26023c;

        public enum NoValueReason {
            MARKET_OR_REGIONAL_RESTRICTION("RE01"),
            NOT_SUPPORTED_BY_PLATFORM_VERSION("RE02"),
            PERMISSION_NOT_GRANTED("RE03"),
            VALUE_IS_NULL_OR_BLANK("RE04");

            private String code;

            NoValueReason(String str) {
                this.code = str;
            }

            public String getCode() {
                return this.code;
            }
        }

        public Value(NoValueReason noValueReason) {
            this.f26023c = noValueReason;
        }

        public Value(Object obj) {
            if (obj instanceof List) {
                this.f26022b = (List) obj;
            } else {
                this.f26021a = (String) obj;
            }
        }
    }

    public Attribute(String str, AttrGatheringMethod attrGatheringMethod, Method method) {
        this.f26017a = str;
        this.f26018b = attrGatheringMethod;
        this.f26019c = method;
    }
}
