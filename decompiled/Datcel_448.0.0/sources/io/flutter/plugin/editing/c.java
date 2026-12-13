package io.flutter.plugin.editing;

import O6.v;
import R2.C;
import Z6.r;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.G;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class c extends BaseInputConnection implements e {

    /* renamed from: a, reason: collision with root package name */
    public final v f12711a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12712b;

    /* renamed from: c, reason: collision with root package name */
    public final C f12713c;

    /* renamed from: d, reason: collision with root package name */
    public final f f12714d;

    /* renamed from: e, reason: collision with root package name */
    public final EditorInfo f12715e;

    /* renamed from: f, reason: collision with root package name */
    public ExtractedTextRequest f12716f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12717g;

    /* renamed from: h, reason: collision with root package name */
    public CursorAnchorInfo.Builder f12718h;

    /* renamed from: i, reason: collision with root package name */
    public final ExtractedText f12719i;

    /* renamed from: j, reason: collision with root package name */
    public final InputMethodManager f12720j;

    /* renamed from: k, reason: collision with root package name */
    public final DynamicLayout f12721k;
    public final G l;
    public final p2.b m;

    /* renamed from: n, reason: collision with root package name */
    public int f12722n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(v vVar, int i9, C c3, p2.b bVar, f fVar, EditorInfo editorInfo) {
        super(vVar, true);
        FlutterJNI flutterJNI = new FlutterJNI();
        this.f12717g = false;
        this.f12719i = new ExtractedText();
        this.f12722n = 0;
        this.f12711a = vVar;
        this.f12712b = i9;
        this.f12713c = c3;
        this.f12714d = fVar;
        fVar.a(this);
        this.f12715e = editorInfo;
        this.m = bVar;
        this.l = new G(flutterJNI, 15);
        this.f12721k = new DynamicLayout(fVar, new TextPaint(), com.google.android.gms.common.api.f.API_PRIORITY_OTHER, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f12720j = (InputMethodManager) vVar.getContext().getSystemService("input_method");
    }

    @Override // io.flutter.plugin.editing.e
    public final void a(boolean z8) {
        f fVar = this.f12714d;
        fVar.getClass();
        this.f12720j.updateSelection(this.f12711a, Selection.getSelectionStart(fVar), Selection.getSelectionEnd(fVar), BaseInputConnection.getComposingSpanStart(fVar), BaseInputConnection.getComposingSpanEnd(fVar));
        ExtractedTextRequest extractedTextRequest = this.f12716f;
        InputMethodManager inputMethodManager = this.f12720j;
        v vVar = this.f12711a;
        if (extractedTextRequest != null) {
            inputMethodManager.updateExtractedText(vVar, extractedTextRequest.token, c(extractedTextRequest));
        }
        if (this.f12717g) {
            inputMethodManager.updateCursorAnchorInfo(vVar, b());
        }
    }

    public final CursorAnchorInfo b() {
        CursorAnchorInfo.Builder builder = this.f12718h;
        if (builder == null) {
            this.f12718h = new CursorAnchorInfo.Builder();
        } else {
            builder.reset();
        }
        CursorAnchorInfo.Builder builder2 = this.f12718h;
        f fVar = this.f12714d;
        fVar.getClass();
        int selectionStart = Selection.getSelectionStart(fVar);
        fVar.getClass();
        builder2.setSelectionRange(selectionStart, Selection.getSelectionEnd(fVar));
        fVar.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(fVar);
        fVar.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(fVar);
        if (composingSpanStart < 0 || composingSpanEnd <= composingSpanStart) {
            this.f12718h.setComposingText(-1, StringUtils.EMPTY);
        } else {
            this.f12718h.setComposingText(composingSpanStart, fVar.toString().subSequence(composingSpanStart, composingSpanEnd));
        }
        return this.f12718h.build();
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f12714d.b();
        this.f12722n++;
        return super.beginBatchEdit();
    }

    public final ExtractedText c(ExtractedTextRequest extractedTextRequest) {
        ExtractedText extractedText = this.f12719i;
        extractedText.startOffset = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        CharSequence charSequence = this.f12714d;
        charSequence.getClass();
        extractedText.selectionStart = Selection.getSelectionStart(charSequence);
        charSequence.getClass();
        extractedText.selectionEnd = Selection.getSelectionEnd(charSequence);
        if (extractedTextRequest == null || (extractedTextRequest.flags & 1) == 0) {
            charSequence = charSequence.toString();
        }
        extractedText.text = charSequence;
        return extractedText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final void closeConnection() {
        super.closeConnection();
        this.f12714d.e(this);
        while (this.f12722n > 0) {
            endBatchEdit();
            this.f12722n--;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i9, Bundle bundle) {
        ClipDescription description;
        Uri contentUri;
        ClipDescription description2;
        int i10;
        if (Build.VERSION.SDK_INT >= 25 && (i9 & 1) != 0) {
            try {
                inputContentInfo.requestPermission();
                description = inputContentInfo.getDescription();
                if (description.getMimeTypeCount() > 0) {
                    inputContentInfo.requestPermission();
                    contentUri = inputContentInfo.getContentUri();
                    description2 = inputContentInfo.getDescription();
                    String mimeType = description2.getMimeType(0);
                    Context context = this.f12711a.getContext();
                    if (contentUri != null) {
                        try {
                            InputStream openInputStream = context.getContentResolver().openInputStream(contentUri);
                            if (openInputStream != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    try {
                                        i10 = openInputStream.read(bArr);
                                    } catch (IOException unused) {
                                        i10 = -1;
                                    }
                                    if (i10 == -1) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        HashMap hashMap = new HashMap();
                                        hashMap.put("mimeType", mimeType);
                                        hashMap.put("data", byteArray);
                                        hashMap.put("uri", contentUri.toString());
                                        C c3 = this.f12713c;
                                        c3.getClass();
                                        ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(this.f12712b), "TextInputAction.commitContent", hashMap), null);
                                        inputContentInfo.releasePermission();
                                        return true;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i10);
                                }
                            }
                        } catch (FileNotFoundException unused2) {
                            inputContentInfo.releasePermission();
                            return false;
                        }
                    }
                    inputContentInfo.releasePermission();
                }
            } catch (Exception unused3) {
            }
        }
        return false;
    }

    public final boolean d(boolean z8, boolean z9) {
        int charCount;
        int charCount2;
        int charCount3;
        int charCount4;
        int min;
        int codePointBefore;
        int charCount5;
        int charCount6;
        int i9;
        int i10;
        int charCount7;
        f fVar = this.f12714d;
        int selectionStart = Selection.getSelectionStart(fVar);
        int selectionEnd = Selection.getSelectionEnd(fVar);
        int i11 = 0;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        G g2 = this.l;
        if (z8) {
            g2.getClass();
            if (selectionEnd > 1 && (charCount6 = selectionEnd - (charCount5 = Character.charCount((codePointBefore = Character.codePointBefore(fVar, selectionEnd))))) != 0) {
                if (codePointBefore != 10) {
                    FlutterJNI flutterJNI = (FlutterJNI) g2.f9048b;
                    if (flutterJNI.isCodePointRegionalIndicator(codePointBefore)) {
                        int codePointBefore2 = Character.codePointBefore(fVar, charCount6);
                        int charCount8 = charCount6 - Character.charCount(codePointBefore2);
                        int i12 = 1;
                        while (charCount8 > 0 && flutterJNI.isCodePointRegionalIndicator(codePointBefore2)) {
                            codePointBefore2 = Character.codePointBefore(fVar, charCount8);
                            charCount8 -= Character.charCount(codePointBefore2);
                            i12++;
                        }
                        if (i12 % 2 == 0) {
                            charCount5 += 2;
                        }
                    } else if (codePointBefore == 8419) {
                        int codePointBefore3 = Character.codePointBefore(fVar, charCount6);
                        int charCount9 = charCount6 - Character.charCount(codePointBefore3);
                        if (charCount9 > 0 && flutterJNI.isCodePointVariantSelector(codePointBefore3)) {
                            int codePointBefore4 = Character.codePointBefore(fVar, charCount9);
                            if (G.r(codePointBefore4)) {
                                charCount7 = Character.charCount(codePointBefore4) + Character.charCount(codePointBefore3);
                                charCount5 += charCount7;
                            }
                        } else if (G.r(codePointBefore3)) {
                            charCount7 = Character.charCount(codePointBefore3);
                            charCount5 += charCount7;
                        }
                    } else {
                        if (codePointBefore == 917631) {
                            int codePointBefore5 = Character.codePointBefore(fVar, charCount6);
                            charCount6 -= Character.charCount(codePointBefore5);
                            codePointBefore = codePointBefore5;
                            while (charCount6 > 0 && 917536 <= codePointBefore && codePointBefore <= 917630) {
                                charCount5 += Character.charCount(codePointBefore);
                                codePointBefore = Character.codePointBefore(fVar, charCount6);
                                charCount6 -= Character.charCount(codePointBefore);
                            }
                            if (flutterJNI.isCodePointEmoji(codePointBefore)) {
                                charCount5 += Character.charCount(codePointBefore);
                            } else {
                                i10 = selectionEnd - 2;
                            }
                        }
                        if (flutterJNI.isCodePointVariantSelector(codePointBefore)) {
                            codePointBefore = Character.codePointBefore(fVar, charCount6);
                            if (flutterJNI.isCodePointEmoji(codePointBefore)) {
                                charCount5 += Character.charCount(codePointBefore);
                                charCount6 -= charCount5;
                            }
                        }
                        if (flutterJNI.isCodePointEmoji(codePointBefore)) {
                            boolean z10 = false;
                            int i13 = 0;
                            while (true) {
                                if (z10) {
                                    charCount5 = Character.charCount(codePointBefore) + i13 + 1 + charCount5;
                                    z10 = false;
                                }
                                if (flutterJNI.isCodePointEmojiModifier(codePointBefore)) {
                                    int codePointBefore6 = Character.codePointBefore(fVar, charCount6);
                                    int charCount10 = charCount6 - Character.charCount(codePointBefore6);
                                    if (charCount10 <= 0 || !flutterJNI.isCodePointVariantSelector(codePointBefore6)) {
                                        i9 = 0;
                                    } else {
                                        codePointBefore6 = Character.codePointBefore(fVar, charCount10);
                                        if (flutterJNI.isCodePointEmoji(codePointBefore6)) {
                                            i9 = Character.charCount(codePointBefore6);
                                            Character.charCount(codePointBefore6);
                                        }
                                    }
                                    if (flutterJNI.isCodePointEmojiModifierBase(codePointBefore6)) {
                                        charCount5 += Character.charCount(codePointBefore6) + i9;
                                    }
                                } else {
                                    if (charCount6 > 0) {
                                        int codePointBefore7 = Character.codePointBefore(fVar, charCount6);
                                        charCount6 -= Character.charCount(codePointBefore7);
                                        if (codePointBefore7 == 8205) {
                                            int codePointBefore8 = Character.codePointBefore(fVar, charCount6);
                                            charCount6 -= Character.charCount(codePointBefore8);
                                            if (charCount6 <= 0 || !flutterJNI.isCodePointVariantSelector(codePointBefore8)) {
                                                i13 = 0;
                                            } else {
                                                codePointBefore8 = Character.codePointBefore(fVar, charCount6);
                                                i13 = Character.charCount(codePointBefore8);
                                                charCount6 -= Character.charCount(codePointBefore8);
                                            }
                                            codePointBefore = codePointBefore8;
                                            z10 = true;
                                            if (charCount6 != 0 || !z10 || !flutterJNI.isCodePointEmoji(codePointBefore)) {
                                                break;
                                                break;
                                            }
                                        } else {
                                            codePointBefore = codePointBefore7;
                                        }
                                    }
                                    i13 = 0;
                                    if (charCount6 != 0) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (Character.codePointBefore(fVar, charCount6) == 13) {
                    charCount5++;
                }
                i10 = selectionEnd - charCount5;
            } else {
                i10 = 0;
            }
            min = Math.max(i10, 0);
        } else {
            g2.getClass();
            int length = fVar.length();
            int i14 = length - 1;
            if (selectionEnd >= i14) {
                i11 = length;
            } else {
                int codePointAt = Character.codePointAt(fVar, selectionEnd);
                int charCount11 = Character.charCount(codePointAt);
                int i15 = selectionEnd + charCount11;
                if (i15 != 0) {
                    if (codePointAt != 10) {
                        FlutterJNI flutterJNI2 = (FlutterJNI) g2.f9048b;
                        if (!flutterJNI2.isCodePointRegionalIndicator(codePointAt)) {
                            if (G.r(codePointAt)) {
                                charCount11 += Character.charCount(codePointAt);
                            }
                            if (codePointAt == 8419) {
                                int codePointBefore9 = Character.codePointBefore(fVar, i15);
                                int charCount12 = Character.charCount(codePointBefore9) + i15;
                                if (charCount12 < length && flutterJNI2.isCodePointVariantSelector(codePointBefore9)) {
                                    int codePointAt2 = Character.codePointAt(fVar, charCount12);
                                    if (G.r(codePointAt2)) {
                                        charCount2 = Character.charCount(codePointBefore9);
                                        charCount3 = Character.charCount(codePointAt2);
                                        charCount11 += charCount3 + charCount2;
                                    }
                                } else if (G.r(codePointBefore9)) {
                                    charCount = Character.charCount(codePointBefore9);
                                    charCount11 += charCount;
                                }
                            } else if (flutterJNI2.isCodePointEmoji(codePointAt)) {
                                boolean z11 = false;
                                int i16 = 0;
                                while (true) {
                                    if (z11) {
                                        charCount11 = Character.charCount(codePointAt) + i16 + 1 + charCount11;
                                        z11 = false;
                                    }
                                    if (flutterJNI2.isCodePointEmojiModifier(codePointAt)) {
                                        break;
                                    }
                                    if (i15 < length) {
                                        int codePointAt3 = Character.codePointAt(fVar, i15);
                                        int charCount13 = Character.charCount(codePointAt3) + i15;
                                        if (codePointAt3 == 8419) {
                                            int codePointBefore10 = Character.codePointBefore(fVar, charCount13);
                                            int charCount14 = Character.charCount(codePointBefore10) + charCount13;
                                            if (charCount14 < length && flutterJNI2.isCodePointVariantSelector(codePointBefore10)) {
                                                int codePointAt4 = Character.codePointAt(fVar, charCount14);
                                                if (G.r(codePointAt4)) {
                                                    charCount2 = Character.charCount(codePointBefore10);
                                                    charCount3 = Character.charCount(codePointAt4);
                                                }
                                            } else if (G.r(codePointBefore10)) {
                                                charCount = Character.charCount(codePointBefore10);
                                            }
                                        } else {
                                            if (flutterJNI2.isCodePointEmojiModifier(codePointAt3)) {
                                                charCount4 = Character.charCount(codePointAt3);
                                                break;
                                            }
                                            if (flutterJNI2.isCodePointVariantSelector(codePointAt3)) {
                                                charCount4 = Character.charCount(codePointAt3);
                                                break;
                                            }
                                            if (codePointAt3 == 8205) {
                                                int codePointAt5 = Character.codePointAt(fVar, charCount13);
                                                int charCount15 = Character.charCount(codePointAt5) + charCount13;
                                                if (charCount15 >= length || !flutterJNI2.isCodePointVariantSelector(codePointAt5)) {
                                                    codePointAt = codePointAt5;
                                                    i15 = charCount15;
                                                    i16 = 0;
                                                } else {
                                                    int codePointAt6 = Character.codePointAt(fVar, charCount15);
                                                    int charCount16 = Character.charCount(codePointAt6);
                                                    int charCount17 = Character.charCount(codePointAt6) + charCount15;
                                                    i16 = charCount16;
                                                    i15 = charCount17;
                                                    codePointAt = codePointAt6;
                                                }
                                                z11 = true;
                                                if (i15 < length || !z11 || !flutterJNI2.isCodePointEmoji(codePointAt)) {
                                                    break;
                                                    break;
                                                }
                                            } else {
                                                codePointAt = codePointAt3;
                                                i15 = charCount13;
                                            }
                                        }
                                    }
                                    i16 = 0;
                                    if (i15 < length) {
                                        break;
                                    }
                                }
                                charCount11 += charCount4;
                            }
                        } else if (i15 >= i14 || !flutterJNI2.isCodePointRegionalIndicator(Character.codePointAt(fVar, i15))) {
                            i11 = i15;
                        } else {
                            int i17 = selectionEnd;
                            while (i17 > 0 && flutterJNI2.isCodePointRegionalIndicator(Character.codePointBefore(fVar, selectionEnd))) {
                                i17 -= Character.charCount(Character.codePointBefore(fVar, selectionEnd));
                                i11++;
                            }
                            if (i11 % 2 == 0) {
                                charCount11 += 2;
                            }
                        }
                    } else if (Character.codePointAt(fVar, i15) == 13) {
                        charCount11++;
                    }
                    i11 = selectionEnd + charCount11;
                }
            }
            min = Math.min(i11, fVar.length());
        }
        if (selectionStart != selectionEnd || z9) {
            setSelection(selectionStart, min);
            return true;
        }
        setSelection(min, min);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i9, int i10) {
        f fVar = this.f12714d;
        fVar.getClass();
        if (Selection.getSelectionStart(fVar) == -1) {
            return true;
        }
        return super.deleteSurroundingText(i9, i10);
    }

    public final boolean e(boolean z8, boolean z9) {
        f fVar = this.f12714d;
        int selectionStart = Selection.getSelectionStart(fVar);
        int selectionEnd = Selection.getSelectionEnd(fVar);
        boolean z10 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        if (selectionStart == selectionEnd && !z9) {
            z10 = true;
        }
        beginBatchEdit();
        DynamicLayout dynamicLayout = this.f12721k;
        if (z10) {
            if (z8) {
                Selection.moveUp(fVar, dynamicLayout);
            } else {
                Selection.moveDown(fVar, dynamicLayout);
            }
            int selectionStart2 = Selection.getSelectionStart(fVar);
            setSelection(selectionStart2, selectionStart2);
        } else {
            if (z8) {
                Selection.extendUp(fVar, dynamicLayout);
            } else {
                Selection.extendDown(fVar, dynamicLayout);
            }
            setSelection(Selection.getSelectionStart(fVar), Selection.getSelectionEnd(fVar));
        }
        endBatchEdit();
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        boolean endBatchEdit = super.endBatchEdit();
        this.f12722n--;
        this.f12714d.c();
        return endBatchEdit;
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f12714d;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i9) {
        this.f12716f = (i9 & 1) != 0 ? extractedTextRequest : null;
        return c(extractedTextRequest);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i9) {
        beginBatchEdit();
        boolean z8 = true;
        f fVar = this.f12714d;
        if (i9 == 16908319) {
            setSelection(0, fVar.length());
        } else {
            v vVar = this.f12711a;
            if (i9 == 16908320) {
                int selectionStart = Selection.getSelectionStart(fVar);
                int selectionEnd = Selection.getSelectionEnd(fVar);
                if (selectionStart != selectionEnd) {
                    int min = Math.min(selectionStart, selectionEnd);
                    int max = Math.max(selectionStart, selectionEnd);
                    ((ClipboardManager) vVar.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", fVar.subSequence(min, max)));
                    fVar.delete(min, max);
                    setSelection(min, min);
                }
            } else if (i9 == 16908321) {
                int selectionStart2 = Selection.getSelectionStart(fVar);
                int selectionEnd2 = Selection.getSelectionEnd(fVar);
                if (selectionStart2 != selectionEnd2) {
                    ((ClipboardManager) vVar.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", fVar.subSequence(Math.min(selectionStart2, selectionEnd2), Math.max(selectionStart2, selectionEnd2))));
                }
            } else if (i9 == 16908322) {
                ClipData primaryClip = ((ClipboardManager) vVar.getContext().getSystemService("clipboard")).getPrimaryClip();
                if (primaryClip != null) {
                    CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(vVar.getContext());
                    int max2 = Math.max(0, Selection.getSelectionStart(fVar));
                    int max3 = Math.max(0, Selection.getSelectionEnd(fVar));
                    int min2 = Math.min(max2, max3);
                    int max4 = Math.max(max2, max3);
                    if (min2 != max4) {
                        fVar.delete(min2, max4);
                    }
                    fVar.insert(min2, coerceToText);
                    int length = coerceToText.length() + min2;
                    setSelection(length, length);
                }
            } else {
                z8 = false;
            }
        }
        endBatchEdit();
        return z8;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i9) {
        int i10 = this.f12712b;
        C c3 = this.f12713c;
        if (i9 == 0) {
            c3.getClass();
            ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.unspecified"), null);
        } else if (i9 == 1) {
            c3.getClass();
            ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.newline"), null);
        } else if (i9 == 2) {
            c3.getClass();
            ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.go"), null);
        } else if (i9 == 3) {
            c3.getClass();
            ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.search"), null);
        } else if (i9 == 4) {
            c3.getClass();
            ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.send"), null);
        } else if (i9 == 5) {
            c3.getClass();
            ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.next"), null);
        } else if (i9 != 7) {
            c3.getClass();
            ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.done"), null);
        } else {
            c3.getClass();
            ((r) c3.f5717b).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.previous"), null);
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        C c3 = this.f12713c;
        c3.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("action", str);
        if (bundle != null) {
            HashMap hashMap2 = new HashMap();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj instanceof byte[]) {
                    hashMap2.put(str2, bundle.getByteArray(str2));
                } else if (obj instanceof Byte) {
                    hashMap2.put(str2, Byte.valueOf(bundle.getByte(str2)));
                } else if (obj instanceof char[]) {
                    hashMap2.put(str2, bundle.getCharArray(str2));
                } else if (obj instanceof Character) {
                    hashMap2.put(str2, Character.valueOf(bundle.getChar(str2)));
                } else if (obj instanceof CharSequence[]) {
                    hashMap2.put(str2, bundle.getCharSequenceArray(str2));
                } else if (obj instanceof CharSequence) {
                    hashMap2.put(str2, bundle.getCharSequence(str2));
                } else if (obj instanceof float[]) {
                    hashMap2.put(str2, bundle.getFloatArray(str2));
                } else if (obj instanceof Float) {
                    hashMap2.put(str2, Float.valueOf(bundle.getFloat(str2)));
                }
            }
            hashMap.put("data", hashMap2);
        }
        ((r) c3.f5717b).a("TextInputClient.performPrivateCommand", Arrays.asList(Integer.valueOf(this.f12712b), hashMap), null);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i9) {
        if ((i9 & 1) != 0) {
            this.f12720j.updateCursorAnchorInfo(this.f12711a, b());
        }
        this.f12717g = (i9 & 2) != 0;
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        return this.m.t(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i9) {
        beginBatchEdit();
        boolean commitText = charSequence.length() == 0 ? super.commitText(charSequence, i9) : super.setComposingText(charSequence, i9);
        endBatchEdit();
        return commitText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setSelection(int i9, int i10) {
        beginBatchEdit();
        boolean selection = super.setSelection(i9, i10);
        endBatchEdit();
        return selection;
    }
}
