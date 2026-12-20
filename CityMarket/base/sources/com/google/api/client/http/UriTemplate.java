package com.google.api.client.http;

import S6.a;
import com.huawei.hms.framework.common.ContainerUtils;
import com.medallia.digital.mobilesdk.W0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class UriTemplate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f20501a = new HashMap();

    public enum CompositeOutput {
        PLUS('+', "", ",", false, true),
        HASH('#', "#", ",", false, true),
        DOT('.', ".", ".", false, false),
        FORWARD_SLASH('/', W0.f24417c, W0.f24417c, false, false),
        SEMI_COLON(';', ";", ";", true, false),
        QUERY('?', "?", ContainerUtils.FIELD_DELIMITER, true, false),
        AMP('&', ContainerUtils.FIELD_DELIMITER, ContainerUtils.FIELD_DELIMITER, true, false),
        SIMPLE(null, "", ",", false, false);

        private final String explodeJoiner;
        private final String outputPrefix;
        private final Character propertyPrefix;
        private final boolean requiresVarAssignment;
        private final boolean reservedExpansion;

        CompositeOutput(Character ch, String str, String str2, boolean z10, boolean z11) {
            this.propertyPrefix = ch;
            str.getClass();
            this.outputPrefix = str;
            str2.getClass();
            this.explodeJoiner = str2;
            this.requiresVarAssignment = z10;
            this.reservedExpansion = z11;
            if (ch != null) {
                UriTemplate.f20501a.put(ch, this);
            }
        }

        public String getEncodedValue(String str) {
            return this.reservedExpansion ? a.f7857b.a(str) : a.f7856a.a(str);
        }

        public String getExplodeJoiner() {
            return this.explodeJoiner;
        }

        public String getOutputPrefix() {
            return this.outputPrefix;
        }

        public boolean getReservedExpansion() {
            return this.reservedExpansion;
        }

        public int getVarNameStartIndex() {
            return this.propertyPrefix == null ? 0 : 1;
        }

        public boolean requiresVarAssignment() {
            return this.requiresVarAssignment;
        }
    }

    static {
        CompositeOutput.values();
    }
}
