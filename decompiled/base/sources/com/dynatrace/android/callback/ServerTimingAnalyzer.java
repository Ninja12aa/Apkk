package com.dynatrace.android.callback;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class ServerTimingAnalyzer {
    private final int maxLength;
    private final Pattern pattern;

    public ServerTimingAnalyzer() {
        this("(?:dtSInfo;desc=\"?)(.*?)(?:\"|;|$)", 50);
    }

    protected ServerTimingAnalyzer(String str, int i) {
        this.pattern = Pattern.compile(str);
        this.maxLength = i;
    }

    public String analyze(List<String> list) {
        if (list == null) {
            return null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Matcher matcher = this.pattern.matcher(it.next());
            if (matcher.find()) {
                String group = matcher.group(1);
                if (group != null) {
                    int length = group.length();
                    int i = this.maxLength;
                    if (length > i) {
                        return group.substring(0, i);
                    }
                }
                return group;
            }
        }
        return null;
    }
}
