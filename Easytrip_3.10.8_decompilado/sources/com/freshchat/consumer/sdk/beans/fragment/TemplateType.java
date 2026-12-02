package com.freshchat.consumer.sdk.beans.fragment;

import com.freshchat.consumer.sdk.j.as;

/* loaded from: classes3.dex */
public enum TemplateType {
    QUICK_REPLY_DROP_DOWN("quick_reply_dropdown", QuickReplyDropDownFragment.class),
    CAROUSEL("carousel", CarouselFragment.class),
    CAROUSEL_CARD_DEFAULT("carousel_card_default", CarouselCardDefaultFragment.class);

    private Class clz;
    private String str;

    TemplateType(String str, Class cls) {
        this.str = str;
        this.clz = cls;
    }

    public static TemplateType get(String str) {
        if (as.isEmpty(str)) {
            return null;
        }
        for (TemplateType templateType : values()) {
            if (templateType.str.equals(str)) {
                return templateType;
            }
        }
        return null;
    }

    public String asString() {
        return this.str;
    }

    public Class getClz() {
        return this.clz;
    }
}
