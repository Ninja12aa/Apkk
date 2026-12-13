package io.flutter.plugin.editing;

import a7.C0364b;
import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import android.view.textservice.TextServicesManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public final class g implements SpellCheckerSession.SpellCheckerSessionListener {

    /* renamed from: a, reason: collision with root package name */
    public final Y6.f f12736a;

    /* renamed from: b, reason: collision with root package name */
    public final TextServicesManager f12737b;

    /* renamed from: c, reason: collision with root package name */
    public SpellCheckerSession f12738c;

    /* renamed from: d, reason: collision with root package name */
    public Y6.i f12739d;

    public g(TextServicesManager textServicesManager, Y6.f fVar) {
        this.f12737b = textServicesManager;
        this.f12736a = fVar;
        fVar.f8065b = this;
    }

    public final void a(String str, String str2, Y6.i iVar) {
        if (this.f12739d != null) {
            iVar.a(null, "error", "Previous spell check request still pending.");
            return;
        }
        this.f12739d = iVar;
        Locale a2 = C0364b.a(str);
        if (this.f12738c == null) {
            this.f12738c = this.f12737b.newSpellCheckerSession(null, a2, this, true);
        }
        this.f12738c.getSentenceSuggestions(new TextInfo[]{new TextInfo(str2)}, 5);
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSentenceSuggestions(SentenceSuggestionsInfo[] sentenceSuggestionsInfoArr) {
        if (sentenceSuggestionsInfoArr.length == 0) {
            this.f12739d.c(new ArrayList());
            this.f12739d = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        SentenceSuggestionsInfo sentenceSuggestionsInfo = sentenceSuggestionsInfoArr[0];
        if (sentenceSuggestionsInfo == null) {
            this.f12739d.c(new ArrayList());
            this.f12739d = null;
            return;
        }
        for (int i9 = 0; i9 < sentenceSuggestionsInfo.getSuggestionsCount(); i9++) {
            SuggestionsInfo suggestionsInfoAt = sentenceSuggestionsInfo.getSuggestionsInfoAt(i9);
            int suggestionsCount = suggestionsInfoAt.getSuggestionsCount();
            if (suggestionsCount > 0) {
                HashMap hashMap = new HashMap();
                int offsetAt = sentenceSuggestionsInfo.getOffsetAt(i9);
                int lengthAt = sentenceSuggestionsInfo.getLengthAt(i9) + offsetAt;
                hashMap.put("startIndex", Integer.valueOf(offsetAt));
                hashMap.put("endIndex", Integer.valueOf(lengthAt));
                ArrayList arrayList2 = new ArrayList();
                boolean z8 = false;
                for (int i10 = 0; i10 < suggestionsCount; i10++) {
                    String suggestionAt = suggestionsInfoAt.getSuggestionAt(i10);
                    if (!suggestionAt.isEmpty()) {
                        arrayList2.add(suggestionAt);
                        z8 = true;
                    }
                }
                if (z8) {
                    hashMap.put("suggestions", arrayList2);
                    arrayList.add(hashMap);
                }
            }
        }
        this.f12739d.c(arrayList);
        this.f12739d = null;
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSuggestions(SuggestionsInfo[] suggestionsInfoArr) {
    }
}
