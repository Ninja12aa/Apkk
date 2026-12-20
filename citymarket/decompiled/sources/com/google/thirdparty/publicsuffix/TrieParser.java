package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import java.util.List;

@GwtCompatible
/* loaded from: classes2.dex */
final class TrieParser {
    private static final Joiner PREFIX_JOINER = Joiner.on("");

    TrieParser() {
    }

    private static int doParseTrieToBuilder(List<CharSequence> list, CharSequence charSequence, int i10, ImmutableMap.Builder<String, PublicSuffixType> builder) {
        int length = charSequence.length();
        int i11 = i10;
        char c10 = 0;
        while (i11 < length && (c10 = charSequence.charAt(i11)) != '&' && c10 != '?' && c10 != '!' && c10 != ':' && c10 != ',') {
            i11++;
        }
        list.add(0, reverse(charSequence.subSequence(i10, i11)));
        if (c10 == '!' || c10 == '?' || c10 == ':' || c10 == ',') {
            String join = PREFIX_JOINER.join(list);
            if (join.length() > 0) {
                builder.put(join, PublicSuffixType.fromCode(c10));
            }
        }
        int i12 = i11 + 1;
        if (c10 != '?' && c10 != ',') {
            while (i12 < length) {
                i12 += doParseTrieToBuilder(list, charSequence, i12, builder);
                if (charSequence.charAt(i12) == '?' || charSequence.charAt(i12) == ',') {
                    i12++;
                    break;
                }
            }
        }
        list.remove(0);
        return i12 - i10;
    }

    static ImmutableMap<String, PublicSuffixType> parseTrie(CharSequence charSequence) {
        ImmutableMap.Builder builder = ImmutableMap.builder();
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            i10 += doParseTrieToBuilder(Lists.newLinkedList(), charSequence, i10, builder);
        }
        return builder.build();
    }

    private static CharSequence reverse(CharSequence charSequence) {
        return new StringBuilder(charSequence).reverse();
    }
}
